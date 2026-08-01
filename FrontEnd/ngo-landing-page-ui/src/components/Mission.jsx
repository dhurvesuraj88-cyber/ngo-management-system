import React from "react";
import "./Mission.css";
import { FaCheckCircle } from "react-icons/fa";

const Mission = () => {
  return (
    <section className="mission-section">
      <div className="mission-container">

        {/* Content */}
        <div className="mission-content">

          <span className="mission-tag">
            🌍 Our Mission
          </span>

          <h2>
            Empowering Communities,
            <br />
            Transforming Lives
          </h2>

          <p>
            At <strong>MANOBRAMHA FOUNDATION</strong>, our mission is to
            improve the quality of life for underprivileged communities by
            providing access to education, healthcare, clean water, skill
            development, environmental conservation, and sustainable livelihood
            opportunities. We believe that every individual deserves equal
            opportunities to grow and thrive.
          </p>

          <div className="mission-list">

            <div className="mission-item">
              <FaCheckCircle className="check-icon" />
              <span>Quality Education for Every Child</span>
            </div>

            <div className="mission-item">
              <FaCheckCircle className="check-icon" />
              <span>Accessible Healthcare Services</span>
            </div>

            <div className="mission-item">
              <FaCheckCircle className="check-icon" />
              <span>Women Empowerment & Skill Development</span>
            </div>

            <div className="mission-item">
              <FaCheckCircle className="check-icon" />
              <span>Rural Development & Sustainable Agriculture</span>
            </div>

            <div className="mission-item">
              <FaCheckCircle className="check-icon" />
              <span>Environmental Protection & Tree Plantation</span>
            </div>

            <div className="mission-item">
              <FaCheckCircle className="check-icon" />
              <span>Disaster Relief & Community Support</span>
            </div>

          </div>

          <button className="mission-btn">
            Learn More →
          </button>

        </div>

      </div>
    </section>
  );
};

export default Mission;