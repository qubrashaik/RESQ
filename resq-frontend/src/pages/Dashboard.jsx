import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

import {
  Activity,
  Server,
  AlertTriangle,
  ShieldCheck,
  ArrowUpRight,
  Clock3,
  RefreshCw,
  BrainCircuit,
} from "lucide-react";

import { getServiceHealth, getIncidents } from "../services/api";
import "./Dashboard.css";

function Dashboard() {
  const navigate = useNavigate();

  const [services, setServices] = useState([]);
  const [incidents, setIncidents] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [lastUpdated, setLastUpdated] = useState(null);

  const fetchDashboardData = async () => {
    try {
      setError("");

      const [healthData, incidentData] = await Promise.all([
        getServiceHealth(),
        getIncidents(),
      ]);

      setServices(healthData);
      setIncidents(incidentData);
      setLastUpdated(new Date());
    } catch (err) {
      console.error("Dashboard API error:", err);
      setError("Unable to connect to RESQ Monitoring Service.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchDashboardData();

    const interval = setInterval(fetchDashboardData, 10000);

    return () => clearInterval(interval);
  }, []);

  const healthyCount = services.filter(
    (service) => service.status?.toUpperCase() === "UP",
  ).length;

  const downCount = services.filter(
    (service) => service.status?.toUpperCase() === "DOWN",
  ).length;

  const systemHealthy = services.length > 0 && downCount === 0;

  const formatTimestamp = (timestamp) => {
    if (!timestamp) return "Time unavailable";

    const date = new Date(timestamp);

    if (Number.isNaN(date.getTime())) return timestamp;

    return date.toLocaleString();
  };

  return (
    <div className="dashboard">
      {/* HEADER */}
      <header className="topbar">
        <div>
          <span className="breadcrumb">Workspace / Overview</span>
          <h1>System Overview</h1>
          <p>Monitor, diagnose and recover your microservices.</p>
        </div>

        <div className="topbar-right">
          <span className="live-indicator">
            <span className="online-dot"></span>
            LIVE MONITORING
          </span>

          <button
            className="refresh-button"
            onClick={fetchDashboardData}
            title="Refresh dashboard"
          >
            <RefreshCw size={18} />
          </button>
        </div>
      </header>

      {/* WELCOME BANNER */}
      <section className="welcome-section">
        <div>
          <span className="eyebrow">RESQ CONTROL CENTER</span>

          <h2>Your infrastructure, under control.</h2>

          <p>
            Monitor service health and let RESQ diagnose and recover failures.
          </p>

          <div className="welcome-status">
            <span
              className={`system-indicator ${systemHealthy ? "healthy" : "warning"}`}
            >
              <span className="online-dot"></span>
              {loading
                ? "CHECKING SYSTEM..."
                : systemHealthy
                  ? "ALL SYSTEMS OPERATIONAL"
                  : downCount > 0
                    ? "SERVICE ISSUES DETECTED"
                    : "WAITING FOR SERVICE DATA"}
            </span>
          </div>
        </div>

        <div className="welcome-icon">
          <ShieldCheck size={55} />
        </div>
      </section>

      {/* ERROR */}
      {error && (
        <div className="api-error">
          <AlertTriangle size={18} />
          {error}
        </div>
      )}

      {/* STATISTICS */}
      <section className="stats-grid">
        <div className="stat-card" onClick={() => navigate("/services")}>
          <div className="stat-heading">
            <span>Total Services</span>
            <Server size={20} />
          </div>

          <h2>{loading ? "--" : services.length}</h2>
          <span className="stat-note">Registered microservices</span>
        </div>

        <div className="stat-card" onClick={() => navigate("/services")}>
          <div className="stat-heading">
            <span>Healthy Services</span>
            <Activity size={20} />
          </div>

          <h2>{loading ? "--" : healthyCount}</h2>
          <span className="stat-note">Currently operational</span>
        </div>

        <div className="stat-card" onClick={() => navigate("/services")}>
          <div className="stat-heading">
            <span>Failed Services</span>
            <AlertTriangle size={20} />
          </div>

          <h2>{loading ? "--" : downCount}</h2>
          <span className="stat-note">Services reporting DOWN</span>
        </div>

        <div className="stat-card" onClick={() => navigate("/incidents")}>
          <div className="stat-heading">
            <span>Total Incidents</span>
            <BrainCircuit size={20} />
          </div>

          <h2>{loading ? "--" : incidents.length}</h2>
          <span className="stat-note">Recorded system events</span>
        </div>
      </section>

      {/* MAIN CONTENT */}
      <section className="content-grid">
        {/* MICROSERVICES */}
        <div className="panel services-panel">
          <div className="panel-heading">
            <div>
              <h3
                className="clickable-heading"
                onClick={() => navigate("/services")}
              >
                Microservices <ArrowUpRight size={15} />
              </h3>

              <p>Live service health information</p>
            </div>

            <span className="view-link">
              {services.length} Services
              <ArrowUpRight size={15} />
            </span>
          </div>

          <div className="service-list">
            {loading ? (
              <p className="loading-message">Loading service health...</p>
            ) : services.length === 0 ? (
              <p className="loading-message">No services found.</p>
            ) : (
              services.map((service, index) => {
                const isUp = service.status?.toUpperCase() === "UP";

                return (
                  <div
                    className="service-row"
                    key={service.serviceName || index}
                    onClick={() => navigate("/services")}
                  >
                    <div className="service-icon">
                      <Server size={19} />
                    </div>

                    <div className="service-info">
                      <strong>{service.serviceName}</strong>
                      <span>{service.url}</span>
                    </div>

                    <span className={`status-badge ${isUp ? "up" : "down"}`}>
                      <span className="online-dot"></span>
                      {service.status}
                    </span>
                  </div>
                );
              })
            )}
          </div>
        </div>

        {/* RECENT ACTIVITY */}
        <div className="panel activity-panel">
          <div className="panel-heading">
            <div>
              <h3
                className="clickable-heading"
                onClick={() => navigate("/incidents")}
              >
                Recent Activity <ArrowUpRight size={15} />
              </h3>

              <p>Latest recorded incidents</p>
            </div>

            <Clock3 size={19} />
          </div>

          <div className="activity-list">
            {loading ? (
              <p className="loading-message">Loading incidents...</p>
            ) : incidents.length === 0 ? (
              <div className="empty-state">
                <div className="empty-icon">
                  <Activity size={27} />
                </div>

                <strong>No incidents recorded</strong>
                <span>System events will appear here.</span>
              </div>
            ) : (
              incidents.slice(0, 6).map((incident) => (
                <div
                  className="incident-item"
                  key={incident.id}
                  onClick={() => navigate("/incidents")}
                >
                  <div className="incident-icon">
                    <AlertTriangle size={17} />
                  </div>

                  <div className="incident-info">
                    <strong>{incident.serviceName}</strong>
                    <span>{incident.event}</span>
                    <p>{incident.message}</p>
                    <small>{formatTimestamp(incident.timestamp)}</small>
                  </div>
                </div>
              ))
            )}
          </div>
        </div>
      </section>

      {/* FOOTER */}
      <div className="dashboard-footer">
        <span>
          <Activity size={14} />
          Auto-refresh: Every 10 seconds
        </span>

        <span>
          Last updated: {lastUpdated ? lastUpdated.toLocaleTimeString() : "--"}
        </span>
      </div>
    </div>
  );
}

export default Dashboard;
