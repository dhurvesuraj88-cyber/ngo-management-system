import React, { useState } from 'react';
import NgoSidebar from './dashboard/NgoSidebar';
import NgoHeader from './dashboard/NgoHeader';
import ModuleWorkspace from './dashboard/ModuleWorkspace';
import ProfileModal from './dashboard/modals/ProfileModal';
import SettingsModal from './dashboard/modals/SettingsModal';
import './RoleDashboard.css';

const moduleTitles = {
  dashboard: 'SANWAAD Executive Master Dashboard',
  profile: 'NGO Profile & Registration Management',
  donors: 'Donor Directory & 80G Tax Receipts',
  donations: 'Donations & QR Code Payments',
  beneficiaries: 'Beneficiary Registration & Aid Logs',
  volunteers: 'Volunteer Roster & Duty Dispatch',
  employees: 'Employee Management & Payroll',
  projects: 'Field Projects & Milestone Tracker',
  events: 'Events Calendar & Attendance',
  inventory: 'Inventory Master & Asset Register',
  accounting: 'Financial Ledger & Expense Vouchers',
  vendors: 'Vendor Directory & Purchase Orders',
  csr: 'CSR Corporate Partnerships & Compliance',
  documents: 'Document Vault & Permission Matrix',
  complaints: 'Grievance & Complaint Ticketing',
};

const RoleDashboard = ({ user, onLogout, onReturnToSite }) => {
  const [isSidebarOpen, setIsSidebarOpen] = useState(true);
  const [activeModule, setActiveModule] = useState('dashboard');

  // Modals
  const [isProfileOpen, setIsProfileOpen] = useState(false);
  const [isSettingsOpen, setIsSettingsOpen] = useState(false);

  const activeTitle = moduleTitles[activeModule] || 'SANWAAD Management Portal';

  return (
    <div className={`sanwaad-portal-layout ${isSidebarOpen ? 'sidebar-expanded' : 'sidebar-collapsed'}`}>
      {/* 1. Blue Theme Sidebar with Cross Icon */}
      <NgoSidebar
        activeModule={activeModule}
        onSelectModule={(modId) => setActiveModule(modId)}
        isOpen={isSidebarOpen}
        onCloseSidebar={() => setIsSidebarOpen(false)}
      />

      {/* 2. Main Portal Wrapper */}
      <div className="portal-main-wrapper">
        {/* Top Header */}
        <NgoHeader
          activeModuleTitle={activeTitle}
          isSidebarOpen={isSidebarOpen}
          onToggleSidebar={(val) => setIsSidebarOpen(val)}
          onOpenProfile={() => setIsProfileOpen(true)}
          onOpenSettings={() => setIsSettingsOpen(true)}
          onReturnToSite={onReturnToSite}
          user={user}
          onLogout={onLogout}
        />

        {/* Dynamic Module Content Area */}
        <main className="portal-content-body">
          <ModuleWorkspace activeModuleId={activeModule} />
        </main>
      </div>

      {/* Profile Modal */}
      <ProfileModal
        isOpen={isProfileOpen}
        onClose={() => setIsProfileOpen(false)}
        user={user}
      />

      {/* Settings Modal */}
      <SettingsModal
        isOpen={isSettingsOpen}
        onClose={() => setIsSettingsOpen(false)}
      />
    </div>
  );
};

export default RoleDashboard;
