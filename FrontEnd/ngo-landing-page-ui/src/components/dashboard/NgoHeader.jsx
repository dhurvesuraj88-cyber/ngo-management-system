import React, { useState } from 'react';
import {
  FaBars,
  FaUserCircle,
  FaCog,
  FaBell,
  FaHome,
  FaSignOutAlt,
  FaCheckCircle,
  FaInfoCircle,
  FaExclamationCircle
} from 'react-icons/fa';
import './NgoHeader.css';

const NgoHeader = ({
  activeModuleTitle,
  isSidebarOpen,
  onToggleSidebar,
  onOpenProfile,
  onOpenSettings,
  onReturnToSite,
  user,
  onLogout
}) => {
  const [notificationsOpen, setNotificationsOpen] = useState(false);
  const [notifications, setNotifications] = useState([
    { id: 1, text: 'New donation of ₹25,000 received via QR Code', time: '10 mins ago', type: 'success' },
    { id: 2, text: '80G Tax Receipt generated for Donor #892', time: '45 mins ago', type: 'info' },
    { id: 3, text: 'Volunteer Drive scheduled for tomorrow in Ward 4', time: '2 hours ago', type: 'warning' },
  ]);

  const markAllRead = () => {
    setNotifications([]);
    setNotificationsOpen(false);
  };

  return (
    <header className="ngo-portal-header">
      <div className="header-left-section">
        {/* Toggle Button to Open/Unhide Sidebar when closed */}
        {!isSidebarOpen && (
          <button
            className="sidebar-open-toggle-btn"
            onClick={() => onToggleSidebar(true)}
            title="Open Sidebar"
            aria-label="Open Sidebar"
          >
            <FaBars />
            <span className="toggle-label-text">Menu</span>
          </button>
        )}

        <div className="module-title-box">
          <h1 className="active-module-heading">{activeModuleTitle}</h1>
          <span className="portal-sub-tag">SANWAAD REHABILITATION CENTRE • Administrative Portal</span>
        </div>
      </div>

      <div className="header-right-section">
        {/* Public Site Button */}
        <button className="header-icon-btn site-btn" onClick={onReturnToSite} title="Return to Public Website">
          <FaHome />
          <span className="btn-text">Public Website</span>
        </button>

        {/* Notification Bell */}
        <div className="notification-wrapper">
          <button
            className="header-icon-btn bell-btn"
            onClick={() => setNotificationsOpen(!notificationsOpen)}
            title="Notifications"
          >
            <FaBell />
            {notifications.length > 0 && (
              <span className="notification-badge">{notifications.length}</span>
            )}
          </button>

          {notificationsOpen && (
            <div className="notifications-dropdown">
              <div className="dropdown-header">
                <h3>Notifications</h3>
                {notifications.length > 0 && (
                  <button className="clear-btn" onClick={markAllRead}>Clear All</button>
                )}
              </div>
              <div className="notifications-list">
                {notifications.length === 0 ? (
                  <div className="no-notifications">No unread notifications</div>
                ) : (
                  notifications.map((n) => (
                    <div key={n.id} className={`notification-item ${n.type}`}>
                      {n.type === 'success' && <FaCheckCircle className="notif-icon success" />}
                      {n.type === 'info' && <FaInfoCircle className="notif-icon info" />}
                      {n.type === 'warning' && <FaExclamationCircle className="notif-icon warning" />}
                      <div>
                        <p className="notif-text">{n.text}</p>
                        <span className="notif-time">{n.time}</span>
                      </div>
                    </div>
                  ))
                )}
              </div>
            </div>
          )}
        </div>

        {/* Settings Icon */}
        <button
          className="header-icon-btn settings-btn"
          onClick={onOpenSettings}
          title="System Settings"
        >
          <FaCog />
        </button>

        {/* Profile Icon & User Tag */}
        <div className="user-profile-widget" onClick={onOpenProfile} title="View Administrator Profile">
          <div className="user-avatar-circle">
            <FaUserCircle />
          </div>
          <div className="user-info-text">
            <span className="user-name">{user?.name || 'SANWAAD Admin'}</span>
            <span className="user-role-badge">{user?.role || 'Super Admin'}</span>
          </div>
        </div>

        {/* Logout Button */}
        <button className="header-icon-btn logout-btn" onClick={onLogout} title="Sign Out">
          <FaSignOutAlt />
        </button>
      </div>
    </header>
  );
};

export default NgoHeader;
