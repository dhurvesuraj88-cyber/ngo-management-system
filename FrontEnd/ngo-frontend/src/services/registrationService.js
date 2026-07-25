import axiosInstance from './axiosInstance';

// Registration is a 1:1 child of an NGO — there is no registrationId,
// no delete endpoint, and no "list all" endpoint on the backend.

export async function createRegistration(ngoId, data) {
  const response = await axiosInstance.post(`/${ngoId}/registration`, data);
  return response.data;
}

export async function updateRegistration(ngoId, data) {
  const response = await axiosInstance.put(`/${ngoId}/registration`, data);
  return response.data;
}

export async function getRegistration(ngoId) {
  const response = await axiosInstance.get(`/${ngoId}/registration`);
  return response.data;
}
