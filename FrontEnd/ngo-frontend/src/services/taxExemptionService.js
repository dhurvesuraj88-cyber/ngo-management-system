import axiosInstance from './axiosInstance';

// Tax Exemption (12A/80G) is a 1:1 child of an NGO — no id, no delete
// endpoint, no "list all" endpoint.

export async function createTaxExemption(ngoId, data) {
  const response = await axiosInstance.post(`/${ngoId}/tax-exemption`, data);
  return response.data;
}

export async function updateTaxExemption(ngoId, data) {
  const response = await axiosInstance.put(`/${ngoId}/tax-exemption`, data);
  return response.data;
}

export async function getTaxExemption(ngoId) {
  const response = await axiosInstance.get(`/${ngoId}/tax-exemption`);
  return response.data;
}
