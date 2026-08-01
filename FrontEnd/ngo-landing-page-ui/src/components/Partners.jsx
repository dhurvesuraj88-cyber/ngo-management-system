import React from 'react';
import { partnersData } from '../data/ngoData';
import './Partners.css';

const Partners = () => {
  // Duplicate partners array for smooth infinite marquee looping
  const marqueePartners = [...partnersData, ...partnersData, ...partnersData];

  return (
    <section id="partners" className="section-padding partners-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Trusted Alliances</span>
          <h2 className="section-title">Our Partners & CSR Sponsors</h2>
          <p className="section-subtitle">
            Supported by leading corporate CSR initiatives, philanthropic trusts, and government bodies.
          </p>
        </div>
      </div>

      <div className="marquee-wrapper">
        <div className="animate-marquee">
          {marqueePartners.map((partner, index) => (
            <div key={`${partner.id}-${index}`} className="partner-logo-card">
              <div className="partner-logo-emblem">
                <span>{partner.logoText}</span>
              </div>
              <div className="partner-info">
                <strong>{partner.name}</strong>
                <span className="partner-type-tag">{partner.type}</span>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default Partners;