import axiosInstance from './axiosInstance';

// Maps 1:1 to the NGO section of NgoProfileController (base path /api/ngos).

export async function createNgo(data) {
  const response = await axiosInstance.post('/', data);
  return response.data;
}

export async function updateNgo(ngoId, data) {
  const response = await axiosInstance.put(`/${ngoId}`, data);
  return response.data;
}

export async function getNgo(ngoId) {
  const response = await axiosInstance.get(`/${ngoId}`);
  return response.data;
}

export async function getAllNgos() {
  const response = await axiosInstance.get('/');
  return response.data;
}

export async function deleteNgo(ngoId) {
  await axiosInstance.delete(`/${ngoId}`);
}

// GET /api/ngos/{ngoId}/complete-profile -> CompleteNgoProfileResponse
// { ngo, registration, taxDetails, taxExemption, fcra, bankAccounts[], branches[] }
export async function getCompleteProfile(ngoId) {
  const response = await axiosInstance.get(`/${ngoId}/complete-profile`);
  return response.data;
}
