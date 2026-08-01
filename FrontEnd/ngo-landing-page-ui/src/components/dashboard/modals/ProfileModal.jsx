import React from 'react';
import {
  FaTimes,
  FaUserShield,
  FaBuilding,
  FaEnvelope,
  FaIdCard,
  FaCheckCircle,
  FaPhoneAlt,
  FaMapMarkerAlt
} from 'react-icons/fa';
import './ProfileModal.css';

const ProfileModal = ({ isOpen, onClose, user }) => {
  if (!isOpen) return null;

  return (
    <div className="modal-backdrop-custom" onClick={onClose}>
      <div className="profile-modal-card" onClick={(e) => e.stopPropagation()}>
        {/* Modal Header */}
        <div className="profile-modal-header">
          <div className="header-title-flex">
            <FaUserShield className="header-icon" />
            <div>
              <h2>SANWAAD Administrator Profile</h2>
              <p>Verified NGO Staff Credential</p>
            </div>
          </div>
          <button className="modal-close-btn" onClick={onClose}>
            <FaTimes />
          </button>
        </div>

        {/* Modal Body */}
        <div className="profile-modal-body">
          {/* Top Banner Card */}
          <div className="profile-banner-box">
            <div className="large-avatar">
              <FaUserShield />
            </div>
            <div className="banner-details">
              <h3>{user?.name || 'Administrator'}</h3>
              <span className="profile-role-pill">{user?.role || 'SUPER ADMIN'}</span>
              <p className="sanwaad-org-tag">SANWAAD REHABILITATION CENTRE</p>
            </div>
          </div>

          {/* Details Grid */}
          <div className="profile-info-grid">
            <div className="info-item">
              <FaEnvelope className="info-icon" />
              <div>
                <label>Email Address</label>
                <span>{user?.email || 'admin@sanwaadngo.org'}</span>
              </div>
            </div>

            <div className="info-item">
              <FaIdCard className="info-icon" />
              <div>
                <label>Staff ID</label>
                <span>SRC-STAFF-2024-001</span>
              </div>
            </div>

            <div className="info-item">
              <FaPhoneAlt className="info-icon" />
              <div>
                <label>Contact Number</label>
                <span>+91 98765 43210</span>
              </div>
            </div>

            <div className="info-item">
              <FaMapMarkerAlt className="info-icon" />
              <div>
                <label>Main Rehabilitation Campus</label>
                <span>Sanwaad Center, Rehabilitation Complex, Pune</span>
              </div>
            </div>
          </div>

          {/* NGO Accreditation Details */}
          <div className="accreditation-card">
            <h4>SANWAAD Compliance & Accreditations</h4>
            <div className="accreditation-list">
              <div className="acc-tag">
                <FaCheckCircle /> 12A Registration: Certified
              </div>
              <div className="acc-tag">
                <FaCheckCircle /> 80G Tax Exemption: Active
              </div>
              <div className="acc-tag">
                <FaCheckCircle /> FCRA Approved Account
              </div>
              <div className="acc-tag">
                <FaCheckCircle /> NITI Aayog Darpan Verified
              </div>
            </div>
          </div>
        </div>

        {/* Modal Footer */}
        <div className="profile-modal-footer">
          <button className="btn btn-secondary" onClick={onClose}>
            Close Profile
          </button>
        </div>
      </div>
    </div>
  );
};

export default ProfileModal;
