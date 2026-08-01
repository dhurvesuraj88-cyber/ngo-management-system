import React from 'react';
import { FaCheckCircle } from 'react-icons/fa';
import { whyChooseUsData } from '../data/ngoData';
import './WhyChooseUs.css';

const WhyChooseUs = () => {
  return (
    <section id="why-us" className="section-padding why-choose-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Trust & Reliability</span>
          <h2 className="section-title">Why Choose MSANWAAD REHABILITATION CENTRE?</h2>
          <p className="section-subtitle">
            We operate with zero compromise on integrity, impact accuracy, and financial accountability.
          </p>
        </div>

        <div className="why-grid">
          {whyChooseUsData.map((item) => (
            <div key={item.id} className="why-card glass-card">
              <div className="why-check-circle">
                <FaCheckCircle />
              </div>
              <h3>{item.title}</h3>
              <p>{item.desc}</p>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default WhyChooseUs;
