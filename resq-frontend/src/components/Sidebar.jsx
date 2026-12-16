import { NavLink } from "react-router-dom";
import {
  LayoutDashboard,
  Server,
  AlertTriangle,
  BrainCircuit,
  RefreshCw,
  Settings,
  ShieldCheck,
} from "lucide-react";
import "./Sidebar.css";

const menuItems = [
  { name: "Overview", path: "/", icon: LayoutDashboard },
  { name: "Services", path: "/services", icon: Server },
  { name: "Incidents", path: "/incidents", icon: AlertTriangle },
  { name: "AI Diagnosis", path: "/diagnosis", icon: BrainCircuit },
  { name: "Recovery", path: "/recovery", icon: RefreshCw },
  { name: "Settings", path: "/settings", icon: Settings },
];

function Sidebar() {
  return (
    <aside className="sidebar">
      <div className="sidebar-logo">
        <ShieldCheck size={28} />
        <h2>RESQ</h2>
      </div>

      <p className="sidebar-label">MAIN MENU</p>

      <nav className="sidebar-nav">
        {menuItems.map((item) => {
          const Icon = item.icon;

          return (
            <NavLink
              key={item.path}
              to={item.path}
              end={item.path === "/"}
              className={({ isActive }) =>
                `nav-item ${isActive ? "active" : ""}`
              }
            >
              <Icon size={19} />
              <span>{item.name}</span>
            </NavLink>
          );
        })}
      </nav>

      <div className="sidebar-footer">
        <div className="sidebar-footer-icon">
          <ShieldCheck size={20} />
        </div>
        <div>
          <h4>RESQ Admin</h4>
          <p>System Monitor</p>
        </div>
      </div>
    </aside>
  );
}

export default Sidebar;
