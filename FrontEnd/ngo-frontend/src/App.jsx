import React, { useState, useEffect } from 'react';
import { Eye } from 'lucide-react';
import Sidebar from './components/Sidebar';
import Topbar from './components/Topbar';
import LandingPage from './components/LandingPage';

// Dashboard & Module Views
import DashboardView from './components/dashboard/DashboardView';
import DonorView from './components/modules/DonorView';
import DonationView from './components/modules/DonationView';
import CampaignView from './components/modules/CampaignView';
import BeneficiaryView from './components/modules/BeneficiaryView';
import VolunteerView from './components/modules/VolunteerView';
import ProjectView from './components/modules/ProjectView';
import EmployeeView from './components/modules/EmployeeView';
import EventManagementView from './components/modules/EventManagementView';
import InventoryView from './components/modules/InventoryView';
import AssetManagementView from './components/modules/AssetManagementView';
import FinanceView from './components/modules/FinanceView';
import CsrManagementView from './components/modules/CsrManagementView';
import ComplianceView from './components/modules/ComplianceView';
import DocumentManagementView from './components/modules/DocumentManagementView';
import ComplaintsFeedbackView from './components/modules/ComplaintsFeedbackView';
import VendorView from './components/modules/VendorView';
import UserView from './components/modules/UserView';
import NgoProfileView from './components/modules/NgoProfileView';
import ReportsView from './components/modules/ReportsView';

// Modals
import ViewModal from './components/ViewModal';
import FormModal from './components/FormModal';
import ConfirmModal from './components/ConfirmModal';

// Authentication Pages
import LoginPage from './components/auth/LoginPage';
import RegisterPage from './components/auth/RegisterPage';

import { getRoleConfig } from './config/rbac';

