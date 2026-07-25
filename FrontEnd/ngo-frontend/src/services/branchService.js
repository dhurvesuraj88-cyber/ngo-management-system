import axiosInstance from './axiosInstance';

// Branches are a 1:many child of an NGO with full CRUD.

export async function createBranch(ngoId, data) {
  const response = await axiosInstance.post(`/${ngoId}/branches`, data);
  return response.data;
}

export async function updateBranch(ngoId, branchId, data) {
  const response = await axiosInstance.put(`/${ngoId}/branches/${branchId}`, data);
  return response.data;
}

export async function getBranch(ngoId, branchId) {
  const response = await axiosInstance.get(`/${ngoId}/branches/${branchId}`);
  return response.data;
}

export async function getAllBranches(ngoId) {
  const response = await axiosInstance.get(`/${ngoId}/branches`);
  return response.data;
}

export async function deleteBranch(ngoId, branchId) {
  await axiosInstance.delete(`/${ngoId}/branches/${branchId}`);
}
