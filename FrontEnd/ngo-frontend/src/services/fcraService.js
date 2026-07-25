import axiosInstance from './axiosInstance';

// FCRA is a 1:1 child of an NGO — no id, no delete endpoint,
// no "list all" endpoint.

export async function createFcra(ngoId, data) {
  const response = await axiosInstance.post(`/${ngoId}/fcra`, data);
  return response.data;
}

export async function updateFcra(ngoId, data) {
  const response = await axiosInstance.put(`/${ngoId}/fcra`, data);
  return response.data;
}

export async function getFcra(ngoId) {
  const response = await axiosInstance.get(`/${ngoId}/fcra`);
  return response.data;
}
