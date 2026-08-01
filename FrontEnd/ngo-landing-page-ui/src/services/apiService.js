import axios from "axios";

// Default Spring Boot backend API base URL
const DEFAULT_API_BASE = "http://localhost:8080/api";

const getApiBaseUrl = () => {
  return localStorage.getItem("SANWAAD_API_BASE_URL") || DEFAULT_API_BASE;
};

const createApiClient = () => {
  return axios.create({
    baseURL: getApiBaseUrl(),
    headers: {
      "Content-Type": "application/json",
      Accept: "application/json",
    },
    timeout: 5000,
  });
};

export const updateApiBaseUrl = (newUrl) => {
  localStorage.setItem("SANWAAD_API_BASE_URL", newUrl);
};

export const fetchModuleData = async (endpoint, fallbackData) => {
  try {
    const client = createApiClient();
    const response = await client.get(endpoint);
    return (response && response.data && Array.isArray(response.data) && response.data.length > 0)
      ? response.data
      : fallbackData;
  } catch (error) {
    console.warn(`[SANWAAD API] Connection to ${endpoint} failed or offline. Using local dataset.`, error.message);
    return fallbackData;
  }
};

export const createModuleRecord = async (endpoint, record, fallbackList) => {
  try {
    const client = createApiClient();
    const response = await client.post(endpoint, record);
    if (response && response.data && typeof response.data === 'object' && Object.keys(response.data).length > 0) {
      return response.data;
    }
  } catch (error) {
    console.warn(`[SANWAAD API] POST to ${endpoint} failed. Simulating local creation.`, error.message);
  }
  const newRecord = { ...record, id: record.id || Date.now() };
  return newRecord;
};

export const updateModuleRecord = async (endpoint, id, record) => {
  try {
    const client = createApiClient();
    const response = await client.put(`${endpoint}/${id}`, record);
    if (response && response.data && typeof response.data === 'object' && Object.keys(response.data).length > 0) {
      return response.data;
    }
  } catch (error) {
    console.warn(`[SANWAAD API] PUT to ${endpoint}/${id} failed. Simulating local update.`, error.message);
  }
  return { ...record, id };
};

export const deleteModuleRecord = async (endpoint, id) => {
  try {
    const client = createApiClient();
    await client.delete(`${endpoint}/${id}`);
    return true;
  } catch (error) {
    console.warn(`[SANWAAD API] DELETE to ${endpoint}/${id} failed. Simulating local removal.`, error.message);
    return true;
  }
};
