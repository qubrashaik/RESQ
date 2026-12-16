import { useState } from "react";
import axios from "axios";
import {
  RefreshCw,
  Server,
  ShieldCheck,
  AlertTriangle,
  CheckCircle2,
  LoaderCircle,
} from "lucide-react";
import "./Recovery.css";

const services = [
  { name: "user-service", label: "User Service", port: 8081 },
  { name: "order-service", label: "Order Service", port: 8082 },
  { name: "payment-service", label: "Payment Service", port: 8083 },
];

function Recovery() {
  const [selectedService, setSelectedService] = useState("payment-service");

  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState("");
  const [error, setError] = useState("");
  const [success, setSuccess] = useState(false);

  const handleRecovery = async () => {
    setLoading(true);
    setResult("");
    setError("");
    setSuccess(false);

    try {
      const response = await axios.post(
        `http://localhost:8084/api/recovery/${selectedService}`,
        null,
        { timeout: 45000 },
      );

      setResult(response.data);

      const recovered =
        typeof response.data === "string" &&
        response.data.includes("restarted successfully");

      setSuccess(recovered);
    } catch (err) {
      setError(
        err.response?.data?.message ||
          err.message ||
          "Unable to connect to the recovery service.",
      );
    } finally {
      setLoading(false);
    }
  };

  const selected = services.find((service) => service.name === selectedService);

  return (
    <div className="recovery-page">
      <div className="recovery-header">
        <div>
          <p className="recovery-label">SYSTEM RESTORATION</p>
          <h1>Service Recovery</h1>
          <p className="recovery-subtitle">
            Restart failed microservices and verify their health.
          </p>
        </div>

        <div className="recovery-engine">
          <ShieldCheck size={19} />
          RESQ RECOVERY ENGINE
        </div>
      </div>

      <div className="recovery-info">
        <div className="recovery-info-icon">
          <RefreshCw size={24} />
        </div>
        <div>
          <h3>Automated Service Restart</h3>
          <p>
            RESQ starts the selected microservice using its configured JAR file
            and checks its Actuator health endpoint.
          </p>
        </div>
      </div>

      <div className="recovery-card">
        <div className="recovery-card-heading">
          <div className="recovery-card-icon">
            <Server size={22} />
          </div>
          <div>
            <h2>Select Microservice</h2>
            <p>Choose the service you want RESQ to restart.</p>
          </div>
        </div>

        <div className="recovery-service-list">
          {services.map((service) => (
            <button
              type="button"
              key={service.name}
              className={`recovery-service-option ${
                selectedService === service.name ? "selected" : ""
              }`}
              onClick={() => {
                setSelectedService(service.name);
                setResult("");
                setError("");
              }}
              disabled={loading}
            >
              <div className="recovery-service-icon">
                <Server size={20} />
              </div>

              <div className="recovery-service-details">
                <h3>{service.label}</h3>
                <p>{service.name}</p>
              </div>

              <span className="recovery-port">:{service.port}</span>
            </button>
          ))}
        </div>

        <div className="recovery-warning">
          <AlertTriangle size={18} />
          <p>
            Restarting a service may interrupt requests currently being
            processed. Use this action when recovery is required.
          </p>
        </div>

        <button
          className="recovery-button"
          onClick={handleRecovery}
          disabled={loading}
        >
          {loading ? (
            <>
              <LoaderCircle size={19} className="recovery-spinner" />
              Recovering Service...
            </>
          ) : (
            <>
              <RefreshCw size={19} />
              Restart {selected.label}
            </>
          )}
        </button>

        {loading && (
          <p className="recovery-wait">
            Waiting for the service to become healthy. This may take up to 30
            seconds.
          </p>
        )}

        {result && (
          <div className={`recovery-result ${success ? "success" : "failure"}`}>
            {success ? <CheckCircle2 size={22} /> : <AlertTriangle size={22} />}

            <div>
              <h3>{success ? "Recovery Successful" : "Recovery Failed"}</h3>
              <p>{result}</p>
            </div>
          </div>
        )}

        {error && (
          <div className="recovery-result failure">
            <AlertTriangle size={22} />
            <div>
              <h3>Request Failed</h3>
              <p>{error}</p>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}

export default Recovery;
