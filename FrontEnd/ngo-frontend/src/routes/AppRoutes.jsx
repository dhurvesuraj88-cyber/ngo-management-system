import { Routes, Route } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import { ROUTES } from './routePaths';

import LoginPage from '../pages/LoginPage';
import DashboardPage from '../pages/DashboardPage';
import NgoListPage from '../pages/NgoListPage';
import NgoFormPage from '../pages/NgoFormPage';
import NgoDetailsPage from '../pages/NgoDetailsPage';
import RegistrationFormPage from '../pages/RegistrationFormPage';
import TaxDetailsFormPage from '../pages/TaxDetailsFormPage';
import TaxExemptionFormPage from '../pages/TaxExemptionFormPage';
import FcraFormPage from '../pages/FcraFormPage';
import BankAccountsPage from '../pages/BankAccountsPage';
import BankAccountFormPage from '../pages/BankAccountFormPage';
import BranchesPage from '../pages/BranchesPage';
import BranchFormPage from '../pages/BranchFormPage';
import NotFoundPage from '../pages/NotFoundPage';

function AppRoutes() {
  return (
    <Routes>
      {/* Login has no sidebar/header chrome */}
      <Route path={ROUTES.LOGIN} element={<LoginPage />} />

      {/* Every other route shares the dashboard shell */}
      <Route element={<DashboardLayout />}>
        <Route path={ROUTES.DASHBOARD} element={<DashboardPage />} />

        <Route path={ROUTES.NGO_LIST} element={<NgoListPage />} />
        <Route path={ROUTES.NGO_NEW} element={<NgoFormPage />} />
        <Route path={ROUTES.NGO_EDIT} element={<NgoFormPage />} />
        <Route path={ROUTES.NGO_DETAILS} element={<NgoDetailsPage />} />

        <Route path={ROUTES.REGISTRATION_FORM} element={<RegistrationFormPage />} />
        <Route path={ROUTES.TAX_DETAILS_FORM} element={<TaxDetailsFormPage />} />
        <Route path={ROUTES.TAX_EXEMPTION_FORM} element={<TaxExemptionFormPage />} />
        <Route path={ROUTES.FCRA_FORM} element={<FcraFormPage />} />

        <Route path={ROUTES.BANK_ACCOUNTS} element={<BankAccountsPage />} />
        <Route path={ROUTES.BANK_ACCOUNT_NEW} element={<BankAccountFormPage />} />
        <Route path={ROUTES.BANK_ACCOUNT_EDIT} element={<BankAccountFormPage />} />

        <Route path={ROUTES.BRANCHES} element={<BranchesPage />} />
        <Route path={ROUTES.BRANCH_NEW} element={<BranchFormPage />} />
        <Route path={ROUTES.BRANCH_EDIT} element={<BranchFormPage />} />

        <Route path="*" element={<NotFoundPage />} />
      </Route>
    </Routes>
  );
}

export default AppRoutes;
