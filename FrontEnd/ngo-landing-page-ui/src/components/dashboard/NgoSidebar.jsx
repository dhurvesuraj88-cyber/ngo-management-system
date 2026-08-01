import React from 'react';
import {
  FaTimes,
  FaChartPie,
  FaBuilding,
  FaHandHoldingHeart,
  FaDonate,
  FaUsers,
  FaHandsHelping,
  FaUserTie,
  FaTasks,
  FaCalendarAlt,
  FaBoxes,
  FaFileInvoiceDollar,
  FaTruck,
  FaShieldAlt,
  FaFolderOpen,
  FaExclamationTriangle,
  FaHeartbeat
} from 'react-icons/fa';
import sanwaadLogo from '../../assets/logo.png';
import './NgoSidebar.css';

const navItems = [
  { id: 'dashboard', label: 'Dashboard Overview', icon: <FaChartPie />, category: 'Core' },
  { id: 'profile', label: 'NGO Profile & Registration', icon: <FaBuilding />, category: 'Core' },
  { id: 'donors', label: 'Donors & 80G Receipts', icon: <FaHandHoldingHeart />, category: 'Fundraising' },
  { id: 'donations', label: 'Donations & QR Payments', icon: <FaDonate />, category: 'Fundraising' },
  { id: 'beneficiaries', label: 'Beneficiary Management', icon: <FaUsers />, category: 'Field Ops' },
  { id: 'volunteers', label: 'Volunteer Management', icon: <FaHandsHelping />, category: 'Field Ops' },
  { id: 'employees', label: 'Employees & Payroll', icon: <FaUserTie />, category: 'HR & Admin' },
  { id: 'projects', label: 'Projects & Milestones', icon: <FaTasks />, category: 'Field Ops' },
  { id: 'events', label: 'Events & Attendance', icon: <FaCalendarAlt />, category: 'Field Ops' },
  { id: 'inventory', label: 'Inventory & Asset Register', icon: <FaBoxes />, category: 'Logistics' },
  { id: 'accounting', label: 'Accounting & Ledger', icon: <FaFileInvoiceDollar />, category: 'Finance' },
  { id: 'vendors', label: 'Vendor Management', icon: <FaTruck />, category: 'Logistics' },
  { id: 'csr', label: 'CSR & Compliance', icon: <FaShieldAlt />, category: 'Governance' },
  { id: 'documents', label: 'Document Vault', icon: <FaFolderOpen />, category: 'Governance' },
  { id: 'complaints', label: 'Grievance & Complaints', icon: <FaExclamationTriangle />, category: 'Governance' },
];

const NgoSidebar = ({ activeModule, onSelectModule, isOpen, onCloseSidebar }) => {
  return (
    <aside className={`ngo-blue-sidebar ${isOpen ? 'open' : 'closed'}`}>
      {/* Sidebar Header with SANWAAD Branding and Top-Right Cross Icon */}
      <div className="sidebar-top-header">
        <div className="sanwaad-brand-box">
          <img src={sanwaadLogo} alt="SANWAAD REHABILITATION CENTRE Logo" className="sanwaad-sidebar-logo" />
          <div className="sanwaad-title-box">
            <h2 className="sanwaad-ngo-title">SANWAAD REHABILITATION CENTRE</h2>
            <span className="sanwaad-ngo-subtitle">Empowering Lives & Care</span>
          </div>
        </div>

        {/* Cross Icon (X) at Top Right Corner of Sidebar */}
        <button
          className="sidebar-close-cross-btn"
          onClick={onCloseSidebar}
          title="Hide Sidebar"
          aria-label="Hide Sidebar"
        >
          <FaTimes />
        </button>
      </div>

      {/* Blue Sidebar Navigation */}
      <nav className="sidebar-nav-container">
        <div className="sidebar-scrollable">
          {navItems.map((item) => {
            const isActive = activeModule === item.id;
            return (
              <button
                key={item.id}
                className={`sidebar-nav-btn ${isActive ? 'active' : ''}`}
                onClick={() => onSelectModule(item.id)}
              >
                <span className="nav-icon">{item.icon}</span>
                <span className="nav-label">{item.label}</span>
                {isActive && <div className="active-indicator" />}
              </button>
            );
          })}
        </div>
      </nav>

      {/* Sidebar Footer */}
      <div className="sidebar-footer">
        <div className="footer-status-pill">
          <span className="status-dot"></span>
          <span>System Online • v2.4</span>
        </div>
      </div>
    </aside>
  );
};

export default NgoSidebar;
