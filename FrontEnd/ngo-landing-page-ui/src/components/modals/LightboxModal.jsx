import React from 'react';
import { FaTimes } from 'react-icons/fa';

const LightboxModal = ({ photo, onClose }) => {
  if (!photo) return null;

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="lightbox-modal-content" onClick={(e) => e.stopPropagation()}>
        <button className="modal-close-btn" onClick={onClose} style={{ color: '#ffffff', background: 'rgba(255,255,255,0.2)' }}>
          <FaTimes />
        </button>
        <img src={photo.image} alt={photo.title} style={{ maxWidth: '100%', maxHeight: '80vh', borderRadius: '12px', objectFit: 'contain' }} />
        <div style={{ color: '#ffffff', marginTop: '1rem', textAlign: 'center' }}>
          <h3 style={{ fontSize: '1.25rem', marginBottom: '0.25rem' }}>{photo.title}</h3>
          <span style={{ fontSize: '0.875rem', background: '#10b981', padding: '0.2rem 0.75rem', borderRadius: '20px' }}>{photo.category}</span>
        </div>
      </div>
    </div>
  );
};

export default LightboxModal;
