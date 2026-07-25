// Centralized route paths. Import from here instead of hardcoding strings,
// so a path only ever needs to change in one place.
export const ROUTES = {
  LOGIN: '/login',
  DASHBOARD: '/',

  NGO_LIST: '/ngos',
  NGO_NEW: '/ngos/new',
  NGO_EDIT: '/ngos/:ngoId/edit',
  NGO_DETAILS: '/ngos/:ngoId',

  REGISTRATION_FORM: '/ngos/:ngoId/registration/edit',
  TAX_DETAILS_FORM: '/ngos/:ngoId/tax-details/edit',
  TAX_EXEMPTION_FORM: '/ngos/:ngoId/tax-exemption/edit',
  FCRA_FORM: '/ngos/:ngoId/fcra/edit',

  BANK_ACCOUNTS: '/ngos/:ngoId/bank-accounts',
  BANK_ACCOUNT_NEW: '/ngos/:ngoId/bank-accounts/new',
  BANK_ACCOUNT_EDIT: '/ngos/:ngoId/bank-accounts/:accountId/edit',

  BRANCHES: '/ngos/:ngoId/branches',
  BRANCH_NEW: '/ngos/:ngoId/branches/new',
  BRANCH_EDIT: '/ngos/:ngoId/branches/:branchId/edit',
};

// Helper builders for routes that need real IDs substituted in, so calling
// code writes buildRoute.ngoDetails(id) instead of hand-building template strings.
export const buildRoute = {
  ngoEdit: (ngoId) => `/ngos/${ngoId}/edit`,
  ngoDetails: (ngoId) => `/ngos/${ngoId}`,
  registrationForm: (ngoId) => `/ngos/${ngoId}/registration/edit`,
  taxDetailsForm: (ngoId) => `/ngos/${ngoId}/tax-details/edit`,
  taxExemptionForm: (ngoId) => `/ngos/${ngoId}/tax-exemption/edit`,
  fcraForm: (ngoId) => `/ngos/${ngoId}/fcra/edit`,
  bankAccounts: (ngoId) => `/ngos/${ngoId}/bank-accounts`,
  bankAccountNew: (ngoId) => `/ngos/${ngoId}/bank-accounts/new`,
  bankAccountEdit: (ngoId, accountId) => `/ngos/${ngoId}/bank-accounts/${accountId}/edit`,
  branches: (ngoId) => `/ngos/${ngoId}/branches`,
  branchNew: (ngoId) => `/ngos/${ngoId}/branches/new`,
  branchEdit: (ngoId, branchId) => `/ngos/${ngoId}/branches/${branchId}/edit`,
};