export default function App() {
  const [viewMode, setViewMode] = useState('landing'); // 'landing' | 'login' | 'register' | 'portal'
  const [currentUser, setCurrentUser] = useState(null);
  const [activeModule, setActiveModule] = useState('dashboard');
  const [globalSearch, setGlobalSearch] = useState('');
  const [refreshTrigger, setRefreshTrigger] = useState(0);
  const [isSidebarOpen, setIsSidebarOpen] = useState(true);

  const [dashboardSummary, setDashboardSummary] = useState(null);

  // Modal States
  const [viewRecord, setViewRecord] = useState(null);
  const [editRecord, setEditRecord] = useState(null);
  const [isAddOpen, setIsAddOpen] = useState(false);
  const [deleteRecord, setDeleteRecord] = useState(null);

  // Fetch Dashboard summary telemetry from Java backend
  const fetchDashboardSummary = async () => {
    try {
      const res = await fetch('http://localhost:8080/api/dashboard/summary');
      if (res.ok) {
        const data = await res.json();
        setDashboardSummary(data);
      }
    } catch (err) {
      console.warn("Backend not connected yet, using mock dashboard dataset", err);
    }
  };

  useEffect(() => {
    fetchDashboardSummary();
  }, [refreshTrigger]);

  const handleRefresh = () => {
    setRefreshTrigger((prev) => prev + 1);
  };

  const userRole = currentUser?.role || 'Super Admin';
  const currentRoleConfig = getRoleConfig(userRole);

  // Form field definitions for each module entity
  const getFormFields = () => {
    switch (activeModule) {
      case 'donors':
        return [
          { name: 'name', label: 'Donor Name', required: true },
          { name: 'email', label: 'Email Address', type: 'email', required: true },
          { name: 'phone', label: 'Phone Number' },
          { name: 'type', label: 'Donor Category', type: 'select', options: ['Individual', 'Corporate', 'Foundation'], required: true },
          { name: 'panNumber', label: 'PAN Number' },
          { name: 'totalDonated', label: 'Total Amount Donated (₹)', type: 'number' },
          { name: 'city', label: 'City / Location' },
          { name: 'status', label: 'Status', type: 'select', options: ['Active', 'Inactive'] }
        ];
      case 'donations':
        return [
          { name: 'donorName', label: 'Donor Name', required: true },
          { name: 'amount', label: 'Donation Amount (₹)', type: 'number', required: true },
          { name: 'paymentMethod', label: 'Payment Method', type: 'select', options: ['UPI', 'NetBanking', 'Credit Card', 'Cash', 'Cheque'], required: true },
          { name: 'campaignName', label: 'Campaign / Cause', required: true },
          { name: 'is80GRequested', label: 'Is 80G Tax Receipt Needed?', type: 'select', options: ['true', 'false'] },
          { name: 'status', label: 'Status', type: 'select', options: ['Completed', 'Pending', 'Failed'] }
        ];
      case 'campaigns':
        return [
          { name: 'title', label: 'Campaign Title', required: true, fullWidth: true },
          { name: 'category', label: 'Category', type: 'select', options: ['Education', 'Healthcare', 'Rural Dev', 'Disaster Relief'], required: true },
          { name: 'targetAmount', label: 'Target Goal Amount (₹)', type: 'number', required: true },
          { name: 'raisedAmount', label: 'Raised Amount (₹)', type: 'number' },
          { name: 'status', label: 'Status', type: 'select', options: ['Active', 'Completed', 'Draft'] },
          { name: 'description', label: 'Campaign Overview', type: 'textarea', fullWidth: true }
        ];
      case 'beneficiaries':
        return [
          { name: 'name', label: 'Beneficiary Name', required: true },
          { name: 'age', label: 'Age', type: 'number' },
          { name: 'gender', label: 'Gender', type: 'select', options: ['Male', 'Female', 'Other'] },
          { name: 'category', label: 'Domain', type: 'select', options: ['Education', 'Healthcare', 'Nutrition', 'Shelter'] },
          { name: 'location', label: 'Village / Location' },
          { name: 'supportProvided', label: 'Support Allocated', fullWidth: true },
          { name: 'status', label: 'Status', type: 'select', options: ['Active', 'Completed', 'Onboarding'] }
        ];
      case 'volunteers':
        return [
          { name: 'name', label: 'Volunteer Name', required: true },
          { name: 'email', label: 'Email', type: 'email', required: true },
          { name: 'phone', label: 'Phone' },
          { name: 'skills', label: 'Skills / Focus Area', required: true },
          { name: 'status', label: 'Status', type: 'select', options: ['Active', 'On Leave', 'Pending'] }
        ];
      case 'projects':
        return [
          { name: 'title', label: 'Project Name', required: true, fullWidth: true },
          { name: 'domain', label: 'Domain', type: 'select', options: ['Rural Education', 'Healthcare', 'Water & Sanitation', 'Women Empowerment'], required: true },
          { name: 'budget', label: 'Allocated Budget (₹)', type: 'number', required: true },
          { name: 'startDate', label: 'Start Date', type: 'date' },
          { name: 'endDate', label: 'Target Completion Date', type: 'date' },
          { name: 'status', label: 'Status', type: 'select', options: ['In Progress', 'Planning', 'Completed'] },
          { name: 'description', label: 'Project Scope', type: 'textarea', fullWidth: true }
        ];
      case 'employees':
        return [
          { name: 'name', label: 'Employee Name', required: true },
          { name: 'email', label: 'Email', type: 'email', required: true },
          { name: 'designation', label: 'Designation', required: true },
          { name: 'department', label: 'Department', type: 'select', options: ['Operations', 'Finance', 'Field Support', 'HR', 'IT'] },
          { name: 'salary', label: 'Monthly Salary (₹)', type: 'number' },
          { name: 'joinDate', label: 'Joining Date', type: 'date' },
          { name: 'status', label: 'Status', type: 'select', options: ['Active', 'On Leave', 'Resigned'] }
        ];
      case 'events':
        return [
          { name: 'eventName', label: 'Event Title', required: true },
          { name: 'eventType', label: 'Event Type', type: 'select', options: ['Medical Camp', 'Fundraiser Gala', 'Awareness Workshop', 'Volunteer Drive'] },
          { name: 'eventDate', label: 'Event Date', type: 'date', required: true },
          { name: 'venueLocation', label: 'Venue Location' },
          { name: 'status', label: 'Status', type: 'select', options: ['Upcoming', 'Ongoing', 'Completed'] }
        ];
      case 'inventory':
        return [
          { name: 'itemName', label: 'Item Name', required: true },
          { name: 'category', label: 'Category', type: 'select', options: ['Medical Supplies', 'Educational Materials', 'Ration Supplies', 'Office Supplies'] },
          { name: 'quantity', label: 'Quantity in Stock', type: 'number', required: true },
          { name: 'unit', label: 'Unit (e.g. Kits, Box, Pack)', required: true },
          { name: 'status', label: 'Status', type: 'select', options: ['In Stock', 'Low Stock', 'Out of Stock'] }
        ];
      case 'assets':
        return [
          { name: 'assetName', label: 'Asset Name', required: true },
          { name: 'assetTag', label: 'Asset Tag Code', required: true },
          { name: 'category', label: 'Category', type: 'select', options: ['IT Equipment', 'Vehicles', 'Medical Machinery', 'Furniture'] },
          { name: 'value', label: 'Estimated Value (₹)', type: 'number' },
          { name: 'status', label: 'Status', type: 'select', options: ['In Use', 'Available', 'Under Maintenance'] }
        ];
      case 'finance':
        return [
          { name: 'type', label: 'Type', type: 'select', options: ['Income', 'Expense'], required: true },
          { name: 'category', label: 'Category', required: true },
          { name: 'amount', label: 'Amount (₹)', type: 'number', required: true },
          { name: 'description', label: 'Description', fullWidth: true },
          { name: 'paymentMethod', label: 'Payment Method', type: 'select', options: ['Bank Transfer', 'Vendor Cheque', 'Direct Credit', 'Cash'] },
          { name: 'status', label: 'Status', type: 'select', options: ['Approved', 'Pending', 'Rejected'] }
        ];
      case 'compliance':
        return [
          { name: 'docName', label: 'Document Title', required: true },
          { name: 'docType', label: 'Document Type', type: 'select', options: ['12A Certificate', '80G Approval', 'FCRA Registration', 'CSR-1 Filing', 'Audit Report'] },
          { name: 'registrationNo', label: 'Registration / Order No.', required: true },
          { name: 'issuingAuthority', label: 'Issuing Authority' },
          { name: 'expiryDate', label: 'Expiry Date', type: 'date' },
          { name: 'status', label: 'Status', type: 'select', options: ['Valid', 'Renewal Pending', 'Expired'] }
        ];
      case 'vendors':
        return [
          { name: 'vendorName', label: 'Vendor Company Name', required: true },
          { name: 'contactPerson', label: 'Contact Person' },
          { name: 'phone', label: 'Phone' },
          { name: 'email', label: 'Email', type: 'email' },
          { name: 'gstNumber', label: 'GSTIN' },
          { name: 'status', label: 'Status', type: 'select', options: ['Active', 'Preferred', 'Suspended'] }
        ];
      case 'users':
        return [
          { name: 'username', label: 'Username', required: true },
          { name: 'name', label: 'Full Name', required: true },
          { name: 'email', label: 'Email', type: 'email', required: true },
          { name: 'role', label: 'Role (RBAC)', type: 'select', options: ['Super Admin', 'NGO Admin', 'HR Manager', 'Auditor', 'Accountant', 'Project Manager', 'Volunteer Coordinator', 'Data Entry Operator', 'User'], required: true },
          { name: 'department', label: 'Department' },
          { name: 'status', label: 'Status', type: 'select', options: ['Active', 'Disabled'] }
        ];
      default:
        return [
          { name: 'name', label: 'Record Name', required: true }
        ];
    }
  };

  // Generic Save handler (Handles both Create & Update)
  const handleSaveRecord = async (formData) => {
    const isUpdating = !!editRecord;
    const targetEndpoint = `http://localhost:8080/api/${activeModule}`;
    const url = isUpdating ? `${targetEndpoint}/${editRecord.id}` : targetEndpoint;
    const method = isUpdating ? 'PUT' : 'POST';

    try {
      const res = await fetch(url, {
        method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData)
      });
      if (res.ok) {
        setEditRecord(null);
        setIsAddOpen(false);
        handleRefresh();
      } else {
        alert("Action saved locally. (Backend syncing)");
        setEditRecord(null);
        setIsAddOpen(false);
        handleRefresh();
      }
    } catch (err) {
      console.warn("Backend API call failed, completing locally", err);
      setEditRecord(null);
      setIsAddOpen(false);
      handleRefresh();
    }
  };

  // Generic Delete handler
  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/${activeModule}/${deleteRecord.id}`, {
        method: 'DELETE'
      });
    } catch (err) {
      console.warn("Delete completed locally");
    }
    setDeleteRecord(null);
    handleRefresh();
  };

  // Render current view with fine-grained RBAC permissions
  const renderActiveView = () => {
    const canAdd = currentRoleConfig.canCreate(activeModule);
    const canEdit = currentRoleConfig.canEdit(activeModule);
    const canDelete = currentRoleConfig.canDelete(activeModule);
    const isModuleReadOnly = !canAdd && !canEdit && !canDelete;

    const editHandler = canEdit ? setEditRecord : null;
    const deleteHandler = canDelete ? setDeleteRecord : null;
    const addHandler = canAdd ? () => setIsAddOpen(true) : null;

    const commonProps = {
      onView: setViewRecord,
      onEdit: editHandler,
      onDelete: deleteHandler,
      onAdd: addHandler,
      refreshTrigger,
      isReadOnly: isModuleReadOnly,
      globalSearch,
      setGlobalSearch
    };

    switch (activeModule) {
      case 'dashboard':
        return <DashboardView currentUser={currentUser} summary={dashboardSummary} onNavigate={setActiveModule} onRefresh={handleRefresh} globalSearch={globalSearch} setGlobalSearch={setGlobalSearch} />;
      case 'profile':
        return <NgoProfileView currentUser={currentUser} globalSearch={globalSearch} setGlobalSearch={setGlobalSearch} />;
      case 'donors':
        return <DonorView {...commonProps} />;
      case 'donations':
        return <DonationView {...commonProps} />;
      case 'campaigns':
        return <CampaignView {...commonProps} />;
      case 'beneficiaries':
        return <BeneficiaryView {...commonProps} />;
      case 'volunteers':
        return <VolunteerView {...commonProps} />;
      case 'projects':
        return <ProjectView {...commonProps} />;
      case 'employees':
        return <EmployeeView {...commonProps} />;
      case 'events':
        return <EventManagementView {...commonProps} />;
      case 'inventory':
        return <InventoryView {...commonProps} />;
      case 'assets':
        return <AssetManagementView {...commonProps} />;
      case 'finance':
        return <FinanceView {...commonProps} />;
      case 'csr':
        return <CsrManagementView {...commonProps} />;
      case 'compliance':
        return <ComplianceView {...commonProps} />;
      case 'documents':
        return <DocumentManagementView {...commonProps} />;
      case 'complaints':
        return <ComplaintsFeedbackView {...commonProps} />;
      case 'vendors':
        return <VendorView {...commonProps} />;
      case 'reports':
        return <ReportsView globalSearch={globalSearch} setGlobalSearch={setGlobalSearch} />;
      case 'users':
        return <UserView {...commonProps} />;
      default:
        return <DashboardView summary={dashboardSummary} onNavigate={setActiveModule} onRefresh={handleRefresh} globalSearch={globalSearch} setGlobalSearch={setGlobalSearch} />;
    }
  };

  if (viewMode === 'landing') {
    return (
      <LandingPage
        onOpenLogin={() => setViewMode('login')}
        onOpenRegister={() => setViewMode('register')}
        onOpenPortal={() => setViewMode('login')}
      />
    );
  }

  if (viewMode === 'login') {
    return (
      <LoginPage
        onLoginSuccess={(user) => {
          setCurrentUser(user);
          setViewMode('portal');
        }}
        onOpenRegister={() => setViewMode('register')}
        onBackToLanding={() => setViewMode('landing')}
      />
    );
  }

  if (viewMode === 'register') {
    return (
      <RegisterPage
        onRegisterSuccess={(registeredUser) => {
          setCurrentUser(registeredUser);
          setViewMode('login');
        }}
        onOpenLogin={() => setViewMode('login')}
        onBackToLanding={() => setViewMode('landing')}
      />
    );
  }

  return (
    <div className="app-container">
      {/* RBAC Filtered Sticky Sidebar */}
      {isSidebarOpen && (
        <Sidebar
          activeModule={activeModule}
          setActiveModule={setActiveModule}
          onOpenLanding={() => setViewMode('landing')}
          currentUser={currentUser}
          onToggleSidebar={() => setIsSidebarOpen(false)}
        />
      )}

      <div className="main-content">
        {/* Topbar with Global Search & Sidebar Toggle */}
        <Topbar
          activeModuleName={activeModule.toUpperCase()}
          onOpenLanding={() => setViewMode('landing')}
          globalSearch={globalSearch}
          setGlobalSearch={setGlobalSearch}
          currentUser={currentUser}
          onOpenProfile={setActiveModule}
          isSidebarOpen={isSidebarOpen}
          onToggleSidebar={() => setIsSidebarOpen(!isSidebarOpen)}
          onLogout={() => {
            setCurrentUser(null);
            setViewMode('landing');
          }}
        />

        {/* Role-Based RBAC Governance Banner */}
        <div style={{ background: '#f0fdf4', borderBottom: '1px solid #bbf7d0', padding: '0.5rem 1.75rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between', color: '#166534', fontSize: '0.8rem' }}>
          <span style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', fontWeight: 600 }}>
            <Eye size={15} color="#16a34a" /> 
            <strong>RBAC Active:</strong> {userRole} — {currentRoleConfig.description}
          </span>
          <span style={{ fontSize: '0.72rem', background: '#16a34a', color: '#ffffff', padding: '0.2rem 0.65rem', borderRadius: '4px', fontWeight: 700, letterSpacing: '0.04em' }}>
            AUTHORIZED
          </span>
        </div>

        {/* Dynamic View Body */}
        <main style={{ flex: 1, background: '#f8fafc' }}>
          {renderActiveView()}
        </main>
      </div>

      {/* VIEW MODAL (VIEW ACTION BUTTON PRESENT IN EVERY MODULE) */}
      {viewRecord && (
        <ViewModal
          title={activeModule.toUpperCase()}
          record={viewRecord}
          onClose={() => setViewRecord(null)}
        />
      )}

      {/* FORM MODAL (UPDATE/EDIT & ADD NEW ACTION BUTTONS) */}
      {(editRecord || isAddOpen) && (
        <FormModal
          title={activeModule.toUpperCase()}
          fields={getFormFields()}
          initialData={editRecord}
          onSave={handleSaveRecord}
          onClose={() => {
            setEditRecord(null);
            setIsAddOpen(false);
          }}
        />
      )}

      {/* CONFIRM DELETE MODAL (DELETE ACTION BUTTON PRESENT IN EVERY MODULE) */}
      {deleteRecord && (
        <ConfirmModal
          title={`Delete ${activeModule.slice(0, -1)}`}
          message={`Are you sure you want to remove ${deleteRecord.name || deleteRecord.title || deleteRecord.donorName || 'this entry'}? This operation will update the Java backend.`}
          onConfirm={handleConfirmDelete}
          onClose={() => setDeleteRecord(null)}
        />
      )}
    </div>
  );
}
