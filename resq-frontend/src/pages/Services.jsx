import { useEffect, useState } from "react";
import { Server, RefreshCw, CircleCheck, CircleX } from "lucide-react";
import { getServiceHealth } from "../services/api";
import "./Services.css";

function Services() {
  const [services, setServices] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const fetchServices = async () => {
    try {
      setError("");
      const data = await getServiceHealth();
      setServices(data);
    } catch (err) {
      setError(
        "Unable to fetch service health. Check whether Monitoring Service is running.",
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchServices();

    const interval = setInterval(fetchServices, 10000);

    return () => clearInterval(interval);
  }, []);

  const getPort = (url) => {
    if (!url) return "N/A";

    try {
      return new URL(url).port || "N/A";
    } catch {
      return "N/A";
    }
  };

  return (
    <div className="services-page">
      <div className="services-header">
        <div>
          <p className="page-label">INFRASTRUCTURE</p>
          <h1>Microservices</h1>
          <p className="page-description">
            Monitor the health and availability of your services.
          </p>
        </div>

        <button className="services-refresh" onClick={fetchServices}>
          <RefreshCw size={17} />
          Refresh
        </button>
      </div>

      <div className="services-summary">
        <div className="summary-card">
          <Server size={21} />
          <div>
            <h2>{services.length}</h2>
            <p>Total Services</p>
          </div>
        </div>

        <div className="summary-card">
          <CircleCheck size={21} color="#2DD4BF" />
          <div>
            <h2>{services.filter((s) => s.status === "UP").length}</h2>
            <p>Healthy Services</p>
          </div>
        </div>

        <div className="summary-card">
          <CircleX size={21} color="#F87171" />
          <div>
            <h2>{services.filter((s) => s.status === "DOWN").length}</h2>
            <p>Failed Services</p>
          </div>
        </div>
      </div>

      {loading && <p className="services-message">Loading services...</p>}

      {error && <div className="services-error">{error}</div>}

      {!loading && !error && (
        <div className="services-grid">
          {services.map((service, index) => (
            <div className="service-card" key={service.serviceName || index}>
              <div className="service-card-top">
                <div className="service-icon">
                  <Server size={22} />
                </div>

                <span
                  className={`service-status ${
                    service.status === "UP" ? "status-up" : "status-down"
                  }`}
                >
                  <span className="status-dot"></span>
                  {service.status}
                </span>
              </div>

              <h3>{service.serviceName}</h3>

              <p className="service-port">Port: {getPort(service.url)}</p>

              <div className="service-divider"></div>

              <p className="service-detail">
                <strong>Health Endpoint</strong>
                <span>{service.url || "Not available"}</span>
              </p>

              {service.errorMessage && (
                <div className="service-error-detail">
                  {service.errorMessage}
                </div>
              )}
            </div>
          ))}
        </div>
      )}

      {!loading && !error && services.length === 0 && (
        <p className="services-message">No services found.</p>
      )}
    </div>
  );
}

export default Services;
