// Role-Based Access Control (RBAC) Permission Matrix
export const ROLE_PERMISSIONS = {
  'Super Admin': {
    description: 'Full System Control & All Module Permissions',
    allowedModules: [
      'dashboard', 'profile', 'donors', 'donations', 'campaigns', 'beneficiaries',
      'volunteers', 'projects', 'employees', 'events', 'inventory', 'assets',
      'finance', 'csr', 'compliance', 'documents', 'complaints', 'vendors',
      'reports', 'users'
    ],
    canCreate: () => true,
    canEdit: () => true,
    canDelete: () => true,
    canApprove: () => true,
    canAudit: () => true
  },

  'NGO Admin': {
    description: 'User Creation, NGO Profile Edit, User View, Donor View & Project View',
    allowedModules: ['dashboard', 'profile', 'users', 'donors', 'projects', 'reports'],
    canCreate: (mod) => mod === 'users',
    canEdit: (mod) => ['users', 'profile'].includes(mod),
    canDelete: () => false,
    canApprove: () => false,
    canAudit: () => false
  },

  'Accountant': {
    description: 'Finance & Payments, NGO Profile Edit, Donations, Reports & Vendor View',
    allowedModules: ['dashboard', 'profile', 'finance', 'donations', 'donors', 'vendors', 'reports'],
    canCreate: (mod) => ['finance', 'donations'].includes(mod),
    canEdit: (mod) => ['finance', 'donations', 'profile'].includes(mod),
    canDelete: () => false,
    canApprove: (mod) => mod === 'finance',
    canAudit: () => false
  },

  'HR Manager': {
    description: 'Employee Creation & Updates, Payroll Management, Assets & Volunteer View',
    allowedModules: ['dashboard', 'profile', 'employees', 'assets', 'volunteers', 'reports'],
    canCreate: (mod) => mod === 'employees',
    canEdit: (mod) => mod === 'employees',
    canDelete: () => false,
    canApprove: () => false,
    canAudit: () => false
  },

  'Project Manager': {
    description: 'Project Creation & Updates, Task Assignment, Events, Inventory & Assets',
    allowedModules: ['dashboard', 'profile', 'projects', 'events', 'inventory', 'assets', 'reports'],
    canCreate: (mod) => ['projects', 'events'].includes(mod),
    canEdit: (mod) => ['projects', 'events'].includes(mod),
    canDelete: () => false,
    canApprove: () => false,
    canAudit: () => false
  },

  'Volunteer Coordinator': {
    description: 'Volunteer Creation & Updates, Event Management & Beneficiary View',
    allowedModules: ['dashboard', 'profile', 'volunteers', 'events', 'beneficiaries', 'reports'],
    canCreate: (mod) => ['volunteers', 'events'].includes(mod),
    canEdit: (mod) => ['volunteers', 'events'].includes(mod),
    canDelete: () => false,
    canApprove: () => false,
    canAudit: () => false
  },

  'Data Entry Operator': {
    description: 'Data Entry & Record Updates Only (Profile Read-Only)',
    allowedModules: [
      'dashboard', 'profile', 'donors', 'donations', 'campaigns', 'beneficiaries',
      'volunteers', 'projects', 'employees', 'events', 'inventory', 'assets',
      'vendors', 'complaints', 'documents'
    ],
    canCreate: () => true,
    canEdit: (mod) => mod !== 'profile',
    canDelete: () => false,
    canApprove: () => false,
    canAudit: () => false
  },

  'Auditor': {
    description: 'View Reports & Perform Audit Analysis across Financial & Compliance Telemetry',
    allowedModules: ['dashboard', 'profile', 'reports', 'compliance', 'finance', 'csr', 'documents', 'donors', 'donations'],
    canCreate: () => false,
    canEdit: () => false,
    canDelete: () => false,
    canApprove: () => false,
    canAudit: () => true
  },

  'User': {
    description: 'Standard Member Read-Only Portal Access',
    allowedModules: ['dashboard', 'profile', 'projects', 'campaigns', 'events', 'reports'],
    canCreate: () => false,
    canEdit: () => false,
    canDelete: () => false,
    canApprove: () => false,
    canAudit: () => false
  }
};

export const getRoleConfig = (roleName) => {
  return ROLE_PERMISSIONS[roleName] || ROLE_PERMISSIONS['Super Admin'];
};

