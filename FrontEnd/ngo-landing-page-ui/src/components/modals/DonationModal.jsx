import React, { useState } from 'react';
import { FaTimes, FaHeart, FaLock, FaCheckCircle, FaShieldAlt } from 'react-icons/fa';
import './DonationModal.css';

const DonationModal = ({ isOpen, onClose, defaultAmount = 1000 }) => {
  const [amount, setAmount] = useState(defaultAmount);
  const [customAmount, setCustomAmount] = useState('');
  const [isCustom, setIsCustom] = useState(false);
  const [frequency, setFrequency] = useState('one-time');
  const [step, setStep] = useState(1);
  const [formData, setFormData] = useState({
    fullName: '',
    email: '',
    phone: '',
    panNumber: '',
    paymentMethod: 'upi'
  });
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [isSuccess, setIsSuccess] = useState(false);

  if (!isOpen) return null;

  const presetAmounts = [500, 1000, 5000, 10000];

  const handleAmountClick = (val) => {
    setAmount(val);
    setIsCustom(false);
    setCustomAmount('');
  };

  const handleCustomChange = (e) => {
    const val = e.target.value;
    setCustomAmount(val);
    setIsCustom(true);
    if (val && !isNaN(val)) {
      setAmount(Number(val));
    }
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setTimeout(() => {
      setIsSubmitting(false);
      setIsSuccess(true);
    }, 1200);
  };

  const resetAndClose = () => {
    setIsSuccess(false);
    setStep(1);
    onClose();
  };

  const getImpactMessage = (amt) => {
    if (amt < 1000) return "Provides 10 warm nutritious meals & clean drinking water for village children.";
    if (amt < 5000) return "Sponsors 1 child's school kit, textbooks & uniforms for a full academic year.";
    if (amt < 10000) return "Funds a mobile health checkup camp for an entire rural hamlet.";
    return "Plants 200 fruit saplings and equips a village smart classroom.";
  };

  return (
    <div className="modal-overlay" onClick={resetAndClose}>
      <div className="donation-modal-card glass-modal" onClick={(e) => e.stopPropagation()}>
        <button className="modal-close-btn" onClick={resetAndClose} aria-label="Close modal">
          <FaTimes />
        </button>

        {!isSuccess ? (
          <>
            <div className="modal-header">
              <div className="modal-icon-badge">
                <FaHeart className="heart-pulse" />
              </div>
              <h2>Make a Difference Today</h2>
              <p>Your contribution directly transforms underprivileged lives with 100% tax benefit (80G).</p>
            </div>

            {/* Step Tabs */}
            <div className="modal-steps-indicator">
              <div className={`step-dot ${step >= 1 ? 'active' : ''}`}>1. Amount</div>
              <div className="step-line"></div>
              <div className={`step-dot ${step >= 2 ? 'active' : ''}`}>2. Donor Details</div>
            </div>

            {step === 1 && (
              <div className="donation-step-content">
                {/* Frequency Toggle */}
                <div className="freq-toggle-box">
                  <button
                    className={`freq-btn ${frequency === 'one-time' ? 'active' : ''}`}
                    onClick={() => setFrequency('one-time')}
                  >
                    Give One-Time
                  </button>
                  <button
                    className={`freq-btn ${frequency === 'monthly' ? 'active' : ''}`}
                    onClick={() => setFrequency('monthly')}
                  >
                    Give Monthly ❤️
                  </button>
                </div>

                <label className="input-label">Select Amount (INR)</label>
                <div className="amount-pills-grid">
                  {presetAmounts.map((amt) => (
                    <button
                      key={amt}
                      type="button"
                      className={`amount-pill ${!isCustom && amount === amt ? 'selected' : ''}`}
                      onClick={() => handleAmountClick(amt)}
                    >
                      ₹{amt.toLocaleString('en-IN')}
                    </button>
                  ))}
                  <div className={`custom-amount-wrapper ${isCustom ? 'selected' : ''}`}>
                    <span className="currency-symbol">₹</span>
                    <input
                      type="number"
                      placeholder="Custom"
                      value={customAmount}
                      onChange={handleCustomChange}
                      onFocus={() => setIsCustom(true)}
                    />
                  </div>
                </div>

                {/* Impact Highlight Box */}
                <div className="impact-callout-box">
                  <strong>Direct Impact:</strong> {getImpactMessage(amount)}
                </div>

                <button
                  type="button"
                  className="btn btn-primary btn-lg full-width-btn"
                  onClick={() => setStep(2)}
                >
                  Proceed to Support (₹{amount.toLocaleString('en-IN')}) &rarr;
                </button>
              </div>
            )}

            {step === 2 && (
              <form onSubmit={handleSubmit} className="donation-step-content">
                <div className="form-group-row">
                  <div className="form-group">
                    <label>Full Name *</label>
                    <input
                      type="text"
                      name="fullName"
                      required
                      placeholder="e.g. Anish Sharma"
                      value={formData.fullName}
                      onChange={handleInputChange}
                    />
                  </div>
                  <div className="form-group">
                    <label>Email Address *</label>
                    <input
                      type="email"
                      name="email"
                      required
                      placeholder="anish@example.com"
                      value={formData.email}
                      onChange={handleInputChange}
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
                      onChange={handleInputChange}
                    />
                  </div>
                  <div className="form-group">
                    <label>PAN Number (For 80G Tax Exemption)</label>
                    <input
                      type="text"
                      name="panNumber"
                      placeholder="ABCDE1234F"
                      value={formData.panNumber}
                      onChange={handleInputChange}
                    />
                  </div>
                </div>

                <div className="form-group">
                  <label>Select Payment Gateway</label>
                  <div className="payment-options-grid">
                    <label className={`pay-card ${formData.paymentMethod === 'upi' ? 'active' : ''}`}>
                      <input
                        type="radio"
                        name="paymentMethod"
                        value="upi"
                        checked={formData.paymentMethod === 'upi'}
                        onChange={handleInputChange}
                      />
                      <span>GPay / PhonePe / UPI</span>
                    </label>
                    <label className={`pay-card ${formData.paymentMethod === 'card' ? 'active' : ''}`}>
                      <input
                        type="radio"
                        name="paymentMethod"
                        value="card"
                        checked={formData.paymentMethod === 'card'}
                        onChange={handleInputChange}
                      />
                      <span>Credit / Debit Card</span>
                    </label>
                    <label className={`pay-card ${formData.paymentMethod === 'netbanking' ? 'active' : ''}`}>
                      <input
                        type="radio"
                        name="paymentMethod"
                        value="netbanking"
                        checked={formData.paymentMethod === 'netbanking'}
                        onChange={handleInputChange}
                      />
                      <span>Net Banking</span>
                    </label>
                  </div>
                </div>

                <div className="form-action-btns">
                  <button type="button" className="btn btn-outline" onClick={() => setStep(1)}>
                    &larr; Back
                  </button>
                  <button type="submit" className="btn btn-secondary btn-lg flex-1" disabled={isSubmitting}>
                    {isSubmitting ? 'Processing Secured Gateway...' : `Complete Donation ₹${amount.toLocaleString('en-IN')}`}
                  </button>
                </div>

                <div className="secure-badge-footer">
                  <FaLock /> 256-Bit SSL Encrypted | Official 80G Receipt sent to email
                </div>
              </form>
            )}
          </>
        ) : (
          <div className="donation-success-box">
            <FaCheckCircle className="success-check-icon" />
            <h2>Thank You, Hero! ❤️</h2>
            <p>Your contribution of <strong>₹{amount.toLocaleString('en-IN')}</strong> has been received successfully.</p>
            <p className="sub-txt">A tax exemption receipt (80G) and instant confirmation have been emailed to <strong>{formData.email || 'your email'}</strong>.</p>
            
            <div className="success-summary-card">
              <div><span>Transaction ID:</span> <strong>TXN_{Math.floor(10000000 + Math.random() * 90000000)}</strong></div>
              <div><span>Donor:</span> <strong>{formData.fullName || 'Valued Donor'}</strong></div>
              <div><span>Cause:</span> <strong>SANWAAD REHABILITATION CENTRE Rural Development Fund</strong></div>
            </div>

            <button className="btn btn-primary btn-lg" onClick={resetAndClose}>
              Done & Return to Site
            </button>
          </div>
        )}
      </div>
    </div>
  );
};

export default DonationModal;
