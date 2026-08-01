import React, { useState } from 'react';
import {
  FaTimes,
  FaCog,
  FaServer,
  FaCheck,
  FaBell,
  FaFileExport,
  FaSave,
  FaUndo
} from 'react-icons/fa';
import { updateApiBaseUrl } from '../../../services/apiService';
import './SettingsModal.css';

const SettingsModal = ({ isOpen, onClose }) => {
  const [apiUrl, setApiUrl] = useState(
    localStorage.getItem('SANWAAD_API_BASE_URL') || 'http://localhost:8080/api'
  );
  const [enableNotifications, setEnableNotifications] = useState(true);
  const [autoExportCsv, setAutoExportCsv] = useState(true);
  const [savedSuccess, setSavedSuccess] = useState(false);

  if (!isOpen) return null;

  const handleSave = (e) => {
    e.preventDefault();
    updateApiBaseUrl(apiUrl);
    setSavedSuccess(true);
    setTimeout(() => {
      setSavedSuccess(false);
      onClose();
    }, 1200);
  };

  const handleReset = () => {
    const defaultUrl = 'http://localhost:8080/api';
    setApiUrl(defaultUrl);
    updateApiBaseUrl(defaultUrl);
  };

  return (
    <div className="modal-backdrop-custom" onClick={onClose}>
      <div className="settings-modal-card" onClick={(e) => e.stopPropagation()}>
        {/* Modal Header */}
        <div className="settings-modal-header">
          <div className="header-title-flex">
            <FaCog className="header-icon spin-icon" />
            <div>
              <h2>System Settings</h2>
              <p>Configure SANWAAD Portal & Backend Integration</p>
            </div>
          </div>
          <button className="modal-close-btn" onClick={onClose}>
            <FaTimes />
          </button>
        </div>

        {/* Form Body */}
        <form onSubmit={handleSave} className="settings-modal-body">
          {savedSuccess && (
            <div className="alert-success-pill">
              <FaCheck /> Settings saved successfully!
            </div>
          )}

          {/* Spring Boot API Config */}
          <div className="settings-section">
            <h3>
              <FaServer className="section-icon" /> Java Spring Boot Backend API
            </h3>
            <div className="form-group">
              <label>API Base Endpoint URL</label>
              <input
                type="text"
                className="form-control"
                value={apiUrl}
                onChange={(e) => setApiUrl(e.target.value)}
                placeholder="http://localhost:8080/api"
                required
              />
              <span className="form-help-text">
                Connects to Java Spring Boot REST Controllers (`/api/ngos`, `/api/volunteers`, `/api/beneficiaries`, etc.).
              </span>
            </div>
          </div>

          {/* Notification Preferences */}
          <div className="settings-section">
            <h3>
              <FaBell className="section-icon" /> Notification Alerts
            </h3>
            <div className="toggle-switch-row">
              <div>
                <strong>Real-time System Alerts</strong>
                <p>Receive live popups for new donations & field updates</p>
              </div>
              <input
                type="checkbox"
                checked={enableNotifications}
                onChange={(e) => setEnableNotifications(e.target.checked)}
              />
            </div>
          </div>

          {/* Export Settings */}
          <div className="settings-section">
            <h3>
              <FaFileExport className="section-icon" /> Data Export Preferences
            </h3>
            <div className="toggle-switch-row">
              <div>
                <strong>Include UTF-8 BOM in CSV/Excel</strong>
                <p>Ensures full compatibility with Microsoft Excel</p>
              </div>
              <input
                type="checkbox"
                checked={autoExportCsv}
                onChange={(e) => setAutoExportCsv(e.target.checked)}
              />
            </div>
          </div>

          {/* Modal Footer Actions */}
          <div className="settings-modal-footer">
            <button type="button" className="btn btn-outline" onClick={handleReset}>
              <FaUndo /> Reset Default
            </button>
            <button type="submit" className="btn btn-primary">
              <FaSave /> Save Configuration
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default SettingsModal;
