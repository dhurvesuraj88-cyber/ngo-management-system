import React from 'react';
import { FaHeart, FaEye, FaUsers, FaClock } from 'react-icons/fa';
import { featuredProjects } from '../data/ngoData';
import './FeaturedProjects.css';

const FeaturedProjects = ({ onSelectProject, onOpenDonation }) => {
  return (
    <section id="projects" className="section-padding projects-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Active Campaigns</span>
          <h2 className="section-title">Featured High-Impact Projects</h2>
          <p className="section-subtitle">
            Choose a verified cause and support directly with 100% financial transparency.
          </p>
        </div>

        <div className="projects-grid">
          {featuredProjects.map((proj) => {
            const percent = Math.min(Math.round((proj.raised / proj.goal) * 100), 100);
            return (
              <div key={proj.id} className="project-card">
                <div className="project-img-box">
                  <img src={proj.image} alt={proj.title} />
                  <span className="project-cat-pill">{proj.category}</span>
                </div>

                <div className="project-content-box">
                  <div className="project-sub-meta">
                    <span><FaUsers /> {proj.beneficiaries}</span>
                    <span><FaClock /> {proj.daysLeft} days left</span>
                  </div>

                  <h3>{proj.title}</h3>
                  <p>{proj.desc}</p>

                  <div className="project-progress-container">
                    <div className="progress-bar-bg">
                      <div className="progress-bar-fill" style={{ width: `${percent}%` }}></div>
                    </div>
                    <div className="progress-stats-row">
                      <span>Raised: <strong>₹{proj.raised.toLocaleString('en-IN')}</strong></span>
                      <span className="percent-badge">{percent}%</span>
                    </div>
                    <div className="goal-stat">Goal: ₹{proj.goal.toLocaleString('en-IN')}</div>
                  </div>

                  <div className="project-btn-row">
                    <button className="btn btn-outline btn-sm flex-1" onClick={() => onSelectProject(proj)}>
                      <FaEye /> View Details
                    </button>
                    <button className="btn btn-secondary btn-sm flex-1" onClick={() => onOpenDonation(2000)}>
                      <FaHeart /> Donate
                    </button>
                  </div>
                </div>
              </div>
            );
          })}
        </div>
      </div>
    </section>
  );
};

export default FeaturedProjects;
