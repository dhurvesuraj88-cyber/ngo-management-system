import React from 'react';
import { X, FileText } from 'lucide-react';

export default function ViewModal({ title, record, onClose }) {
  if (!record) return null;

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal-card" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem' }}>
            <div style={{ width: 34, height: 34, borderRadius: 8, background: '#eff6ff', color: '#2563eb', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
              <FileText size={18} />
            </div>
            <div>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700 }}>{title} Details</h3>
              <p style={{ fontSize: '0.75rem', color: '#64748b' }}>ID: #{record.id || 'N/A'}</p>
            </div>
          </div>
          <button
            onClick={onClose}
            style={{ background: 'none', border: 'none', cursor: 'pointer', color: '#94a3b8' }}
          >
            <X size={20} />
          </button>
        </div>

        <div className="modal-body" style={{ display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
          {Object.entries(record).map(([key, val]) => {
            if (key === 'id') return null;
            return (
              <div key={key} style={{ background: '#f8fafc', padding: '0.75rem', borderRadius: '8px', border: '1px solid #f1f5f9' }}>
                <span style={{ fontSize: '0.725rem', fontWeight: 700, color: '#64748b', textTransform: 'uppercase', display: 'block', marginBottom: '0.2rem' }}>
                  {key.replace(/([A-Z])/g, ' $1')}
                </span>
                <span style={{ fontSize: '0.9rem', color: '#0f172a', fontWeight: 600 }}>
                  {typeof val === 'boolean' ? (val ? 'Yes' : 'No') : (val !== null && val !== undefined ? String(val) : 'N/A')}
                </span>
              </div>
            );
          })}
        </div>

        <div className="modal-footer">
          <button className="btn btn-primary" onClick={onClose}>
            Close Preview
          </button>
        </div>
      </div>
    </div>
  );
}
