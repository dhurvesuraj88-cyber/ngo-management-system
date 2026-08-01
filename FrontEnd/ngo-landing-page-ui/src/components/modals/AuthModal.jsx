import React, { useState } from 'react';
import {
  FaTimes,
  FaUserShield,
  FaSignInAlt,
  FaUserPlus,
  FaKey,
  FaCheckCircle,
  FaLock,
  FaArrowLeft,
  FaEnvelope
} from 'react-icons/fa';
import './AuthModal.css';

export const ROLES_LIST = [
  'SUPER ADMIN',
  'NGO ADMIN',
  'ACCOUNTANT',
  'PROJECT MANAGER',
  'VOLUNTEER COORDINATOR',
  'DATA ENTRY OPERATOR',
  'AUDITOR',
  'READ ONLY USERS'
];

const AuthModal = ({ isOpen, onClose, onLoginSuccess }) => {
  const [activeTab, setActiveTab] = useState('login'); // 'login', 'register', 'forgot'
  const [selectedRole, setSelectedRole] = useState('SUPER ADMIN');

  // Login form state
  const [loginEmail, setLoginEmail] = useState('admin@ sanwaadrehabilitationcentre.org');
  const [loginPassword, setLoginPassword] = useState('password123');

  // Register form state
  const [regData, setRegData] = useState({
    fullName: '',
    email: '',
    role: 'VOLUNTEER COORDINATOR',
    password: '',
    confirmPassword: ''
  });

  // Forgot password state
  const [forgotEmail, setForgotEmail] = useState('');
  const [forgotSent, setForgotSent] = useState(false);

  const [isSubmitting, setIsSubmitting] = useState(false);

  if (!isOpen) return null;

  const handleLoginSubmit = (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setTimeout(() => {
      setIsSubmitting(false);
      const user = {
        name: loginEmail.split('@')[0] || 'User',
        email: loginEmail,
        role: selectedRole
      };
      onLoginSuccess(user);
      onClose();
    }, 900);
  };

  const handleRegisterSubmit = (e) => {
    e.preventDefault();
    if (regData.password !== regData.confirmPassword) {
      alert('Passwords do not match!');
      return;
    }
    setIsSubmitting(true);
    setTimeout(() => {
      setIsSubmitting(false);
      const user = {
        name: regData.fullName,
        email: regData.email,
        role: regData.role
      };
      onLoginSuccess(user);
      onClose();
    }, 1000);
  };

  const handleForgotSubmit = (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setTimeout(() => {
      setIsSubmitting(false);
      setForgotSent(true);
    }, 1000);
  };

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="auth-modal-card glass-modal" onClick={(e) => e.stopPropagation()}>
        <button className="modal-close-btn" onClick={onClose} aria-label="Close modal">
          <FaTimes />
        </button>

        <div className="auth-modal-header">
          <div className="auth-icon-badge">
            <FaUserShield />
          </div>
          <h2>NGO Staff & Portal Login</h2>
          <p>Select your assigned organizational role to access management dashboards.</p>
        </div>

        {/* Tab Switcher */}
        {activeTab !== 'forgot' && (
          <div className="auth-tabs">
            <button
              className={`auth-tab-btn ${activeTab === 'login' ? 'active' : ''}`}
              onClick={() => setActiveTab('login')}
            >
              <FaSignInAlt /> Account Login
            </button>
            <button
              className={`auth-tab-btn ${activeTab === 'register' ? 'active' : ''}`}
              onClick={() => setActiveTab('register')}
            >
              <FaUserPlus /> New Registration
            </button>
          </div>
        )}

        {/* LOGIN TAB */}
        {activeTab === 'login' && (
          <form onSubmit={handleLoginSubmit} className="auth-form">
            <div className="form-group">
              <label>Select Your NGO Role *</label>
              <select
                value={selectedRole}
                onChange={(e) => setSelectedRole(e.target.value)}
                className="role-dropdown-select"
              >
                {ROLES_LIST.map((role) => (
                  <option key={role} value={role}>
                    🛡️ {role}
                  </option>
                ))}
              </select>
            </div>

            <div className="form-group">
              <label>Official Email / Username *</label>
              <input
                type="email"
                required
                placeholder="e.g. admin@sanwaadrehabilitationcentre.org"
                value={loginEmail}
                onChange={(e) => setLoginEmail(e.target.value)}
              />
            </div>

            <div className="form-group">
              <div className="label-with-forgot">
                <label>Password *</label>
                <button
                  type="button"
                  className="forgot-link-btn"
                  onClick={() => {
                    setForgotSent(false);
                    setActiveTab('forgot');
                  }}
                >
                  Forgot Password?
                </button>
              </div>
              <input
                type="password"
                required
                placeholder="••••••••"
                value={loginPassword}
                onChange={(e) => setLoginPassword(e.target.value)}
              />
            </div>

            {/* Quick Demo Role Chips */}
            <div className="demo-roles-box">
              <span>Quick Role Test:</span>
              <div className="demo-chips">
                {ROLES_LIST.slice(0, 4).map((r) => (
                  <button
                    key={r}
                    type="button"
                    className={`demo-chip ${selectedRole === r ? 'selected' : ''}`}
                    onClick={() => setSelectedRole(r)}
                  >
                    {r}
                  </button>
                ))}
              </div>
            </div>

            <button type="submit" className="btn btn-primary btn-lg full-width-btn" disabled={isSubmitting}>
              {isSubmitting ? 'Authenticating Role...' : `Login as ${selectedRole}`}
            </button>
          </form>
        )}

        {/* REGISTER TAB */}
        {activeTab === 'register' && (
          <form onSubmit={handleRegisterSubmit} className="auth-form">
            <div className="form-group">
              <label>Full Name *</label>
              <input
                type="text"
                required
                placeholder="e.g. Rahul Mehta"
                value={regData.fullName}
                onChange={(e) => setRegData({ ...regData, fullName: e.target.value })}
              />
            </div>

            <div className="form-group">
              <label>Official Email Address *</label>
              <input
                type="email"
                required
                placeholder="name@sanwaadrahbalitationcentre.org"
                value={regData.email}
                onChange={(e) => setRegData({ ...regData, email: e.target.value })}
              />
            </div>

            <div className="form-group">
              <label>Requested Role *</label>
              <select
                value={regData.role}
                onChange={(e) => setRegData({ ...regData, role: e.target.value })}
                className="role-dropdown-select"
              >
                {ROLES_LIST.map((role) => (
                  <option key={role} value={role}>
                    🛡️ {role}
                  </option>
                ))}
              </select>
            </div>

            <div className="form-group-row">
              <div className="form-group">
                <label>Password *</label>
                <input
                  type="password"
                  required
                  placeholder="••••••••"
                  value={regData.password}
                  onChange={(e) => setRegData({ ...regData, password: e.target.value })}
                />
              </div>
              <div className="form-group">
                <label>Confirm Password *</label>
                <input
                  type="password"
                  required
                  placeholder="••••••••"
                  value={regData.confirmPassword}
                  onChange={(e) => setRegData({ ...regData, confirmPassword: e.target.value })}
                />
              </div>
            </div>

            <button type="submit" className="btn btn-secondary btn-lg full-width-btn" disabled={isSubmitting}>
              {isSubmitting ? 'Registering Account...' : `Submit Registration for ${regData.role}`}
            </button>
          </form>
        )}

        {/* FORGOT PASSWORD VIEW */}
        {activeTab === 'forgot' && (
          <div className="forgot-password-box">
            <button className="back-to-login-btn" onClick={() => setActiveTab('login')}>
              <FaArrowLeft /> Back to Login
            </button>

            {!forgotSent ? (
              <form onSubmit={handleForgotSubmit} className="auth-form">
                <h3><FaKey /> Reset Account Password</h3>
                <p className="forgot-sub-txt">
                  Enter your registered official email address. We will send a secure password reset link and OTP verification code.
                </p>

                <div className="form-group">
                  <label>Registered Email *</label>
                  <input
                    type="email"
                    required
                    placeholder="e.g. user@sanwaadrehabilitationcentre.org"
                    value={forgotEmail}
                    onChange={(e) => setForgotEmail(e.target.value)}
                  />
                </div>

                <button type="submit" className="btn btn-primary btn-lg full-width-btn" disabled={isSubmitting}>
                  {isSubmitting ? 'Sending Reset Instructions...' : 'Send Password Reset Link ✉'}
                </button>
              </form>
            ) : (
              <div className="forgot-success-box">
                <FaCheckCircle className="success-icon" />
                <h4>Reset Link Sent!</h4>
                <p>
                  A password reset email with instructions has been dispatched to <strong>{forgotEmail || 'your email'}</strong>.
                </p>
                <button className="btn btn-outline btn-sm" onClick={() => setActiveTab('login')}>
                  Return to Login
                </button>
              </div>
            )}
          </div>
        )}
      </div>
    </div>
  );
};

export default AuthModal;
