import React from 'react';
import { FaHandsHelping, FaUserCheck, FaAward, FaHeart } from 'react-icons/fa';
import './VolunteerCTA.css';

const VolunteerCTA = ({ onOpenVolunteer }) => {
  return (
    <section className="volunteer-cta-section">
      <div className="cta-backdrop-gradient"></div>
      <div className="container-custom cta-container">
        <div className="cta-content-wrapper">
          <div className="cta-badge">
            <FaHandsHelping /> Join Our Movement
          </div>

          <h2>Become a Volunteer & Inspire Change</h2>
          <p>
            Whether you can spare 2 hours a weekend or wish to contribute your professional expertise in teaching, healthcare, or event organizing — your passion can transform a child's destiny.
          </p>

          <div className="cta-perks-row">
            <div className="perk-item">
              <FaUserCheck />
              <span>Official Volunteer Certificate & Letter of Recommendation</span>
            </div>
            <div className="perk-item">
              <FaAward />
              <span>Leadership & Social Impact Mentorship</span>
            </div>
            <div className="perk-item">
              <FaHeart />
              <span>Deep Lifelong Connections & On-Ground Joy</span>
            </div>
          </div>

          <button className="btn btn-secondary btn-lg pulse-button" onClick={onOpenVolunteer}>
            🤝 Apply Now to Volunteer
          </button>
        </div>
      </div>
    </section>
  );
};

export default VolunteerCTA;
