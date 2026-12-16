import {
  BrowserRouter,
  Routes,
  Route,
  NavLink,
  useLocation,
} from "react-router-dom";

import {
  ShieldCheck,
  LayoutDashboard,
  Server,
  AlertTriangle,
  BrainCircuit,
  RefreshCw,
  Settings,
  Activity,
} from "lucide-react";

import Dashboard from "./pages/Dashboard";
import Services from "./pages/Services";
import Incidents from "./pages/Incidents";
import Diagnosis from "./pages/Diagnosis";
import Recovery from "./pages/Recovery";
import SettingsPage from "./pages/Settings";

import "./styles/Global.css";

const navigation = [
  { name: "Overview", path: "/", icon: LayoutDashboard },
  { name: "Services", path: "/services", icon: Server },
  { name: "Incidents", path: "/incidents", icon: AlertTriangle },
  { name: "AI Diagnosis", path: "/diagnosis", icon: BrainCircuit },
  { name: "Recovery", path: "/recovery", icon: RefreshCw },
  { name: "Settings", path: "/settings", icon: Settings },
];

function AppLayout() {
  const location = useLocation();

  const currentPage =
    navigation.find((item) => item.path === location.pathname)?.name ||
    "Overview";

  return (
    <div className="app-container">
      <header className="top-navbar">
        <div className="brand">
          <div className="brand-icon">
            <ShieldCheck size={25} />
          </div>
          <div>
            <h2>RESQ</h2>
            <span>AI OPERATIONS</span>
          </div>
        </div>

        <nav className="top-navigation">
          {navigation.map((item) => {
            const Icon = item.icon;

            return (
              <NavLink
                key={item.path}
                to={item.path}
                end={item.path === "/"}
                className={({ isActive }) =>
                  `top-nav-link ${isActive ? "active" : ""}`
                }
              >
                <Icon size={17} />
                <span>{item.name}</span>
              </NavLink>
            );
          })}
        </nav>

        <div className="navbar-status">
          <span className="navbar-status-dot"></span>
          <span>MONITORING</span>
        </div>
      </header>

      <main className="main-content">
        <div className="page-topline">
          <div>
            <span>RESQ / </span>
            <strong>{currentPage}</strong>
          </div>

          <div className="page-system-indicator">
            <Activity size={15} />
            System Control Center
          </div>
        </div>

        <Routes>
          <Route path="/" element={<Dashboard />} />
          <Route path="/services" element={<Services />} />
          <Route path="/incidents" element={<Incidents />} />
          <Route path="/diagnosis" element={<Diagnosis />} />
          <Route path="/recovery" element={<Recovery />} />
          <Route path="/settings" element={<SettingsPage />} />
        </Routes>
      </main>
    </div>
  );
}

function App() {
  return (
    <BrowserRouter>
      <AppLayout />
    </BrowserRouter>
  );
}

export default App;
