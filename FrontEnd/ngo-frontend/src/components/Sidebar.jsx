import React from 'react';
import {
  LayoutDashboard,
  Building2,
  Users,
  HeartHandshake,
  Handshake,
  Target,
  UserCheck,
  Award,
  Briefcase,
  FolderGit2,
  Calendar,
  Package,
  Laptop,
  Landmark,
  ShieldCheck,
  FolderLock,
  MessageSquareWarning,
  FileText,
  Truck,
  BarChart3,
  UserCog,
  ChevronRight,
  Globe,
  X
} from 'lucide-react';

import { getRoleConfig } from '../config/rbac';

export default function Sidebar({ activeModule, setActiveModule, onOpenLanding, currentUser, onToggleSidebar }) {
  const userRole = currentUser?.role || 'Super Admin';
  const roleConfig = getRoleConfig(userRole);

  const menuItems = [
    { id: 'dashboard', label: 'Dashboard', icon: LayoutDashboard, category: 'Main' },
    { id: 'profile', label: 'NGO Profile', icon: Building2, category: 'Main' },
    { id: 'donors', label: 'Donor Management', icon: Users, category: 'Core' },
    { id: 'donations', label: 'Donations', icon: HeartHandshake, category: 'Core' },
    { id: 'campaigns', label: 'Fundraising Campaigns', icon: Target, category: 'Core' },
    { id: 'beneficiaries', label: 'Beneficiaries', icon: UserCheck, category: 'Core' },
    { id: 'volunteers', label: 'Volunteers', icon: Award, category: 'Core' },
    { id: 'projects', label: 'Projects', icon: FolderGit2, category: 'Operations' },
    { id: 'employees', label: 'Employees & Staff', icon: Briefcase, category: 'Operations' },
    { id: 'events', label: 'Event Management', icon: Calendar, category: 'Operations' },
    { id: 'inventory', label: 'Inventory & Stock', icon: Package, category: 'Operations' },
    { id: 'assets', label: 'Asset Management', icon: Laptop, category: 'Operations' },
    { id: 'finance', label: 'Accounting & Finance', icon: Landmark, category: 'Finance' },
    { id: 'csr', label: 'CSR Management', icon: Handshake, category: 'Finance' },
    { id: 'compliance', label: 'Compliance (12A/80G/FCRA)', icon: ShieldCheck, category: 'Governance' },
    { id: 'documents', label: 'Document Management', icon: FolderLock, category: 'Governance' },
    { id: 'complaints', label: 'Complaints & Feedback', icon: MessageSquareWarning, category: 'Governance' },
    { id: 'vendors', label: 'Vendor Management', icon: Truck, category: 'Governance' },
    { id: 'reports', label: 'Reports & Analytics', icon: BarChart3, category: 'Governance' },
    { id: 'users', label: 'User & Role Mgmt', icon: UserCog, category: 'Governance' }
  ];

  const visibleMenuItems = menuItems.filter(item => roleConfig.allowedModules.includes(item.id));

  return (
    <aside className="sidebar">
      {/* Brand Header with Close X Cross Icon */}
      <div className="sidebar-header" style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
          <div className="sidebar-logo" style={{ background: '#ffffff', padding: '3px', borderRadius: '10px', overflow: 'hidden', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <img src="/logo.png" alt="SANWAAD Logo" style={{ width: '100%', height: '100%', objectFit: 'contain' }} />
          </div>
          <div>
            <h2 style={{ fontSize: '0.9rem', fontWeight: '800', color: '#ffffff', lineHeight: 1.2, letterSpacing: '-0.01em' }}>SANWAAD CENTRE</h2>
            <p style={{ fontSize: '0.65rem', color: '#93c5fd', fontWeight: 700, letterSpacing: '0.04em', textTransform: 'uppercase', marginTop: '2px' }}>ERP PORTAL</p>
          </div>
        </div>

        {/* Cross Icon to hide sidebar */}
        <button
          onClick={onToggleSidebar}
          title="Hide Sidebar"
          style={{
            background: 'rgba(255, 255, 255, 0.1)',
            border: 'none',
            color: '#cbd5e1',
            borderRadius: '8px',
            width: '30px',
            height: '30px',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            cursor: 'pointer',
            transition: 'all 0.2s ease',
            flexShrink: 0
          }}
          onMouseOver={(e) => {
            e.currentTarget.style.background = '#ef4444';
            e.currentTarget.style.color = '#ffffff';
          }}
          onMouseOut={(e) => {
            e.currentTarget.style.background = 'rgba(255, 255, 255, 0.1)';
            e.currentTarget.style.color = '#cbd5e1';
          }}
        >
          <X size={16} />
        </button>
      </div>

      {/* Role Badge Indicator */}
      <div style={{ padding: '0.75rem 1rem 0.25rem 1rem' }}>
        <div style={{ background: 'rgba(255,255,255,0.08)', padding: '0.5rem 0.75rem', borderRadius: '8px', border: '1px solid rgba(255,255,255,0.12)', fontSize: '0.75rem', color: '#cbd5e1' }}>
          <span style={{ color: '#60a5fa', fontWeight: 700, display: 'block' }}>ROLE: {userRole.toUpperCase()}</span>
          <span style={{ fontSize: '0.68rem', color: '#94a3b8' }}>{visibleMenuItems.length} Modules Authorized</span>
        </div>
      </div>

      {/* Navigation Links */}
      <nav className="sidebar-nav">
        {visibleMenuItems.map((item) => {
          const Icon = item.icon;
          const isActive = activeModule === item.id;
          return (
            <div
              key={item.id}
              className={`nav-item ${isActive ? 'active' : ''}`}
              onClick={() => setActiveModule(item.id)}
            >
              <Icon size={18} />
              <span>{item.label}</span>
            </div>
          );
        })}
      </nav>

      {/* Footer Info */}
      <div style={{ padding: '1rem', borderTop: '1px solid rgba(255,255,255,0.1)', fontSize: '0.75rem', color: '#94a3b8' }}>
        <p style={{ display: 'flex', alignItems: 'center', gap: '0.4rem', color: '#34d399', fontWeight: 600 }}>
          <span style={{ width: 8, height: 8, borderRadius: '50%', background: '#34d399', display: 'inline-block' }}></span>
          System Live (Java 21)
        </p>
        <p style={{ marginTop: '0.2rem' }}>12A/80G Compliant • India</p>
      </div>
    </aside>
  );
}
