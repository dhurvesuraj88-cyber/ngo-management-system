import React from 'react';
import { FaHeart, FaBookOpen, FaHandsHelping, FaShieldAlt, FaUsers, FaArrowDown } from 'react-icons/fa';
import { heroData } from '../data/ngoData';
import './Hero.css';

const Hero = ({ onOpenDonation, onOpenVolunteer }) => {
  return (
    <section id="hero" className="hero-section">
      <div className="hero-backdrop-img">
        <img src={heroData.bgImage} alt="NGO Hero Banner" />
        <div className="hero-overlay-gradient"></div>
      </div>

      <div className="container-custom hero-container">
        <div className="hero-content-box">
          <div className="hero-badge animate-fade-in">
            <span className="live-pulse"></span>
            <span>Registered Non-Profit NGO | 80G Certified</span>
          </div>

          <h1 className="hero-heading animate-slide-up">
            {heroData.title}
          </h1>

          <p className="hero-description animate-slide-up-delay">
            {heroData.subtitle}
          </p>

          <div className="hero-buttons-group animate-slide-up-delay-2">
            <button className="btn btn-secondary btn-lg pulse-button" onClick={() => onOpenDonation()}>
              ❤️ Donate Now
            </button>
            <a href="#about" className="btn btn-white btn-lg">
              📖 Learn More
            </a>
            <button className="btn btn-outline btn-white-outline btn-lg" onClick={onOpenVolunteer}>
              🤝 Become a Volunteer
            </button>
          </div>

          <div className="hero-trust-metrics">
            <div className="trust-item">
              <FaShieldAlt className="trust-icon" />
              <div>
                <strong>100% Transparent</strong>
                <span>Audited Financial Reports</span>
              </div>
            </div>
            <div className="trust-divider"></div>
            <div className="trust-item">
              <FaUsers className="trust-icon" />
              <div>
                <strong>15,000+ Lives</strong>
                <span>Empowered & Uplifted</span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <a href="#about" className="hero-scroll-down" aria-label="Scroll to About Section">
        <FaArrowDown />
      </a>
    </section>
  );
};

export default Hero;