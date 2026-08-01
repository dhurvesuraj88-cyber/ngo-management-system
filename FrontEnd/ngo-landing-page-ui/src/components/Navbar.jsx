import React, { useState, useEffect } from 'react';
import { FaHeart, FaBars, FaTimes, FaHandsHelping, FaPhoneAlt, FaUserShield, FaSignOutAlt } from 'react-icons/fa';
import './Navbar.css';
import logo from "/assets/logo.png";

const Navbar = ({ onOpenDonation, onOpenVolunteer, onOpenAuth, currentUser, onLogout, onOpenDashboard }) => {
  const [scrolled, setScrolled] = useState(false);
  const [mobileMenuOpen, setMobileMenuOpen] = useState(false);

  useEffect(() => {
    const handleScroll = () => {
      if (window.scrollY > 40) {
        setScrolled(true);
      } else {
        setScrolled(false);
      }
    };
    window.addEventListener('scroll', handleScroll);
    return () => window.removeEventListener('scroll', handleScroll);
  }, []);

  const navLinks = [
    { name: 'Home', href: '#hero' },
    { name: 'About Us', href: '#about' },
    { name: 'Programs', href: '#programs' },
    { name: 'Projects', href: '#projects' },
    { name: 'Events', href: '#events' },
    { name: 'Gallery', href: '#gallery' },
    { name: 'Success Stories', href: '#stories' },
    { name: 'Partners', href: '#partners' },
  
   
  ];

  return (
    <>
      {/* Top Contact & Portal Bar */}
      <div className="top-bar">
        <div className="container-custom top-bar-inner">
          <div className="top-bar-left">
            
          </div>

          <div className="top-bar-right">
            

            
          </div>
        </div>
      </div>

      {/* Main Sticky Navbar */}
      <header className={`navbar-header ${scrolled ? 'navbar-scrolled' : ''}`}>
        <div className="container-custom navbar-container">
          {/* NGO Logo */}
          <a href="#hero" className="logo-brand">
  <img
    src={logo}
    alt="SANWAAD REHABILITATION CENTRE Logo"
    className="logo-image"
  />

  <div className="logo-text-group">
    <span className="logo-title">
      SANWAAD REHABILITATION CENTRE
    </span>

    <span className="logo-subtitle">
       UNDERSTAND | SUPPORT | EMPOWER
    </span>
  </div>
</a>

          {/* Desktop Nav Links */}
          <nav className="desktop-nav">
            {navLinks.map((link) => (
              <a key={link.name} href={link.href} className="nav-item-link">
                {link.name}
              </a>
            ))}
          </nav>

          {/* Action Buttons */}
          <div className="nav-actions">
            

            <button className="donate-btn pulse-button" onClick={() => onOpenDonation()}>
              <FaHeart /> Donate
            </button>

            {/* Portal Login Button at Top Right */}
            {!currentUser ? (
              <button className="top-bar-auth-btn" onClick={onOpenAuth}>
                <FaUserShield /> Portal Login
              </button>
            ) : (
              <div className="logged-user-pill">
                <span className="user-role-badge" onClick={onOpenDashboard}>
                  <FaUserShield /> {currentUser.role}
                </span>
                <button className="top-logout-btn" onClick={onLogout} title="Logout">
                  <FaSignOutAlt />
                </button>
              </div>
            )}

            <button
              className="mobile-hamburger"
              onClick={() => setMobileMenuOpen(!mobileMenuOpen)}
              aria-label="Toggle menu"
            >
              {mobileMenuOpen ? <FaTimes /> : <FaBars />}
            </button>
          </div>
        </div>

        {/* Mobile Navigation Drawer */}
        {mobileMenuOpen && (
          <div className="mobile-menu-drawer">
            <div className="mobile-nav-links">
              {!currentUser ? (
                <button
                  className="btn btn-outline full-width-btn"
                  onClick={() => {
                    setMobileMenuOpen(false);
                    onOpenAuth();
                  }}
                >
                  <FaUserShield /> Portal Login
                </button>
              ) : (
                <button
                  className="btn btn-secondary full-width-btn"
                  onClick={() => {
                    setMobileMenuOpen(false);
                    onOpenDashboard();
                  }}
                >
                  Open {currentUser.role} Portal
                </button>
              )}

              {navLinks.map((link) => (
                <a
                  key={link.name}
                  href={link.href}
                  className="mobile-nav-item"
                  onClick={() => setMobileMenuOpen(false)}
                >
                  {link.name}
                </a>
              ))}
              <div className="mobile-menu-btns">
                <button
                  className="btn btn-primary full-width-btn"
                  onClick={() => {
                    setMobileMenuOpen(false);
                    onOpenDonation();
                  }}
                >
                  <FaHeart /> Donate Now
                </button>
                <button
                  className="btn btn-outline full-width-btn"
                  onClick={() => {
                    setMobileMenuOpen(false);
                    onOpenVolunteer();
                  }}
                >
                  <FaHandsHelping /> Become a Volunteer
                </button>
              </div>
            </div>
          </div>
        )}
      </header>
    </>
  );
};

export default Navbar;