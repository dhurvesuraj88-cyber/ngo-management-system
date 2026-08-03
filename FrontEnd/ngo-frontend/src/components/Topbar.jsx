import React, { useState } from 'react';
import { Search, Bell, Shield, User, ExternalLink, LogOut, Globe, CheckCheck, X, HeartHandshake, ShieldAlert, Award, Package, Lock, CheckCircle2, Menu } from 'lucide-react';

export default function Topbar({ activeModuleName, onOpenLanding, globalSearch, setGlobalSearch, currentUser, onLogout, onOpenProfile, onToggleSidebar }) {
  const roleName = currentUser?.role || 'Super Admin';
  const displayName = currentUser?.name || currentUser?.username || 'System Admin';
  const initials = displayName.slice(0, 2).toUpperCase();

  const [showAccountMenu, setShowAccountMenu] = useState(false);
  const [showNotifications, setShowNotifications] = useState(false);
  const [notifications, setNotifications] = useState([
    { id: 1, title: 'New Donation Received', desc: '₹15,000 received for Shiksha Rural Education Mission', time: '5 mins ago', read: false, icon: HeartHandshake, color: '#059669' },
    { id: 2, title: 'FCRA Compliance Alert', desc: 'FCRA annual return filing deadline in 12 days', time: '1 hour ago', read: false, icon: ShieldAlert, color: '#d97706' },
    { id: 3, title: 'New Volunteer Application', desc: 'Ananya Gupta applied for Rural Teaching Drive', time: '3 hours ago', read: false, icon: Award, color: '#2563eb' },
    { id: 4, title: 'Inventory Low Stock', desc: 'Medical Supplies Kits dropped below 25 units', time: 'Yesterday', read: true, icon: Package, color: '#dc2626' }
  ]);

  const unreadCount = notifications.filter(n => !n.read).length;

  const handleMarkAllRead = () => {
    setNotifications(prev => prev.map(n => ({ ...n, read: true })));
  };

  const handleRemoveNotification = (id, e) => {
    e.stopPropagation();
    setNotifications(prev => prev.filter(n => n.id !== id));
  };

  return (
    <header className="topbar">
      <div style={{ display: 'flex', alignItems: 'center', gap: '1.25rem' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.65rem' }}>
          <Menu size={22} color="#334155" style={{ cursor: 'pointer' }} onClick={onToggleSidebar} title="Toggle / Show Sidebar" />
          <h1 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a', letterSpacing: '0.02em' }}>
            {activeModuleName}
          </h1>
        </div>
        <div className="search-wrapper" style={{ position: 'relative', display: 'flex', alignItems: 'center' }}>
          <Search className="search-icon" size={16} />
          <input
            type="text"
            className="search-input"
            style={{ paddingRight: globalSearch ? '2rem' : '0.85rem' }}
            placeholder="Search donors, receipts, campaigns, projects..."
            value={globalSearch || ''}
            onChange={(e) => setGlobalSearch(e.target.value)}
          />
          {globalSearch && (
            <button
              onClick={() => setGlobalSearch('')}
              style={{
                position: 'absolute',
                right: '0.65rem',
                background: 'transparent',
                border: 'none',
                color: '#94a3b8',
                cursor: 'pointer',
                fontSize: '0.85rem',
                fontWeight: 'bold',
                padding: '0.1rem 0.3rem',
                borderRadius: '50%'
              }}
              title="Clear search query"
            >
              ✕
            </button>
          )}
        </div>
      </div>

      <div style={{ display: 'flex', alignItems: 'center', gap: '0.85rem' }}>
        {/* Single Unified Public Website Button */}
        <button
          onClick={onOpenLanding}
          className="btn"
          style={{
            fontSize: '0.825rem',
            padding: '0.48rem 0.95rem',
            background: 'linear-gradient(135deg, #1e3a8a 0%, #2563eb 100%)',
            color: '#ffffff',
            fontWeight: 700,
            border: 'none',
            borderRadius: '8px',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.45rem',
            boxShadow: '0 2px 8px rgba(37, 99, 235, 0.25)'
          }}
          title="View Public Website & Donor Portal"
        >
          <Globe size={15} /> Public Website
        </button>

        {/* Notifications Popover Toggle Button */}
        <div style={{ position: 'relative' }}>
          <button
            onClick={() => setShowNotifications(!showNotifications)}
            title="System Notifications"
            style={{
              position: 'relative',
              background: showNotifications ? '#eff6ff' : '#f1f5f9',
              border: showNotifications ? '1px solid #93c5fd' : '1px solid transparent',
              width: '38px',
              height: '38px',
              borderRadius: '50%',
              display: 'flex',
              alignItems: 'center',
              justifyContent: 'center',
              cursor: 'pointer',
              color: showNotifications ? '#2563eb' : '#475569',
              transition: 'all 0.2s ease'
            }}
          >
            <Bell size={18} />
            {unreadCount > 0 && (
              <span
                style={{
                  position: 'absolute',
                  top: '2px',
                  right: '2px',
                  minWidth: '16px',
                  height: '16px',
                  borderRadius: '9999px',
                  background: '#ef4444',
                  color: '#ffffff',
                  fontSize: '0.65rem',
                  fontWeight: 800,
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'center',
                  padding: '0 3px',
                  border: '2px solid #ffffff'
                }}
              >
                {unreadCount}
              </span>
            )}
          </button>

          {/* Notifications Dropdown Popover */}
          {showNotifications && (
            <div
              style={{
                position: 'absolute',
                top: '48px',
                right: '0',
                width: '340px',
                background: '#ffffff',
                borderRadius: '16px',
                boxShadow: '0 15px 35px rgba(0,0,0,0.15), 0 5px 15px rgba(0,0,0,0.08)',
                border: '1px solid #e2e8f0',
                zIndex: 100,
                overflow: 'hidden'
              }}
            >
              {/* Dropdown Header */}
              <div style={{ padding: '0.85rem 1.1rem', background: '#0f172a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
                <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                  <Bell size={16} color="#60a5fa" />
                  <strong style={{ fontSize: '0.9rem' }}>Notifications</strong>
                  {unreadCount > 0 && (
                    <span style={{ background: '#ef4444', color: '#ffffff', fontSize: '0.7rem', padding: '0.1rem 0.45rem', borderRadius: '9999px', fontWeight: 700 }}>
                      {unreadCount} New
                    </span>
                  )}
                </div>
                {unreadCount > 0 && (
                  <button
                    onClick={handleMarkAllRead}
                    style={{ background: 'transparent', border: 'none', color: '#93c5fd', fontSize: '0.75rem', fontWeight: 600, cursor: 'pointer', display: 'flex', alignItems: 'center', gap: '0.2rem' }}
                  >
                    <CheckCheck size={14} /> Mark read
                  </button>
                )}
              </div>

              {/* Notifications List */}
              <div style={{ maxHeight: '320px', overflowY: 'auto' }}>
                {notifications.length === 0 ? (
                  <div style={{ padding: '2rem', textAlign: 'center', color: '#94a3b8', fontSize: '0.85rem' }}>
                    No active notifications
                  </div>
                ) : (
                  notifications.map((n) => (
                    <div
                      key={n.id}
                      onClick={() => setNotifications(prev => prev.map(item => item.id === n.id ? { ...item, read: true } : item))}
                      style={{
                        padding: '0.85rem 1.1rem',
                        borderBottom: '1px solid #f1f5f9',
                        background: n.read ? '#ffffff' : '#f8fafc',
                        display: 'flex',
                        alignItems: 'flex-start',
                        gap: '0.75rem',
                        cursor: 'pointer',
                        position: 'relative',
                        transition: 'background 0.15s ease'
                      }}
                    >
                      <div style={{ width: 34, height: 34, borderRadius: 10, background: `${n.color}15`, color: n.color, display: 'flex', alignItems: 'center', justifyContent: 'center', flexShrink: 0, marginTop: '2px' }}>
                        {React.createElement(n.icon, { size: 18 })}
                      </div>
                      <div style={{ flex: 1, paddingRight: '1.25rem' }}>
                        <div style={{ fontSize: '0.825rem', fontWeight: n.read ? 600 : 800, color: '#0f172a', lineHeight: 1.25 }}>
                          {n.title}
                        </div>
                        <div style={{ fontSize: '0.75rem', color: '#64748b', marginTop: '2px', lineHeight: 1.35 }}>
                          {n.desc}
                        </div>
                        <div style={{ fontSize: '0.68rem', color: '#94a3b8', marginTop: '4px', fontWeight: 600 }}>
                          {n.time}
                        </div>
                      </div>

                      {/* Unread Dot Indicator */}
                      {!n.read && (
                        <span style={{ position: 'absolute', right: 28, top: 14, width: 7, height: 7, borderRadius: '50%', background: '#2563eb' }}></span>
                      )}

                      {/* Remove Notification Button */}
                      <button
                        onClick={(e) => handleRemoveNotification(n.id, e)}
                        style={{ position: 'absolute', right: 8, top: 10, background: 'none', border: 'none', color: '#cbd5e1', cursor: 'pointer', padding: 2 }}
                        title="Dismiss notification"
                      >
                        <X size={14} />
                      </button>
                    </div>
                  ))
                )}
              </div>

              {/* Dropdown Footer */}
              <div style={{ padding: '0.6rem', textAlign: 'center', background: '#f8fafc', borderTop: '1px solid #e2e8f0' }}>
                <span style={{ fontSize: '0.75rem', color: '#64748b', fontWeight: 600 }}>
                  Real-Time NGO System Telemetry Active
                </span>
              </div>
            </div>
          )}
        </div>

        {/* Small & Impressive Google Account Avatar Icon & Dropdown Popover */}
        <div style={{ position: 'relative' }}>
          <button
            onClick={() => setShowAccountMenu(!showAccountMenu)}
            title={`Google Account: ${displayName} (${roleName})`}
            style={{
              position: 'relative',
              width: '38px',
              height: '38px',
              borderRadius: '50%',
              padding: '2px',
              background: 'conic-gradient(from 180deg at 50% 50%, #4285f4 0deg, #ea4335 110deg, #fbbc05 220deg, #34a853 310deg, #4285f4 360deg)',
              border: 'none',
              cursor: 'pointer',
              display: 'flex',
              alignItems: 'center',
              justifyContent: 'center',
              boxShadow: showAccountMenu ? '0 0 0 4px rgba(66, 133, 244, 0.35)' : '0 2px 8px rgba(0,0,0,0.12)',
              transition: 'all 0.25s ease',
              transform: showAccountMenu ? 'scale(1.05)' : 'scale(1)'
            }}
            onMouseOver={(e) => {
              if (!showAccountMenu) {
                e.currentTarget.style.transform = 'scale(1.08)';
                e.currentTarget.style.boxShadow = '0 0 0 3px rgba(66, 133, 244, 0.3)';
              }
            }}
            onMouseOut={(e) => {
              if (!showAccountMenu) {
                e.currentTarget.style.transform = 'scale(1)';
                e.currentTarget.style.boxShadow = '0 2px 8px rgba(0,0,0,0.12)';
              }
            }}
          >
            <div
              style={{
                width: '100%',
                height: '100%',
                borderRadius: '50%',
                background: '#0f172a',
                color: '#ffffff',
                display: 'flex',
                alignItems: 'center',
                justifyContent: 'center',
                fontWeight: 800,
                fontSize: '0.875rem',
                letterSpacing: '0.5px'
              }}
            >
              {initials}
            </div>
          </button>

          {/* Google Account Popover Card */}
          {showAccountMenu && (
            <div
              style={{
                position: 'absolute',
                top: '48px',
                right: '0',
                width: '320px',
                background: '#ffffff',
                borderRadius: '24px',
                boxShadow: '0 20px 40px rgba(0,0,0,0.2), 0 4px 16px rgba(0,0,0,0.08)',
                border: '1px solid #e2e8f0',
                zIndex: 110,
                overflow: 'hidden',
                animation: 'fadeIn 0.2s ease-in-out'
              }}
            >
              {/* Header with User Email */}
              <div style={{ padding: '1rem 1.25rem 0.5rem 1.25rem', textAlign: 'center', position: 'relative' }}>
                <button
                  onClick={() => setShowAccountMenu(false)}
                  style={{ position: 'absolute', right: '12px', top: '12px', background: 'none', border: 'none', color: '#94a3b8', cursor: 'pointer', padding: '4px' }}
                >
                  <X size={16} />
                </button>
                <div style={{ fontSize: '0.8rem', fontWeight: 600, color: '#475569', letterSpacing: '0.02em' }}>
                  {currentUser?.email || `${displayName.toLowerCase().replace(/\s+/g, '')}@sanwaadrehab.org`}
                </div>
              </div>

              {/* Large Centered Google Avatar Circle & Details */}
              <div style={{ padding: '0.75rem 1.25rem 1.25rem 1.25rem', display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
                <div
                  style={{
                    width: '64px',
                    height: '64px',
                    borderRadius: '50%',
                    padding: '3px',
                    background: 'conic-gradient(from 180deg at 50% 50%, #4285f4 0deg, #ea4335 110deg, #fbbc05 220deg, #34a853 310deg, #4285f4 360deg)',
                    boxShadow: '0 4px 14px rgba(0,0,0,0.15)',
                    marginBottom: '0.75rem'
                  }}
                >
                  <div
                    style={{
                      width: '100%',
                      height: '100%',
                      borderRadius: '50%',
                      background: '#0f172a',
                      color: '#ffffff',
                      display: 'flex',
                      alignItems: 'center',
                      justifyContent: 'center',
                      fontWeight: 800,
                      fontSize: '1.4rem'
                    }}
                  >
                    {initials}
                  </div>
                </div>

                <h3 style={{ fontSize: '1.1rem', fontWeight: 800, color: '#0f172a', margin: 0 }}>
                  Hi, {displayName}!
                </h3>
                <div style={{ display: 'flex', alignItems: 'center', gap: '0.35rem', marginTop: '0.3rem' }}>
                  <Shield size={13} color="#2563eb" />
                  <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#2563eb' }}>{roleName}</span>
                </div>

                {/* Profile Edit Permission Indicator Pill */}
                <div
                  style={{
                    marginTop: '0.65rem',
                    fontSize: '0.72rem',
                    fontWeight: 700,
                    padding: '0.25rem 0.65rem',
                    borderRadius: '100px',
                    background: ['Super Admin', 'NGO Admin', 'Accountant'].includes(roleName) ? '#dcfce7' : '#fef3c7',
                    color: ['Super Admin', 'NGO Admin', 'Accountant'].includes(roleName) ? '#15803d' : '#b45309',
                    display: 'flex',
                    alignItems: 'center',
                    gap: '0.3rem'
                  }}
                >
                  {['Super Admin', 'NGO Admin', 'Accountant'].includes(roleName) ? (
                    <>
                      <CheckCircle2 size={12} color="#15803d" /> NGO Profile Edit: Granted
                    </>
                  ) : (
                    <>
                      <Lock size={12} color="#b45309" /> NGO Profile: View Only
                    </>
                  )}
                </div>

                {/* Google Style Manage Account Button */}
                <button
                  onClick={() => {
                    if (onOpenProfile) onOpenProfile('profile');
                    setShowAccountMenu(false);
                  }}
                  style={{
                    marginTop: '1.25rem',
                    padding: '0.55rem 1.35rem',
                    borderRadius: '100px',
                    border: '1px solid #dadce0',
                    background: '#ffffff',
                    color: '#1a73e8',
                    fontWeight: 700,
                    fontSize: '0.83rem',
                    cursor: 'pointer',
                    transition: 'all 0.2s ease',
                    boxShadow: '0 1px 3px rgba(0,0,0,0.08)'
                  }}
                  onMouseOver={(e) => {
                    e.currentTarget.style.background = '#f8fafe';
                    e.currentTarget.style.borderColor = '#d2e3fc';
                  }}
                  onMouseOut={(e) => {
                    e.currentTarget.style.background = '#ffffff';
                    e.currentTarget.style.borderColor = '#dadce0';
                  }}
                >
                  Manage NGO Profile
                </button>
              </div>

              {/* Footer Section inside Popover */}
              <div style={{ background: '#f8fafc', padding: '0.75rem 1.25rem', borderTop: '1px solid #f1f5f9', display: 'flex', justifyContent: 'center' }}>
                <button
                  onClick={() => {
                    setShowAccountMenu(false);
                    if (onLogout) onLogout();
                  }}
                  style={{
                    background: 'transparent',
                    border: 'none',
                    color: '#dc2626',
                    fontSize: '0.8rem',
                    fontWeight: 700,
                    cursor: 'pointer',
                    display: 'flex',
                    alignItems: 'center',
                    gap: '0.35rem'
                  }}
                >
                  <LogOut size={14} /> Sign out of SANWAAD Portal
                </button>
              </div>
            </div>
          )}
        </div>

        {/* Impressive Glowing Log Out Button */}
        <button
          onClick={onLogout}
          title="Sign Out of Portal"
          style={{
            background: 'linear-gradient(135deg, #ef4444 0%, #dc2626 50%, #b91c1c 100%)',
            color: '#ffffff',
            border: 'none',
            borderRadius: '8px',
            padding: '0.5rem 1rem',
            fontSize: '0.825rem',
            fontWeight: 800,
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.45rem',
            boxShadow: '0 4px 14px rgba(225, 29, 72, 0.4)',
            transition: 'all 0.25s cubic-bezier(0.4, 0, 0.2, 1)'
          }}
          onMouseOver={(e) => {
            e.currentTarget.style.transform = 'translateY(-2px) scale(1.03)';
            e.currentTarget.style.boxShadow = '0 6px 20px rgba(225, 29, 72, 0.65)';
          }}
          onMouseOut={(e) => {
            e.currentTarget.style.transform = 'translateY(0) scale(1)';
            e.currentTarget.style.boxShadow = '0 4px 14px rgba(225, 29, 72, 0.4)';
          }}
        >
          <LogOut size={15} color="#ffffff" /> Log Out
        </button>
      </div>
    </header>
  );
}
