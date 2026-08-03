import React, { useState, useEffect } from 'react';
import { X, Save } from 'lucide-react';

export default function FormModal({ title, fields, initialData, onSave, onClose }) {
  const [formData, setFormData] = useState({});

  useEffect(() => {
    if (initialData) {
      setFormData(initialData);
    } else {
      const defaultState = {};
      fields.forEach((f) => {
        defaultState[f.name] = f.defaultValue !== undefined ? f.defaultValue : '';
      });
      setFormData(defaultState);
    }
  }, [initialData, fields]);

  const handleChange = (name, value) => {
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onSave(formData);
  };

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal-card" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <h3 style={{ fontSize: '1.15rem', fontWeight: 700 }}>
            {initialData ? `Update ${title}` : `Create New ${title}`}
          </h3>
          <button
            onClick={onClose}
            style={{ background: 'none', border: 'none', cursor: 'pointer', color: '#94a3b8' }}
          >
            <X size={20} />
          </button>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="modal-body" style={{ display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1rem' }}>
            {fields.map((f) => (
              <div
                key={f.name}
                className="form-group"
                style={{ gridColumn: f.fullWidth ? 'span 2' : 'span 1' }}
              >
                <label>{f.label}</label>
                {f.type === 'select' ? (
                  <select
                    className="form-control"
                    value={formData[f.name] || ''}
                    onChange={(e) => handleChange(f.name, e.target.value)}
                    required={f.required}
                  >
                    <option value="">Select {f.label}</option>
                    {f.options.map((opt) => (
                      <option key={opt} value={opt}>
                        {opt}
                      </option>
                    ))}
                  </select>
                ) : f.type === 'textarea' ? (
                  <textarea
                    className="form-control"
                    rows={3}
                    value={formData[f.name] || ''}
                    onChange={(e) => handleChange(f.name, e.target.value)}
                    required={f.required}
                  />
                ) : (
                  <input
                    type={f.type || 'text'}
                    className="form-control"
                    value={formData[f.name] || ''}
                    onChange={(e) => handleChange(f.name, e.target.value)}
                    required={f.required}
                  />
                )}
              </div>
            ))}
          </div>

          <div className="modal-footer">
            <button type="button" className="btn btn-secondary" onClick={onClose}>
              Cancel
            </button>
            <button type="submit" className="btn btn-primary">
              <Save size={16} /> {initialData ? 'Update Record' : 'Save Record'}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
