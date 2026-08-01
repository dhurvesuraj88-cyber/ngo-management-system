import React from 'react';
import { FaTimes, FaMapMarkerAlt, FaUsers, FaCalendarAlt, FaDonate } from 'react-icons/fa';
import './ProjectModal.css';

const ProjectModal = ({ project, onClose, onDonateClick }) => {
  if (!project) return null;

  const percent = Math.min(Math.round((project.raised / project.goal) * 100), 100);

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="project-modal-card glass-modal" onClick={(e) => e.stopPropagation()}>
        <button className="modal-close-btn" onClick={onClose} aria-label="Close modal">
          <FaTimes />
        </button>

        <div className="project-modal-hero-img">
          <img src={project.image} alt={project.title} />
          <span className="project-category-badge">{project.category}</span>
        </div>

        <div className="project-modal-body">
          <h2>{project.title}</h2>
          <div className="project-meta-row">
            <span><FaUsers /> {project.beneficiaries}</span>
            <span><FaCalendarAlt /> {project.daysLeft} Days Remaining</span>
          </div>

          <p className="project-full-desc">{project.desc}</p>

          <div className="project-modal-progress-box">
            <div className="progress-labels">
              <span>Raised: <strong>₹{project.raised.toLocaleString('en-IN')}</strong></span>
              <span>Goal: <strong>₹{project.goal.toLocaleString('en-IN')}</strong></span>
            </div>
            <div className="modal-progress-bar-bg">
              <div className="modal-progress-bar-fill" style={{ width: `${percent}%` }}></div>
            </div>
            <div className="progress-percent-txt">{percent}% Funded</div>
          </div>

          <div className="project-modal-highlights">
            <h4>Key Objectives:</h4>
            <ul>
              <li>Direct infrastructure establishment and supply distribution.</li>
              <li>Monthly progress monitoring with transparent financial reporting.</li>
              <li>Community leadership training for long-term sustainability.</li>
            </ul>
          </div>

          <div className="project-modal-actions">
            <button
              className="btn btn-secondary btn-lg full-width-btn"
              onClick={() => {
                onClose();
                if (onDonateClick) onDonateClick(project.raised < project.goal ? 2000 : 1000);
              }}
            >
              <FaDonate /> Support This Project Now
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default ProjectModal;
