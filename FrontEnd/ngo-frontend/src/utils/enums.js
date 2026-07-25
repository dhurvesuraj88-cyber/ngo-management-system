// Mirrors the backend enums exactly (com.ngo.profile.entity.enums.*).
// Used to build MUI Select options and to render human-readable labels
// for values coming back from the API.

export const NGO_TYPE = ['TRUST', 'SOCIETY', 'SECTION_8_COMPANY', 'PRIVATE_FOUNDATION', 'PUBLIC_FOUNDATION', 'OTHER'];
export const NGO_STATUS = ['ACTIVE', 'INACTIVE', 'SUSPENDED', 'UNDER_REVIEW', 'DEREGISTERED'];
export const REGISTRATION_TYPE = ['TRUST_DEED', 'SOCIETY_REGISTRATION', 'SECTION_8_INCORPORATION', 'OTHER'];
export const ACCOUNT_TYPE = ['SAVINGS', 'CURRENT', 'OVERDRAFT'];
export const BRANCH_TYPE = ['HEAD_OFFICE', 'REGIONAL_OFFICE', 'FIELD_OFFICE', 'PROJECT_OFFICE'];
export const RECORD_STATUS = ['ACTIVE', 'INACTIVE'];

// "SECTION_8_COMPANY" -> "Section 8 Company"
export function enumToLabel(value) {
  if (!value) return '';
  return value
    .toLowerCase()
    .split('_')
    .map((word) => word.charAt(0).toUpperCase() + word.slice(1))
    .join(' ');
}

export function enumOptions(values) {
  return values.map((value) => ({ value, label: enumToLabel(value) }));
}
