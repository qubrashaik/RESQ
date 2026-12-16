import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8084",
  timeout: 10000,
  headers: {
    "Content-Type": "application/json",
  },
});

// Get health status of all microservices
export const getServiceHealth = async () => {
  const response = await api.get("/api/health");
  return response.data;
};

// Get all recorded incidents
export const getIncidents = async () => {
  const response = await api.get("/api/incidents");
  return response.data;
};

export default api;
