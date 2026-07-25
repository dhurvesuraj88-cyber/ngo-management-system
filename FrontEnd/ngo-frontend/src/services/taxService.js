import axiosInstance from './axiosInstance';

// Tax Details (PAN/GST) is a 1:1 child of an NGO — no taxDetailsId,
// no delete endpoint, no "list all" endpoint.

export async function createTaxDetails(ngoId, data) {
  const response = await axiosInstance.post(`/${ngoId}/tax-details`, data);
  return response.data;
}

export async function updateTaxDetails(ngoId, data) {
  const response = await axiosInstance.put(`/${ngoId}/tax-details`, data);
  return response.data;
}

export async function getTaxDetails(ngoId) {
  const response = await axiosInstance.get(`/${ngoId}/tax-details`);
  return response.data;
}
