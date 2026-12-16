import {
  Settings as SettingsIcon,
  Server,
  BrainCircuit,
  RefreshCw,
  ShieldCheck,
  Info,
} from "lucide-react";
import "./Settings.css";

function Settings() {
  return (
    <div className="settings-page">
      <div className="settings-header">
        <div>
          <p className="settings-label">CONFIGURATION</p>
          <h1>Settings</h1>
          <p className="settings-subtitle">
            View your RESQ system configuration and environment.
          </p>
        </div>

        <div className="settings-header-icon">
          <SettingsIcon size={25} />
        </div>
      </div>

      <div className="settings-section">
        <div className="settings-section-heading">
          <Server size={20} />
          <h2>Microservice Configuration</h2>
        </div>

        <div className="settings-list">
          <div className="settings-item">
            <div>
              <h3>User Service</h3>
              <p>Handles user management operations</p>
            </div>
            <span>8081</span>
          </div>

          <div className="settings-item">
            <div>
              <h3>Order Service</h3>
              <p>Handles order management operations</p>
            </div>
            <span>8082</span>
          </div>

          <div className="settings-item">
            <div>
              <h3>Payment Service</h3>
              <p>Handles payment processing operations</p>
            </div>
            <span>8083</span>
          </div>

          <div className="settings-item">
            <div>
              <h3>RESQ Monitoring</h3>
              <p>Monitors services and manages incidents</p>
            </div>
            <span>8084</span>
          </div>

          <div className="settings-item">
            <div>
              <h3>AI Diagnosis Service</h3>
              <p>Provides AI-powered failure diagnosis</p>
            </div>
            <span>8085</span>
          </div>
        </div>
      </div>

      <div className="settings-section">
        <div className="settings-section-heading">
          <BrainCircuit size={20} />
          <h2>AI Engine</h2>
        </div>

        <div className="settings-list">
          <div className="settings-item">
            <div>
              <h3>AI Provider</h3>
              <p>Local language model runtime</p>
            </div>
            <span>Ollama</span>
          </div>

          <div className="settings-item">
            <div>
              <h3>Model</h3>
              <p>Configured language model</p>
            </div>
            <span>llama3.2:3b</span>
          </div>
        </div>
      </div>

      <div className="settings-section">
        <div className="settings-section-heading">
          <RefreshCw size={20} />
          <h2>Monitoring Configuration</h2>
        </div>

        <div className="settings-list">
          <div className="settings-item">
            <div>
              <h3>Frontend Refresh Interval</h3>
              <p>Automatic dashboard data refresh</p>
            </div>
            <span>10 seconds</span>
          </div>

          <div className="settings-item">
            <div>
              <h3>Recovery Health Check</h3>
              <p>Maximum recovery verification period</p>
            </div>
            <span>30 seconds</span>
          </div>
        </div>
      </div>

      <div className="settings-footer">
        <ShieldCheck size={21} />
        <div>
          <h3>RESQ System Information</h3>
          <p>
            AI-powered microservice monitoring, failure diagnosis and automated
            recovery platform.
          </p>
        </div>
      </div>
    </div>
  );
}

export default Settings;
