# Multi-Role Auth System & Portal Dashboard

Add a top-right **Login Button** and a comprehensive **Multi-Role Authentication & Portal System** supporting 8 NGO organizational roles.

---

## Requested Roles
1. **SUPER ADMIN**
2. **NGO ADMIN**
3. **ACCOUNTANT**
4. **PROJECT MANAGER**
5. **VOLUNTEER COORDINATOR**
6. **DATA ENTRY OPERATOR**
7. **AUDITOR**
8. **READ ONLY USERS**

---

## Key Features & User Flow

### 1. Top Right Login Access
- Update `Navbar.jsx` top-bar & header with a prominent **"🔑 Portal Login"** button.

### 2. Multi-Tab Authentication Modal / Page (`AuthModal.jsx`)
- **Login Tab**:
  - **Role Selection Dropdown** featuring all 8 requested roles.
  - Email / Staff ID input.
  - Password input.
  - **Forgot Password** interactive link.
  - Quick demo auto-fill selector for fast testing of any role.
- **Register Tab**:
  - Full Name
  - Email Address
  - Requested Role selector dropdown
  - Password & Confirm Password
- **Forgot Password View**:
  - Email address input for instant password reset link & OTP verification simulation.

### 3. Role-Based Portal Dashboard (`RoleDashboard.jsx`)
- Displays customized management portal view based on selected role upon login:
  - **Super Admin**: System governance, user role management, global configuration.
  - **NGO Admin**: High-level operations, CSR partner contracts, strategy.
  - **Accountant**: Financial ledger, 80G tax receipt generation, donation audits.
  - **Project Manager**: Milestone tracking, village project allocation, budgets.
  - **Volunteer Coordinator**: Volunteer onboarding, event staffing, certificates.
  - **Data Entry Operator**: Beneficiary record entries, ration distribution logs.
  - **Auditor**: Read-only financial compliance & geo-tagged verification checks.
  - **Read Only Users**: View-only analytical reports and public impact statistics.
- Includes **Logout** button and **"Return to Public Site"** navigation.

---

## Proposed Changes

### [MODIFY] [Navbar.jsx](file:///c:/Users/dell/Desktop/NGO/ngo-landing-page-ui/src/components/Navbar.jsx)
- Add Login button at top-right of the top bar and navbar drawer.

### [NEW] [AuthModal.jsx](file:///c:/Users/dell/Desktop/NGO/ngo-landing-page-ui/src/components/modals/AuthModal.jsx)
### [NEW] [AuthModal.css](file:///c:/Users/dell/Desktop/NGO/ngo-landing-page-ui/src/components/modals/AuthModal.css)
- Implement multi-role login dropdown, registration form, and forgot password flow.

### [NEW] [RoleDashboard.jsx](file:///c:/Users/dell/Desktop/NGO/ngo-landing-page-ui/src/components/RoleDashboard.jsx)
### [NEW] [RoleDashboard.css](file:///c:/Users/dell/Desktop/NGO/ngo-landing-page-ui/src/components/RoleDashboard.css)
- Implement role-specific portal view after authentication.

### [MODIFY] [LandingPage.jsx](file:///c:/Users/dell/Desktop/NGO/ngo-landing-page-ui/src/pages/LandingPage.jsx)
- Wire authentication state, login modal triggers, and role dashboard toggle.

---

## Verification Plan
- Verify top-right Login button rendering.
- Verify role dropdown contains all 8 requested roles: SUPER ADMIN, NGO ADMIN, ACCOUNTANT, PROJECT MANAGER, VOLUNTEER COORDINATOR, DATA ENTRY OPERATOR, AUDITOR, READ ONLY USERS.
- Verify tab switching between Login, Register, and Forgot Password.
- Test login with any role and verify the Role Dashboard renders with role-specific privileges.
- Execute `npm run build` to confirm zero compilation errors.
