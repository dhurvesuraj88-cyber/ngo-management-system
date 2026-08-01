import React, { useState } from 'react';
import {
  FaHeart,
  FaFacebookF,
  FaTwitter,
  FaInstagram,
  FaLinkedinIn,
  FaYoutube,
  FaPaperPlane,
  FaCheckCircle,
  FaShieldAlt
} from 'react-icons/fa';
import './Footer.css';


const Footer = ({ onOpenDonation, onOpenVolunteer }) => {
  const [newsletterEmail, setNewsletterEmail] = useState('');
  const [newsletterSubbed, setNewsletterSubbed] = useState(false);
  const [activeModalPolicy, setActiveModalPolicy] = useState(null); // 'privacy' or 'terms'

  const handleNewsletterSubmit = (e) => {
    e.preventDefault();
    if (newsletterEmail) {
      setNewsletterSubbed(true);
    }
  };

  return (
    <>
      <footer className="footer-section">
        {/* Top Newsletter Bar */}
        <div className="footer-newsletter-bar">
          <div className="container-custom newsletter-inner">
            <div className="newsletter-text">
              <h3>Stay Connected with Our Cause</h3>
              <p>Subscribe to our monthly impact bulletin & receive field updates directly.</p>
            </div>

            {!newsletterSubbed ? (
              <form onSubmit={handleNewsletterSubmit} className="newsletter-form">
                <input
                  type="email"
                  required
                  placeholder="Enter your email address..."
                  value={newsletterEmail}
                  onChange={(e) => setNewsletterEmail(e.target.value)}
                />
                <button type="submit" className="btn btn-secondary">
                  <FaPaperPlane /> Subscribe
                </button>
              </form>
            ) : (
              <div className="newsletter-success">
                <FaCheckCircle /> Thank you for subscribing!
              </div>
            )}
          </div>
        </div>

        {/* Main Footer Grid */}
        <div className="container-custom footer-container">
          <div className="footer-grid">
            {/* Column 1: Brand & About */}
            <div className="footer-col brand-col">
              <div className="footer-logo">
                
                <div>
                  <span className="footer-title">संवाद पुनर्वसन केंद्र</span>
                  <span className="footer-sub"> समजून घेणे | साथ देणे | सक्षम बनवणे</span>
                </div>
              </div>

              <p className="footer-about-text">
                SANWAAD REHABILITATION CENTRE is a registered non-profit organization dedicated to improving education, healthcare, environmental sustainability, and community development for underprivileged families.
              </p>

              <div className="social-icons-row">
                <a href="#facebook" className="social-btn" aria-label="Facebook"><FaFacebookF /></a>
                <a href="#twitter" className="social-btn" aria-label="Twitter"><FaTwitter /></a>
                <a href="#instagram" className="social-btn" aria-label="Instagram"><FaInstagram /></a>
                <a href="#linkedin" className="social-btn" aria-label="LinkedIn"><FaLinkedinIn /></a>
                <a href="#youtube" className="social-btn" aria-label="YouTube"><FaYoutube /></a>
              </div>
            </div>

            {/* Column 2: Quick Links */}
            <div className="footer-col">
              <h4>Quick Navigation</h4>
              <ul className="footer-links-list">
                <li><a href="#hero">Home</a></li>
                <li><a href="#about">About Us</a></li>
                <li><a href="#impact">Our Impact</a></li>
                <li><a href="#programs">What We Do</a></li>
                <li><a href="#projects">Featured Projects</a></li>
                <li><a href="#events">Recent Events</a></li>
              </ul>
            </div>

            {/* Column 3: Causes & Action */}
            <div className="footer-col">
              <h4>Causes & Support</h4>
              <ul className="footer-links-list">
                <li><a href="#gallery">Media Gallery</a></li>
                <li><a href="#stories">Success Stories</a></li>
                <li><a href="#why-us">Why Choose Us</a></li>
                <li><a href="#news">News & Articles</a></li>
                <li><button onClick={onOpenVolunteer} className="text-link-btn">Become a Volunteer</button></li>
                <li><button onClick={() => onOpenDonation()} className="text-link-btn font-bold">Donate Now ❤️</button></li>
              </ul>
            </div>

            {/* Column 4: Legal & Registration */}
            <div className="footer-col">
              <h4>Trust & Transparency</h4>
              <div className="footer-trust-badge">
                <FaShieldAlt className="shield-icon" />
                <div>
                  <strong>80G & 12A Certified</strong>
                  <p>All contributions are 50% Tax Exempt under Section 80G of Income Tax Act.</p>
                </div>
              </div>

              <div className="policy-links-list">
                <button onClick={() => setActiveModalPolicy('privacy')} className="policy-btn">
                  Privacy Policy
                </button>
                <span className="dot">•</span>
                <button onClick={() => setActiveModalPolicy('terms')} className="policy-btn">
                  Terms & Conditions
                </button>
              </div>
            </div>
          </div>

          {/* Bottom Copyright Row */}
          <div className="footer-bottom-bar">
            <p>&copy; {new Date().getFullYear()} SANWAAD REHABILITATION CENTRE . All Rights Reserved. Made with ❤️ for a Better Future.</p>
          </div>
        </div>
      </footer>

      {/* Policy Modals */}
      {activeModalPolicy && (
        <div className="modal-overlay" onClick={() => setActiveModalPolicy(null)}>
          <div className="modal-card-simple" onClick={(e) => e.stopPropagation()}>
            <h3>{activeModalPolicy === 'privacy' ? 'Privacy Policy' : 'Terms of Service'}</h3>
            <div className="policy-modal-body">
              {activeModalPolicy === 'privacy' ? (
                <p>
                  SANWAAD REHABILITATION CENTRE is committed to protecting your privacy. We store personal information securely with bank-grade 256-bit encryption and never sell or distribute donor data to third parties. Tax exemption receipts are generated strictly for authorized financial compliance.
                </p>
              ) : (
                <p>
                  By donating or registering as a volunteer with SANWAAD REHABILITATION CENTRE, you agree to support our core mission of non-discriminatory social welfare. All funds allocated to specific campaigns are used solely for verified project expenses and community aid.
                </p>
              )}
            </div>
            <button className="btn btn-primary btn-sm" onClick={() => setActiveModalPolicy(null)}>
              Close Document
            </button>
          </div>
        </div>
      )}
    </>
  );
};

export default Footer;