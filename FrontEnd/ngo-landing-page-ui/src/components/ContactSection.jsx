import React, { useState } from 'react';
import { FaMapMarkerAlt, FaPhoneAlt, FaEnvelope, FaClock, FaPaperPlane, FaCheckCircle } from 'react-icons/fa';
import { contactInfo } from '../data/ngoData';
import './ContactSection.css';

const ContactSection = () => {
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    phone: '',
    subject: 'General Inquiry',
    message: ''
  });

  const [isSubmitting, setIsSubmitting] = useState(false);
  const [submitted, setSubmitted] = useState(false);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setTimeout(() => {
      setIsSubmitting(false);
      setSubmitted(true);
    }, 1000);
  };

  return (
    <section id="contact" className="section-padding contact-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Get In Touch</span>
          <h2 className="section-title">Contact SANWAAD REHABILITATION CENTRE</h2>
          <p className="section-subtitle">
            Have questions about our projects, donations, CSR partnerships, or volunteering? Reach out to us anytime!
          </p>
        </div>

        <div className="contact-grid">
          {/* Left Column: Contact Cards & Info */}
          <div className="contact-info-col">
            <div className="contact-card">
              <div className="contact-icon"><FaMapMarkerAlt /></div>
              <div>
                <h4>Headquarters Address</h4>
                <p>{contactInfo.address}</p>
              </div>
            </div>

            <div className="contact-card">
              <div className="contact-icon"><FaPhoneAlt /></div>
              <div>
                <h4>Phone & WhatsApp Helpline</h4>
                <p>{contactInfo.phone}</p>
              </div>
            </div>

            <div className="contact-card">
              <div className="contact-icon"><FaEnvelope /></div>
              <div>
                <h4>Email Support</h4>
                <p>{contactInfo.email}</p>
              </div>
            </div>

            <div className="contact-card">
              <div className="contact-icon"><FaClock /></div>
              <div>
                <h4>Office Working Hours</h4>
                <p>{contactInfo.hours}</p>
              </div>
            </div>

            {/* Google Map Frame */}
            <div className="map-frame-box">
              <iframe
                title=" SANWAAD REHABILITATION CENTRE Location Map"
                src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3770.7925184852936!2d72.8504!3d19.0625!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x0%3A0x0!2zMTnCsDAzJzQ1LjAiTiA3MsKwNTEnMDEuNCJF!5e0!3m2!1sen!2sin!4v1650000000000!5m2!1sen!2sin"
                width="100%"
                height="220"
                style={{ border: 0, borderRadius: '16px' }}
                allowFullScreen=""
                loading="lazy"
              ></iframe>
            </div>
          </div>

          {/* Right Column: Contact Form */}
          <div className="contact-form-col glass-card">
            <h3>Send Us a Message</h3>
            <p className="form-sub-txt">Fill out the form below and our team will get back to you within 24 hours.</p>

            {!submitted ? (
              <form onSubmit={handleSubmit} className="contact-form">
                <div className="form-row-2">
                  <div className="form-field">
                    <label>Your Name *</label>
                    <input
                      type="text"
                      name="name"
                      required
                      placeholder="e.g. Vikram Verma"
                      value={formData.name}
                      onChange={handleChange}
                    />
                  </div>
                  <div className="form-field">
                    <label>Email Address *</label>
                    <input
                      type="email"
                      name="email"
                      required
                      placeholder="vikram@example.com"
                      value={formData.email}
                      onChange={handleChange}
                    />
                  </div>
                </div>

                <div className="form-row-2">
                  <div className="form-field">
                    <label>Phone Number</label>
                    <input
                      type="tel"
                      name="phone"
                      placeholder="+91 98765 43210"
                      value={formData.phone}
                      onChange={handleChange}
                    />
                  </div>
                  <div className="form-field">
                    <label>Subject</label>
                    <select name="subject" value={formData.subject} onChange={handleChange}>
                      <option value="General Inquiry">General Inquiry</option>
                      <option value="Donation Support">Donation & Tax Receipt Support</option>
                      <option value="CSR Partnership">CSR Corporate Partnership</option>
                      <option value="Volunteering">Volunteering Opportunity</option>
                      <option value="Media/Press">Media & Press</option>
                    </select>
                  </div>
                </div>

                <div className="form-field">
                  <label>Your Message *</label>
                  <textarea
                    name="message"
                    rows="5"
                    required
                    placeholder="Type your message here..."
                    value={formData.message}
                    onChange={handleChange}
                  ></textarea>
                </div>

                <button type="submit" className="btn btn-primary btn-lg full-width-btn" disabled={isSubmitting}>
                  {isSubmitting ? 'Sending Message...' : <><FaPaperPlane /> Send Message</>}
                </button>
              </form>
            ) : (
              <div className="contact-success-msg">
                <FaCheckCircle className="success-icon" />
                <h4>Message Sent Successfully!</h4>
                <p>Thank you <strong>{formData.name}</strong>. We have received your inquiry regarding <strong>{formData.subject}</strong> and will respond shortly to <strong>{formData.email}</strong>.</p>
                <button className="btn btn-outline btn-sm" onClick={() => setSubmitted(false)}>
                  Send Another Message
                </button>
              </div>
            )}
          </div>
        </div>
      </div>
    </section>
  );
};

export default ContactSection;
