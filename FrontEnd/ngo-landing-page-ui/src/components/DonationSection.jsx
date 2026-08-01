import React, { useState } from 'react';
import { FaHeart, FaShieldAlt, FaCheckCircle, FaLock } from 'react-icons/fa';
import './DonationSection.css';

const DonationSection = ({ onOpenDonation }) => {
  const [selectedAmt, setSelectedAmt] = useState(1000);
  const [customVal, setCustomVal] = useState('');
  const [isCustom, setIsCustom] = useState(false);

  const presets = [500, 1000, 5000];

  const handleSelectPreset = (amt) => {
    setSelectedAmt(amt);
    setIsCustom(false);
    setCustomVal('');
  };

  const handleCustomInput = (e) => {
    const val = e.target.value;
    setCustomVal(val);
    setIsCustom(true);
    if (val && !isNaN(val)) {
      setSelectedAmt(Number(val));
    }
  };

  const handleDonateNow = () => {
    onOpenDonation(selectedAmt);
  };

  return (
    <section id="donate" className="section-padding donation-hub-section">
      <div className="container-custom">
        <div className="donation-card-hub glass-card">
          <div className="hub-left-info">
            <span className="section-badge">Direct Impact</span>
            <h2>Transform Lives Today</h2>
            <p>
              Your generosity provides nutritious meals, digital education tools, clean drinking water, and essential healthcare to families in need.
            </p>

            <ul className="donation-guarantee-list">
              <li><FaCheckCircle className="check-ic" /> 100% Tax Exemption Under Section 80G</li>
              <li><FaCheckCircle className="check-ic" /> Monthly Impact Reports & Geo-Tagged Receipts</li>
              <li><FaCheckCircle className="check-ic" /> 256-Bit SSL Encrypted Safe Gateway</li>
            </ul>

            <div className="security-tag-box">
              <FaLock /> Verified Non-Profit NGO Registration #MH/2016/001428
            </div>
          </div>

          <div className="hub-right-interactive">
            <label className="hub-label">Choose Your Donation Amount (₹)</label>

            <div className="hub-amounts-grid">
              {presets.map((amt) => (
                <button
                  key={amt}
                  type="button"
                  className={`hub-amount-btn ${!isCustom && selectedAmt === amt ? 'active' : ''}`}
                  onClick={() => handleSelectPreset(amt)}
                >
                  ₹{amt.toLocaleString('en-IN')}
                </button>
              ))}

              <div className={`hub-custom-input ${isCustom ? 'active' : ''}`}>
                <span className="rs-symbol">₹</span>
                <input
                  type="number"
                  placeholder="Custom Amount"
                  value={customVal}
                  onChange={handleCustomInput}
                  onFocus={() => setIsCustom(true)}
                />
              </div>
            </div>

            <div className="hub-impact-breakdown">
              <strong>Your ₹{selectedAmt.toLocaleString('en-IN')} Contribution Will:</strong>
              <p>
                {selectedAmt < 1000
                  ? 'Provide 10 hot nutritious meals for village school children.'
                  : selectedAmt < 5000
                  ? 'Sponsor 1 rural child’s complete school kit and uniforms for a year.'
                  : 'Fund a mobile health clinic camp for an entire hamlet.'}
              </p>
            </div>

            <button className="btn btn-secondary btn-lg hub-submit-btn pulse-button" onClick={handleDonateNow}>
              <FaHeart /> Donate ₹{selectedAmt.toLocaleString('en-IN')} Now
            </button>
          </div>
        </div>
      </div>
    </section>
  );
};

export default DonationSection;
