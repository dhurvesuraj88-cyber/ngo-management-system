import React, { useState } from 'react';
import { FaBullseye, FaEye, FaHandHoldingHeart, FaQuoteLeft, FaCheck } from 'react-icons/fa';
import { aboutData } from '../data/ngoData';
import './AboutUs.css';

const AboutUs = () => {
  const [activeTab, setActiveTab] = useState('mission');

  return (
    <section id="about" className="section-padding about-section">
      <div className="container-custom">
        <div className="about-grid">
          {/* Left Content Side */}
          <div className="about-content">
            <div className="section-badge">
              <FaHandHoldingHeart /> About SANWAAD REHABILITATION CENTRE
            </div>

            <h2 className="section-title">
              UNDERSTAND | SUPPORT | EMPOWER
            </h2>

            <p className="about-intro-text">
              {aboutData.intro}
            </p>

            {/* Required Example Quote Card */}
            <div className="about-example-quote-card">
              <FaQuoteLeft className="quote-icon" />
              <p>
                "{aboutData.quote}"
              </p>
            </div>

            {/* Interactive Tabs for Mission, Vision & Values */}
            <div className="about-tabs-header">
              <button
                className={`about-tab-btn ${activeTab === 'mission' ? 'active' : ''}`}
                onClick={() => setActiveTab('mission')}
              >
                <FaBullseye /> Mission
              </button>
              <button
                className={`about-tab-btn ${activeTab === 'vision' ? 'active' : ''}`}
                onClick={() => setActiveTab('vision')}
              >
                <FaEye /> Vision
              </button>
              <button
                className={`about-tab-btn ${activeTab === 'values' ? 'active' : ''}`}
                onClick={() => setActiveTab('values')}
              >
                <FaHandHoldingHeart /> Core Values
              </button>
            </div>

            <div className="about-tab-content-box">
              {activeTab === 'mission' && (
                <div className="tab-pane">
                  <h3>Our Mission</h3>
                  <p>{aboutData.mission}</p>
                </div>
              )}

              {activeTab === 'vision' && (
                <div className="tab-pane">
                  <h3>Our Vision</h3>
                  <p>{aboutData.vision}</p>
                </div>
              )}

              {activeTab === 'values' && (
                <div className="tab-pane values-pane">
                  <h3>Our Core Values</h3>
                  <div className="values-grid">
                    {aboutData.values.map((v, i) => (
                      <div key={i} className="value-mini-card">
                        <span className="value-check"><FaCheck /></span>
                        <div>
                          <strong>{v.title}:</strong> {v.desc}
                        </div>
                      </div>
                    ))}
                  </div>
                </div>
              )}
            </div>
          </div>

          {/* Right Image Side */}
          <div className="about-image-wrapper">
            <div className="about-img-frame">
              <img src={aboutData.image} alt="NGO Field Work Volunteers" />
              <div className="about-floating-badge">
                <span className="floating-number">10+</span>
                <span className="floating-text">Years of Groundwork Service</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>
  );
};

export default AboutUs;
