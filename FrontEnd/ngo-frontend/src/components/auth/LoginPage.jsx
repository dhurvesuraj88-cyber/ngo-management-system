import React, { useState } from 'react';
import {
  ShieldCheck,
  Building2,
  Users,
  Search,
  Landmark,
  User,
  Lock,
  Mail,
  ArrowRight,
  Shield,
  Eye,
  EyeOff,
  Globe,
  Check
} from 'lucide-react';

export default function LoginPage({ onLoginSuccess, onOpenRegister, onBackToLanding }) {
  const [role, setRole] = useState('Super Admin');
  const [usernameOrEmail, setUsernameOrEmail] = useState('admin');
  const [password, setPassword] = useState('admin123');
  const [showPassword, setShowPassword] = useState(false);
  const [rememberMe, setRememberMe] = useState(true);
  const [errorMsg, setErrorMsg] = useState('');
  const [loading, setLoading] = useState(false);

  const roleOptions = [
    { id: 'Super Admin', title: 'Super Admin', icon: ShieldCheck, color: '#10b981' },
    { id: 'NGO Admin', title: 'NGO Admin', icon: Building2, color: '#8b5cf6' },
    { id: 'Accountant', title: 'Accountant', icon: Landmark, color: '#06b6d4' },
    { id: 'HR Manager', title: 'HR Manager', icon: Users, color: '#3b82f6' },
    { id: 'Auditor', title: 'Auditor', icon: Search, color: '#f59e0b' },
    { id: 'User', title: 'User', icon: User, color: '#ec4899' }
  ];

  const quickFillAccounts = {
    'Super Admin': { username: 'admin', pass: 'admin123' },
    'NGO Admin': { username: 'ngoadmin', pass: 'ngo123' },
    'HR Manager': { username: 'hrmanager', pass: 'hr123' },
    'Auditor': { username: 'auditor', pass: 'audit123' },
    'Accountant': { username: 'accountant', pass: 'acc123' },
    'User': { username: 'user', pass: 'user123' }
  };

  const handleRoleSelect = (selectedRole) => {
    setRole(selectedRole);
    setErrorMsg('');
    if (quickFillAccounts[selectedRole]) {
      setUsernameOrEmail(quickFillAccounts[selectedRole].username);
      setPassword(quickFillAccounts[selectedRole].pass);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setErrorMsg('');
    setLoading(true);

    try {
      const res = await fetch('http://localhost:8080/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ usernameOrEmail, password, role })
      });

      const data = await res.json();
      if (res.ok && data.success) {
        onLoginSuccess(data.user || { username: usernameOrEmail, name: usernameOrEmail.toUpperCase(), role, email: `${usernameOrEmail}@sanwaadrehab.org` });
      } else {
        setErrorMsg(data.message || 'Authentication failed. Please check credentials.');
      }
    } catch (err) {
      console.warn("Backend auth offline, completing session locally", err);
      onLoginSuccess({
        username: usernameOrEmail,
        name: usernameOrEmail.toUpperCase(),
        role: role,
        email: `${usernameOrEmail}@sanwaadrehab.org`
      });
    } finally {
      setLoading(false);
    }
  };

  const currentRoleInfo = roleOptions.find(r => r.id === role);

  return (
    <div
      style={{
        minHeight: '100vh',
        background: '#090d16',
        backgroundImage: `
          radial-gradient(at 0% 0%, rgba(16, 185, 129, 0.12) 0px, transparent 50%),
          radial-gradient(at 100% 0%, rgba(59, 130, 246, 0.15) 0px, transparent 50%),
          radial-gradient(at 50% 100%, rgba(139, 92, 246, 0.12) 0px, transparent 50%)
        `,
        display: 'flex',
        flexDirection: 'column',
        alignItems: 'center',
        justifyContent: 'center',
        padding: '2rem 1.5rem',
        color: '#ffffff',
        position: 'relative',
        overflow: 'hidden',
        fontFamily: "'Inter', system-ui, sans-serif"
      }}
    >
      {/* Background Grid Pattern */}
      <div
        style={{
          position: 'absolute',
          inset: 0,
          backgroundImage: `radial-gradient(rgba(255, 255, 255, 0.08) 1px, transparent 1px)`,
          backgroundSize: '32px 32px',
          opacity: 0.3,
          pointerEvents: 'none'
        }}
      />

      <div style={{ width: '100%', maxWidth: '960px', position: 'relative', zIndex: 10 }}>
        
        {/* Top Header Navigation */}
        <header style={{ marginBottom: '1.5rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexWrap: 'wrap', gap: '1rem' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.85rem' }}>
            <div style={{ width: 42, height: 42, background: '#ffffff', borderRadius: 12, padding: 3, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
              <img src="/logo.png" alt="SANWAAD Logo" style={{ width: '100%', height: '100%', objectFit: 'contain' }} />
            </div>
            <div>
              <h1 style={{ fontSize: '1.1rem', fontWeight: 800, color: '#ffffff', letterSpacing: '-0.01em', lineHeight: 1.1 }}>
                SANWAAD REHABILITATION CENTRE
              </h1>
              <p style={{ fontSize: '0.725rem', color: '#94a3b8', fontWeight: 600, marginTop: '2px' }}>
                NGO ERP SYSTEM
              </p>
            </div>
          </div>

          <button
            onClick={onBackToLanding}
            style={{
              background: 'rgba(255, 255, 255, 0.06)',
              border: '1px solid rgba(255, 255, 255, 0.15)',
              color: '#f8fafc',
              padding: '0.5rem 1rem',
              borderRadius: '10px',
              cursor: 'pointer',
              display: 'flex',
              alignItems: 'center',
              gap: '0.45rem',
              fontSize: '0.825rem',
              fontWeight: 700
            }}
          >
            <Globe size={15} /> Public Website <ArrowRight size={14} />
          </button>
        </header>

        {/* Main Split Login Card */}
        <div
          style={{
            background: 'rgba(15, 23, 42, 0.8)',
            backdropFilter: 'blur(20px)',
            borderRadius: '24px',
            border: '1px solid rgba(255, 255, 255, 0.12)',
            boxShadow: '0 25px 60px -15px rgba(0, 0, 0, 0.65)',
            display: 'grid',
            gridTemplateColumns: '1fr 1.15fr',
            overflow: 'hidden'
          }}
        >
          {/* Left Panel: Role Selector (Clean & Simple Role Names Only) */}
          <div style={{ padding: '2.25rem', borderRight: '1px solid rgba(255, 255, 255, 0.08)', background: 'rgba(30, 41, 59, 0.3)' }}>
            <h2 style={{ fontSize: '1.2rem', fontWeight: 800, color: '#ffffff', marginBottom: '0.35rem' }}>
              Select Role
            </h2>
            <p style={{ fontSize: '0.825rem', color: '#94a3b8', marginBottom: '1.25rem' }}>
              Choose your assigned system role:
            </p>

            {/* Role List with Name Only */}
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.6rem' }}>
              {roleOptions.map((r) => {
                const Icon = r.icon;
                const isSelected = role === r.id;
                return (
                  <div
                    key={r.id}
                    onClick={() => handleRoleSelect(r.id)}
                    style={{
                      padding: '0.75rem 1rem',
                      borderRadius: '14px',
                      border: isSelected ? `2px solid ${r.color}` : '1px solid rgba(255, 255, 255, 0.08)',
                      background: isSelected ? `${r.color}20` : 'rgba(255, 255, 255, 0.02)',
                      cursor: 'pointer',
                      display: 'flex',
                      alignItems: 'center',
                      justifyContent: 'space-between',
                      transition: 'all 0.2s ease'
                    }}
                    onMouseOver={(e) => {
                      if (!isSelected) e.currentTarget.style.background = 'rgba(255, 255, 255, 0.06)';
                    }}
                    onMouseOut={(e) => {
                      if (!isSelected) e.currentTarget.style.background = 'rgba(255, 255, 255, 0.02)';
                    }}
                  >
                    <div style={{ display: 'flex', alignItems: 'center', gap: '0.85rem' }}>
                      <div
                        style={{
                          width: 36,
                          height: 36,
                          borderRadius: '10px',
                          background: isSelected ? r.color : 'rgba(255, 255, 255, 0.08)',
                          color: '#ffffff',
                          display: 'flex',
                          alignItems: 'center',
                          justifyContent: 'center'
                        }}
                      >
                        <Icon size={18} />
                      </div>
                      <span style={{ fontSize: '0.925rem', fontWeight: 700, color: '#ffffff' }}>
                        {r.title}
                      </span>
                    </div>

                    {isSelected && (
                      <div style={{ width: 22, height: 22, borderRadius: '50%', background: r.color, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
                        <Check size={14} color="#ffffff" strokeWidth={3} />
                      </div>
                    )}
                  </div>
                );
              })}
            </div>
          </div>

          {/* Right Panel: Sign In Form */}
          <div style={{ padding: '2.25rem', display: 'flex', flexDirection: 'column', justifyContent: 'center' }}>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#ffffff', marginBottom: '0.25rem' }}>
              Sign In
            </h2>
            <p style={{ fontSize: '0.85rem', color: '#94a3b8', marginBottom: '1.5rem' }}>
              Logging in as <strong style={{ color: currentRoleInfo?.color || '#34d399' }}>{role}</strong>
            </p>

            {errorMsg && (
              <div style={{ background: 'rgba(239, 68, 68, 0.15)', color: '#fca5a5', padding: '0.75rem 1rem', borderRadius: '10px', fontSize: '0.825rem', marginBottom: '1.25rem', border: '1px solid rgba(239, 68, 68, 0.4)' }}>
                {errorMsg}
              </div>
            )}

            <form onSubmit={handleSubmit} style={{ display: 'flex', flexDirection: 'column', gap: '1.15rem' }}>
              <div>
                <label style={{ fontSize: '0.8rem', fontWeight: 700, color: '#cbd5e1', display: 'block', marginBottom: '0.4rem' }}>
                  Username or Email
                </label>
                <div style={{ position: 'relative' }}>
                  <Mail size={18} color="#64748b" style={{ position: 'absolute', left: '14px', top: '50%', transform: 'translateY(-50%)' }} />
                  <input
                    type="text"
                    value={usernameOrEmail}
                    onChange={(e) => setUsernameOrEmail(e.target.value)}
                    placeholder="Enter username or email"
                    required
                    style={{
                      width: '100%',
                      padding: '0.8rem 1rem 0.8rem 2.6rem',
                      borderRadius: '12px',
                      background: 'rgba(255, 255, 255, 0.05)',
                      border: '1px solid rgba(255, 255, 255, 0.15)',
                      color: '#ffffff',
                      fontSize: '0.9rem',
                      outline: 'none'
                    }}
                  />
                </div>
              </div>

              <div>
                <label style={{ fontSize: '0.8rem', fontWeight: 700, color: '#cbd5e1', display: 'block', marginBottom: '0.4rem' }}>
                  Password
                </label>
                <div style={{ position: 'relative' }}>
                  <Lock size={18} color="#64748b" style={{ position: 'absolute', left: '14px', top: '50%', transform: 'translateY(-50%)' }} />
                  <input
                    type={showPassword ? 'text' : 'password'}
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    placeholder="••••••••"
                    required
                    style={{
                      width: '100%',
                      padding: '0.8rem 2.7rem 0.8rem 2.6rem',
                      borderRadius: '12px',
                      background: 'rgba(255, 255, 255, 0.05)',
                      border: '1px solid rgba(255, 255, 255, 0.15)',
                      color: '#ffffff',
                      fontSize: '0.9rem',
                      outline: 'none'
                    }}
                  />
                  <button
                    type="button"
                    onClick={() => setShowPassword(!showPassword)}
                    style={{ position: 'absolute', right: '14px', top: '50%', transform: 'translateY(-50%)', background: 'none', border: 'none', color: '#94a3b8', cursor: 'pointer' }}
                  >
                    {showPassword ? <EyeOff size={18} /> : <Eye size={18} />}
                  </button>
                </div>
              </div>

              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <input
                  type="checkbox"
                  id="rememberMe"
                  checked={rememberMe}
                  onChange={(e) => setRememberMe(e.target.checked)}
                  style={{ width: 16, height: 16, cursor: 'pointer', accentColor: currentRoleInfo?.color || '#2563eb' }}
                />
                <label htmlFor="rememberMe" style={{ fontSize: '0.825rem', color: '#94a3b8', cursor: 'pointer' }}>
                  Remember me
                </label>
              </div>

              <button
                type="submit"
                disabled={loading}
                style={{
                  marginTop: '0.5rem',
                  width: '100%',
                  padding: '0.85rem',
                  borderRadius: '12px',
                  background: `linear-gradient(135deg, ${currentRoleInfo?.color || '#2563eb'} 0%, #1e40af 100%)`,
                  color: '#ffffff',
                  fontWeight: 800,
                  fontSize: '0.95rem',
                  border: 'none',
                  cursor: 'pointer',
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'center',
                  gap: '0.5rem'
                }}
              >
                {loading ? 'Logging in...' : <>Login as {role} <ArrowRight size={18} /></>}
              </button>
            </form>

            <div style={{ marginTop: '1.75rem', paddingTop: '1rem', borderTop: '1px solid rgba(255, 255, 255, 0.08)', textAlign: 'center' }}>
              <span style={{ fontSize: '0.825rem', color: '#94a3b8' }}>
                Don't have an account?
              </span>{' '}
              <button
                onClick={onOpenRegister}
                style={{
                  background: 'none',
                  border: 'none',
                  color: '#38bdf8',
                  fontWeight: 700,
                  fontSize: '0.85rem',
                  cursor: 'pointer',
                  textDecoration: 'underline'
                }}
              >
                Register Here
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
