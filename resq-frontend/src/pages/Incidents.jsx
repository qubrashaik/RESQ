import { useEffect, useState } from "react";
import { AlertTriangle, RefreshCw, Clock, Activity } from "lucide-react";
import { getIncidents } from "../services/api";
import "./Incidents.css";

function Incidents() {
  const [incidents, setIncidents] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const fetchIncidents = async () => {
    try {
      setError("");
      const data = await getIncidents();
      setIncidents(data);
    } catch (err) {
      setError("Unable to load incidents. Check Monitoring Service.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchIncidents();

    const interval = setInterval(fetchIncidents, 10000);
    return () => clearInterval(interval);
  }, []);

  const formatDate = (timestamp) => {
    if (!timestamp) return "Time unavailable";

    const date = new Date(timestamp);

    if (Number.isNaN(date.getTime())) return timestamp;

    return date.toLocaleString();
  };

  const failedCount = incidents.filter(
    (incident) =>
      incident.event?.toUpperCase().includes("DOWN") ||
      incident.event?.toUpperCase().includes("FAILED"),
  ).length;

  return (
    <div className="incidents-page">
      <div className="incidents-header">
        <div>
          <p className="incidents-label">SYSTEM EVENTS</p>
          <h1>Incident Management</h1>
          <p className="incidents-subtitle">
            Track failures and events detected by RESQ.
          </p>
        </div>

        <button className="incident-refresh" onClick={fetchIncidents}>
          <RefreshCw size={17} />
          Refresh
        </button>
      </div>

      <div className="incident-stats">
        <div className="incident-stat-card">
          <Activity size={22} />
          <div>
            <h2>{incidents.length}</h2>
            <p>Total Incidents</p>
          </div>
        </div>

        <div className="incident-stat-card">
          <AlertTriangle size={22} color="#F87171" />
          <div>
            <h2>{failedCount}</h2>
            <p>Failure Events</p>
          </div>
        </div>

        <div className="incident-stat-card">
          <Clock size={22} />
          <div>
            <h2>
              {incidents.length > 0 ? formatDate(incidents[0].timestamp) : "—"}
            </h2>
            <p>Latest Event</p>
          </div>
        </div>
      </div>

      {loading && <p className="incident-message">Loading incidents...</p>}

      {error && <div className="incident-error">{error}</div>}

      {!loading && !error && (
        <div className="incident-table-container">
          <div className="incident-table-heading">
            <h2>Incident History</h2>
            <span>{incidents.length} records</span>
          </div>

          {incidents.length === 0 ? (
            <div className="incident-empty">
              <Activity size={35} />
              <h3>No incidents recorded</h3>
              <p>RESQ has not recorded any incidents yet.</p>
            </div>
          ) : (
            <div className="incident-list">
              {incidents.map((incident) => (
                <div className="incident-row" key={incident.id}>
                  <div className="incident-alert-icon">
                    <AlertTriangle size={19} />
                  </div>

                  <div className="incident-main">
                    <div className="incident-title-row">
                      <h3>{incident.serviceName}</h3>
                      <span className="incident-event">
                        {incident.event || "SYSTEM EVENT"}
                      </span>
                    </div>

                    <p className="incident-description">
                      {incident.message || "No additional details available."}
                    </p>

                    <span className="incident-timestamp">
                      <Clock size={13} />
                      {formatDate(incident.timestamp)}
                    </span>
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>
      )}
    </div>
  );
}

export default Incidents;
