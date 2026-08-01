import React from 'react';
import { FaArrowRight } from 'react-icons/fa';
import { programsData } from '../data/ngoData';
import './Programs.css';

const Programs = ({ onOpenDonation }) => {
  return (
    <section id="programs" className="section-padding programs-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Core Pillars</span>
          <h2 className="section-title">Our Programs & Initiatives</h2>
          <p className="section-subtitle">
            Targeted interventions focused on creating self-sustaining change across key development domains.
          </p>
        </div>

        <div className="programs-grid">
          {programsData.map((prog) => (
            <div key={prog.id} className="program-card">
              <div className="program-top-row">
                <div className="program-icon-badge">{prog.icon}</div>
                <span className="program-pill">{prog.badge}</span>
              </div>
              <h3>{prog.title}</h3>
              <p>{prog.desc}</p>
              <button className="program-link-btn" onClick={() => onOpenDonation(1000)}>
                Support Cause <FaArrowRight />
              </button>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default Programs;