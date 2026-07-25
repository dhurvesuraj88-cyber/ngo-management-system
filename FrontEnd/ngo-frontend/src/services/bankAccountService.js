import axiosInstance from './axiosInstance';

// Bank Accounts are a 1:many child of an NGO with full CRUD.

export async function createBankAccount(ngoId, data) {
  const response = await axiosInstance.post(`/${ngoId}/bank-accounts`, data);
  return response.data;
}

export async function updateBankAccount(ngoId, accountId, data) {
  const response = await axiosInstance.put(`/${ngoId}/bank-accounts/${accountId}`, data);
  return response.data;
}

export async function getBankAccount(ngoId, accountId) {
  const response = await axiosInstance.get(`/${ngoId}/bank-accounts/${accountId}`);
  return response.data;
}

export async function getAllBankAccounts(ngoId) {
  const response = await axiosInstance.get(`/${ngoId}/bank-accounts`);
  return response.data;
}

export async function deleteBankAccount(ngoId, accountId) {
  await axiosInstance.delete(`/${ngoId}/bank-accounts/${accountId}`);
}
