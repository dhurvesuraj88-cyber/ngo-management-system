import React, { useState } from 'react';
import { FaTimes, FaHandsHelping, FaCheckCircle } from 'react-icons/fa';
import './VolunteerModal.css';

const VolunteerModal = ({ isOpen, onClose }) => {
  const [formData, setFormData] = useState({
    fullName: '',
    email: '',
    phone: '',
    city: '',
    interest: 'Education',
    availability: 'Weekends',
    message: ''
  });
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [isSuccess, setIsSuccess] = useState(false);

  if (!isOpen) return null;

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setTimeout(() => {
      setIsSubmitting(false);
      setIsSuccess(true);
    }, 1000);
  };

  const resetAndClose = () => {
    setIsSuccess(false);
    onClose();
  };

  return (
    <div className="modal-overlay" onClick={resetAndClose}>
      <div className="volunteer-modal-card glass-modal" onClick={(e) => e.stopPropagation()}>
        <button className="modal-close-btn" onClick={resetAndClose} aria-label="Close modal">
          <FaTimes />
        </button>

        {!isSuccess ? (
          <>
            <div className="modal-header">
              <div className="modal-icon-badge volunteer-badge">
                <FaHandsHelping />
              </div>
              <h2>Join Our Volunteer Force</h2>
              <p>Be the change! Contribute your skills & time to empower rural communities.</p>
            </div>

            <form onSubmit={handleSubmit} className="volunteer-form">
              <div className="form-group-row">
                <div className="form-group">
                  <label>Full Name *</label>
                  <input
                    type="text"
                    name="fullName"
                    required
                    placeholder="Enter your full name"
                    value={formData.fullName}
                    onChange={handleChange}
                  />
                </div>
                <div className="form-group">
                  <label>Email Address *</label>
                  <input
                    type="email"
                    name="email"
                    required
                    placeholder="name@example.com"
                    value={formData.email}
                    onChange={handleChange}
                  />
                </div>
              </div>

              <div className="form-group-row">
                <div className="form-group">
                  <label>Phone Number *</label>
                  <input
                    type="tel"
                    name="phone"
                    required
                    placeholder="+91 98765 43210"
                    value={formData.phone}
                    onChange={handleChange}
                  />
                </div>
                <div className="form-group">
                  <label>Current City *</label>
                  <input
                    type="text"
                    name="city"
                    required
                    placeholder="e.g. Mumbai / Remote"
                    value={formData.city}
                    onChange={handleChange}
                  />
                </div>
              </div>

              <div className="form-group-row">
                <div className="form-group">
                  <label>Primary Field of Interest</label>
                  <select name="interest" value={formData.interest} onChange={handleChange}>
                    <option value="Education">📚 Education & Teaching</option>
                    <option value="Healthcare">🩺 Medical Camps & Healthcare</option>
                    <option value="Environment">🌱 Plantation & Cleanliness</option>
                    <option value="Women Empowerment">👩 Women Empowerment</option>
                    <option value="Event Mgmt">🎪 Event Management & Logistics</option>
                    <option value="Social Media">📱 Social Media & Content</option>
                  </select>
                </div>
                <div className="form-group">
                  <label>Availability</label>
                  <select name="availability" value={formData.availability} onChange={handleChange}>
                    <option value="Weekends">Weekends Only</option>
                    <option value="Weekdays">Weekdays</option>
                    <option value="Flexible">Flexible (On Demand)</option>
                    <option value="Full-time">Full-time Fellowship</option>
                  </select>
                </div>
              </div>

              <div className="form-group">
                <label>Why do you want to join SANWAAD REHABILITATION CENTRE? (Optional)</label>
                <textarea
                  name="message"
                  rows="3"
                  placeholder="Share a short note about your motivation or past volunteer experience..."
                  value={formData.message}
                  onChange={handleChange}
                ></textarea>
              </div>

              <button type="submit" className="btn btn-primary btn-lg full-width-btn" disabled={isSubmitting}>
                {isSubmitting ? 'Submitting Application...' : 'Submit Volunteer Application 🤝'}
              </button>
            </form>
          </>
        ) : (
          <div className="volunteer-success-box">
            <FaCheckCircle className="success-check-icon" />
            <h2>Welcome to the Team! 🤝</h2>
            <p>Thank you <strong>{formData.fullName}</strong> for expressing your passion to serve!</p>
            <p className="sub-txt">Our Volunteer Onboarding Coordinator will reach out to you via Email/WhatsApp within 24 hours.</p>

            <button className="btn btn-primary btn-lg" onClick={resetAndClose}>
              Done & Return
            </button>
          </div>
        )}
      </div>
    </div>
  );
};

export default VolunteerModal;
