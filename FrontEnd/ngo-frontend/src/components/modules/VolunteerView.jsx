import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { UserCheck, Star, Award, Download, Plus, X, Save, Eye, Trash2, ShieldCheck, Clock } from 'lucide-react';

export default function VolunteerView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [volunteers, setVolunteers] = useState([]);
  const [search, setSearch] = useState(globalSearch || '');
  const [statusFilter, setStatusFilter] = useState('All');

  useEffect(() => {
    if (globalSearch !== undefined) {
      setSearch(globalSearch);
    }
  }, [globalSearch]);

  const handleSearchChange = (val) => {
    setSearch(val);
    if (setGlobalSearch) setGlobalSearch(val);
  };

  // Modals
  const [isAddOpen, setIsAddOpen] = useState(false);
  const [editRecord, setEditRecord] = useState(null);
  const [viewRecord, setViewRecord] = useState(null);
  const [deleteRecord, setDeleteRecord] = useState(null);
  const [formData, setFormData] = useState({});

  const fetchVolunteers = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/volunteers?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setVolunteers(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for volunteers", err);
    }
  };

  useEffect(() => {
    fetchVolunteers();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    const timestamp = Date.now().toString().slice(-4);
    setFormData({
      availability: 'Weekends',
      skills: 'Teaching & Curriculum',
      hoursContributed: 40,
      performance: 'Good', // Default performance dropdown selection
      status: 'Active',
      isCertificateIssued: true,
      certificateNumber: `VOL-CERT-2026-${timestamp}`,
      certificateUrl: `https://sanwaad.org/certificates/volunteer_appreciation_${timestamp}.pdf`,
      joinedDate: new Date().toISOString().slice(0, 10)
    });
    setIsAddOpen(true);
  };

  const handleOpenEdit = (row) => {
    setEditRecord(row);
    setFormData({ ...row });
  };

  const handleSave = async (e) => {
    e.preventDefault();
    const isUpdating = !!editRecord;
    const url = isUpdating 
      ? `http://localhost:8080/api/volunteers/${editRecord.id}` 
      : 'http://localhost:8080/api/volunteers';
    const method = isUpdating ? 'PUT' : 'POST';

    const safeName = (formData.name || 'Volunteer').replaceAll(/[^a-zA-Z0-9]/g, '_');
    const payload = {
      ...formData,
      certificateUrl: formData.certificateUrl || `https://sanwaad.org/certificates/volunteer_${safeName}.pdf`
    };

    try {
      const res = await fetch(url, {
        method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
      });
      if (res.ok) {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchVolunteers();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchVolunteers();
      }
    } catch (err) {
      console.warn('Volunteer save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchVolunteers();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/volunteers/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete volunteer error');
    }
    setDeleteRecord(null);
    fetchVolunteers();
  };

  const getPerformanceBadge = (perf) => {
    switch (perf) {
      case 'Excellent':
        return <span className="badge" style={{ background: '#fef3c7', color: '#92400e', border: '1px solid #f59e0b', fontWeight: 800 }}>⭐ Excellent</span>;
      case 'Good':
        return <span className="badge" style={{ background: '#f0fdf4', color: '#166534', border: '1px solid #86efac', fontWeight: 700 }}>👍 Good</span>;
      case 'Average':
        return <span className="badge" style={{ background: '#eff6ff', color: '#1d4ed8', border: '1px solid #93c5fd', fontWeight: 700 }}>👌 Average</span>;
      case 'Poor':
        return <span className="badge" style={{ background: '#fef2f2', color: '#991b1b', border: '1px solid #fca5a5', fontWeight: 700 }}>⚠️ Poor</span>;
      default:
        return <span className="badge" style={{ background: '#f1f5f9', color: '#475569' }}>{perf || 'Good'}</span>;
    }
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Volunteer Name', key: 'name', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.email} • {row.phone}</div>
      </div>
    )},
    { header: 'Performance Rating', key: 'performance', render: (val) => getPerformanceBadge(val || 'Good') },
    { header: 'Skillset', key: 'skills', render: (val) => <span className="badge" style={{ background: '#f3e8ff', color: '#7e22ce' }}>{val}</span> },
    { header: 'Hours Logged', key: 'hoursContributed', render: (val) => <strong style={{ color: '#2563eb' }}>{val} hrs</strong> },
    { header: 'Assigned Mission', key: 'assignedProject' },
    { header: 'Volunteer Certificate', key: 'isCertificateIssued', render: (val, row) => (
      <div style={{ display: 'flex', flexDirection: 'column', gap: '0.2rem' }}>
        {row.certificateNumber && (
          <span style={{ fontSize: '0.72rem', color: '#0f766e', fontWeight: 700 }}>
            🏅 {row.certificateNumber}
          </span>
        )}
        <a
          href={row.certificateUrl || `https://sanwaad.org/certificates/volunteer_${(row.name || 'appreciation').replaceAll(/[^a-zA-Z0-9]/g, '_')}.pdf`}
          target="_blank"
          rel="noopener noreferrer"
          style={{ fontSize: '0.75rem', color: '#2563eb', fontWeight: 700, textDecoration: 'underline', display: 'inline-flex', alignItems: 'center', gap: '0.25rem' }}
        >
          <Download size={13} /> Certificate PDF
        </a>
      </div>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  // Metrics
  const totalVolunteers = volunteers.length;
  const excellentCount = volunteers.filter(v => v.performance === 'Excellent').length;
  const totalHours = volunteers.reduce((acc, v) => acc + (v.hoursContributed || 0), 0);
  const certificatesCount = volunteers.filter(v => v.isCertificateIssued || v.certificateNumber).length;

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #6b21a8 0%, #581c87 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <UserCheck size={28} color="#e9d5ff" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Volunteer Management & Service Certificates</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Volunteer performance evaluations (Excellent, Good, Average, Poor), skill tracking & downloadable service appreciation certificates
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #7e22ce', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Volunteers</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#6b21a8', marginTop: '0.25rem' }}>{totalVolunteers}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Community Contributors</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #f59e0b', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Excellent Performance Stars</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#d97706', marginTop: '0.25rem' }}>{excellentCount}</h3>
          <span style={{ fontSize: '0.75rem', color: '#d97706', fontWeight: 600 }}>⭐ High Performance Rating</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Service Hours Logged</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#1d4ed8', marginTop: '0.25rem' }}>{totalHours} hrs</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Impact Contribution</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #0f766e', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Service Certificates Issued</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f766e', marginTop: '0.25rem' }}>{certificatesCount}</h3>
          <span style={{ fontSize: '0.75rem', color: '#0f766e', fontWeight: 600 }}>🏅 Appreciation Certificates</span>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="Volunteer Directory & Performance Matrix"
        subtitle="Manage volunteer registrations, performance ratings (Excellent/Good/Average/Poor), and service certificates"
        columns={columns}
        data={volunteers}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Active', 'On Leave', 'Completed']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchVolunteers}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT VOLUNTEER MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '680px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#6b21a8', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#e9d5ff" />
                {editRecord ? 'Edit Volunteer Record' : 'Register New Volunteer'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                
                <div className="form-group">
                  <label>Full Volunteer Name</label>
                  <input className="form-control" value={formData.name || ''} onChange={(e) => setFormData({...formData, name: e.target.value})} placeholder="e.g. Ananya Gupta" required />
                </div>

                <div className="form-group">
                  <label>Email Address</label>
                  <input type="email" className="form-control" value={formData.email || ''} onChange={(e) => setFormData({...formData, email: e.target.value})} placeholder="ananya@gmail.com" required />
                </div>

                <div className="form-group">
                  <label>Phone Number</label>
                  <input className="form-control" value={formData.phone || ''} onChange={(e) => setFormData({...formData, phone: e.target.value})} placeholder="+91 9900112233" required />
                </div>

                <div className="form-group">
                  <label>Skillset Specialization</label>
                  <input className="form-control" value={formData.skills || ''} onChange={(e) => setFormData({...formData, skills: e.target.value})} placeholder="Teaching, Medical, Logistics, IT..." required />
                </div>

                <div className="form-group">
                  <label>Availability Schedule</label>
                  <select className="form-control" value={formData.availability || 'Weekends'} onChange={(e) => setFormData({...formData, availability: e.target.value})}>
                    <option>Weekends</option>
                    <option>Full-Time</option>
                    <option>Part-Time</option>
                    <option>Remote</option>
                  </select>
                </div>

                {/* REQUIRED PERFORMANCE RATING DROPDOWN */}
                <div className="form-group">
                  <label>Performance Rating (Required)</label>
                  <select className="form-control" value={formData.performance || 'Good'} onChange={(e) => setFormData({...formData, performance: e.target.value})} required>
                    <option value="Excellent">⭐ Excellent</option>
                    <option value="Good">👍 Good</option>
                    <option value="Average">👌 Average</option>
                    <option value="Poor">⚠️ Poor</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Total Service Hours Logged</label>
                  <input type="number" className="form-control" value={formData.hoursContributed || ''} onChange={(e) => setFormData({...formData, hoursContributed: parseInt(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Assigned Mission / Project</label>
                  <input className="form-control" value={formData.assignedProject || ''} onChange={(e) => setFormData({...formData, assignedProject: e.target.value})} placeholder="e.g. Shiksha Rural Education" />
                </div>

                {/* VOLUNTEER SERVICE CERTIFICATE FIELDS */}
                <div style={{ gridColumn: 'span 2', borderTop: '1px solid #e2e8f0', paddingTop: '1rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '1rem', fontWeight: 700, color: '#6b21a8', marginBottom: '0.75rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                    <Award size={18} color="#7e22ce" /> Volunteer Service Certificate Settings
                  </h4>
                </div>

                <div className="form-group">
                  <label>Certificate Serial Number</label>
                  <input className="form-control" value={formData.certificateNumber || ''} onChange={(e) => setFormData({...formData, certificateNumber: e.target.value})} placeholder="VOL-CERT-2026-XXXX" />
                </div>

                <div className="form-group">
                  <label>Downloadable Certificate PDF URL</label>
                  <input className="form-control" value={formData.certificateUrl || ''} onChange={(e) => setFormData({...formData, certificateUrl: e.target.value})} placeholder="https://sanwaad.org/certificates/volunteer_..." />
                </div>

                <div className="form-group">
                  <label>Certificate Status</label>
                  <select className="form-control" value={formData.isCertificateIssued ? 'true' : 'false'} onChange={(e) => setFormData({...formData, isCertificateIssued: e.target.value === 'true'})}>
                    <option value="true">✅ Certificate Issued & Verified</option>
                    <option value="false">⏳ Certificate Pending Generation</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Status</label>
                  <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Active</option>
                    <option>On Leave</option>
                    <option>Completed</option>
                  </select>
                </div>

              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#6b21a8', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Volunteer' : 'Save Volunteer'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* 2. INSPECT DETAILS MODAL */}
      {viewRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '550px', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#6b21a8', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#e9d5ff" /> Volunteer Profile (#{viewRecord.id})
              </h3>
              <button onClick={() => setViewRecord(null)} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>
            <div style={{ padding: '1.5rem', display: 'flex', flexDirection: 'column', gap: '0.85rem' }}>
              {Object.entries(viewRecord).map(([key, val]) => (
                <div key={key} style={{ display: 'flex', justifyContent: 'space-between', borderBottom: '1px solid #f1f5f9', paddingBottom: '0.4rem' }}>
                  <span style={{ fontSize: '0.825rem', fontWeight: 700, color: '#64748b', textTransform: 'capitalize' }}>
                    {key.replace(/([A-Z])/g, ' $1')}
                  </span>
                  <span style={{ fontSize: '0.875rem', fontWeight: 600, color: '#0f172a' }}>
                    {val !== null && val !== undefined ? String(val) : 'N/A'}
                  </span>
                </div>
              ))}
            </div>
            <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.5rem' }}>
              <a
                href={viewRecord.certificateUrl || `https://sanwaad.org/certificates/volunteer_${(viewRecord.name || 'appreciation').replaceAll(/[^a-zA-Z0-9]/g, '_')}.pdf`}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-primary"
                style={{ background: '#2563eb' }}
              >
                <Download size={16} /> Download Service Certificate PDF
              </a>
              <button className="btn btn-secondary" onClick={() => setViewRecord(null)}>Close</button>
            </div>
          </div>
        </div>
      )}

      {/* 3. DELETE CONFIRMATION MODAL */}
      {deleteRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '450px', padding: '1.75rem', textAlign: 'center' }}>
            <div style={{ width: '56px', height: '56px', background: '#fee2e2', color: '#dc2626', borderRadius: '50%', display: 'flex', alignItems: 'center', justifyContent: 'center', margin: '0 auto 1rem auto' }}>
              <Trash2 size={26} />
            </div>
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Volunteer Profile?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete volunteer profile for <strong>"{deleteRecord.name}"</strong> (ID #{deleteRecord.id})?
            </p>
            <div style={{ display: 'flex', justifyContent: 'center', gap: '1rem', marginTop: '1.5rem' }}>
              <button className="btn btn-secondary" onClick={() => setDeleteRecord(null)}>Cancel</button>
              <button className="btn" style={{ background: '#dc2626', color: '#ffffff', fontWeight: 700 }} onClick={handleConfirmDelete}>Confirm Delete</button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
