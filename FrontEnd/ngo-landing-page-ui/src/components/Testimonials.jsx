import React from 'react';
import { FaStar, FaQuoteLeft } from 'react-icons/fa';
import { testimonialsData } from '../data/ngoData';
import './Testimonials.css';

const Testimonials = () => {
  return (
    <section id="testimonials" className="section-padding testimonials-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Voices of Hope</span>
          <h2 className="section-title">What Our Volunteers & Donors Say</h2>
          <p className="section-subtitle">
            Heartfelt stories from individuals who have partnered with us in creating lasting social impact.
          </p>
        </div>

        <div className="testimonials-grid">
          {testimonialsData.map((item) => (
            <div key={item.id} className="testimonial-card glass-card">
              <div className="testimonial-top">
                <FaQuoteLeft className="test-quote-icon" />
                <div className="star-rating">
                  {[...Array(item.rating)].map((_, i) => (
                    <FaStar key={i} className="star-filled" />
                  ))}
                </div>
              </div>

              <p className="test-quote-text">"{item.quote}"</p>

              <div className="test-author-box">
                <img src={item.avatar} alt={item.name} />
                <div>
                  <strong>{item.name}</strong>
                  <span>{item.role}</span>
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default Testimonials;