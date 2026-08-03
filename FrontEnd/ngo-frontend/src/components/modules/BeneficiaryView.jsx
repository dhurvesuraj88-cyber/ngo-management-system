import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { HeartHandshake, ShieldCheck, HeartPulse, GraduationCap, Coins, FileText, Plus, X, Save, Eye, Trash2, Users, FileCheck } from 'lucide-react';

export default function BeneficiaryView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [beneficiaries, setBeneficiaries] = useState([]);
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

  const fetchBeneficiaries = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/beneficiaries?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setBeneficiaries(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for beneficiaries", err);
    }
  };

  useEffect(() => {
    fetchBeneficiaries();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    setFormData({
      gender: 'Male',
      category: 'Education',
      status: 'Active',
      registeredDate: new Date().toISOString().slice(0, 10),
      healthInformation: 'Blood Group: O+ve; Good Health; PM-JAY Ayushman Card Verified',
      financialStatus: 'BPL Card Verified (Monthly Income < ₹5,000)',
      educationDetails: 'Class 8th (Govt Secondary School)',
      familyDetails: 'Single Mother household, 4 dependent children',
      caseHistory: 'Enrolled post community door-to-door survey intake',
      supportHistory: 'Academic Grant & Monthly Nutrition Rations'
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
      ? `http://localhost:8080/api/beneficiaries/${editRecord.id}` 
      : 'http://localhost:8080/api/beneficiaries';
    const method = isUpdating ? 'PUT' : 'POST';

    const payload = {
      ...formData,
      aadhaarMasked: formData.aadhaarNo ? `XXXX-XXXX-${formData.aadhaarNo.slice(-4)}` : (formData.aadhaarMasked || 'XXXX-XXXX-4521')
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
        fetchBeneficiaries();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchBeneficiaries();
      }
    } catch (err) {
      console.warn('Beneficiary save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchBeneficiaries();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/beneficiaries/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete beneficiary error');
    }
    setDeleteRecord(null);
    fetchBeneficiaries();
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Beneficiary Name', key: 'name', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.gender}, {row.age} yrs • {row.location}</div>
      </div>
    )},
    { header: 'Category', key: 'category', render: (val) => <span className="badge" style={{ background: '#f0fdf4', color: '#166534', fontWeight: 700 }}>{val}</span> },
    { header: 'Aadhaar & PAN Verification', key: 'aadhaarNo', render: (val, row) => (
      <div>
        <div style={{ fontSize: '0.78rem', color: '#0369a1', fontWeight: 700 }}>🪪 Aadhaar: {val || row.aadhaarMasked || 'Verified'}</div>
        {row.panNumber && <div style={{ fontSize: '0.73rem', color: '#475569' }}>💳 PAN: {row.panNumber}</div>}
      </div>
    )},
    { header: 'Education & Financial Tier', key: 'educationDetails', render: (val, row) => (
      <div>
        <div style={{ fontSize: '0.78rem', color: '#0f172a', fontWeight: 600 }}>🎓 {val || 'Schooling Enrolled'}</div>
        <div style={{ fontSize: '0.72rem', color: '#059669', fontWeight: 700 }}>💰 {row.financialStatus || 'BPL Verified'}</div>
      </div>
    )},
    { header: 'Health Info', key: 'healthInformation', render: (val) => (
      <div style={{ fontSize: '0.75rem', color: '#dc2626', fontWeight: 600 }}>
        🩺 {val || 'Good Health (Ayushman Bharat)'}
      </div>
    )},
    { header: 'Support Provided & History', key: 'supportProvided', render: (val, row) => (
      <div>
        <div style={{ fontWeight: 700, color: '#2563eb', fontSize: '0.8rem' }}>{val}</div>
        {row.supportHistory && <div style={{ fontSize: '0.72rem', color: '#64748b' }}>Past: {row.supportHistory}</div>}
      </div>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  // Metrics
  const totalBeneficiaries = beneficiaries.length;
  const activeCount = beneficiaries.filter(b => b.status === 'Active').length;
  const educationCount = beneficiaries.filter(b => b.category === 'Education').length;
  const bplVerifiedCount = beneficiaries.filter(b => b.financialStatus && b.financialStatus.includes('BPL')).length;

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #0f766e 0%, #115e59 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <HeartHandshake size={28} color="#99f6e4" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Beneficiary Profile & Case History Directory</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Family verification, Aadhaar & PAN ID, Education details, Financial status, Intake Case History & Health Information
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #0d9488', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Registered Beneficiaries</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f766e', marginTop: '0.25rem' }}>{totalBeneficiaries}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Verified Recipients</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Active Support Recipients</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#1d4ed8', marginTop: '0.25rem' }}>{activeCount}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Ongoing Relief & Grants</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #059669', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>BPL Verified Households</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>{bplVerifiedCount}</h3>
          <span style={{ fontSize: '0.75rem', color: '#059669', fontWeight: 600 }}>Below Poverty Line Tiers</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #e11d48', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Health & Medical Enrolled</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#e11d48', marginTop: '0.25rem' }}>{totalBeneficiaries}</h3>
          <span style={{ fontSize: '0.75rem', color: '#e11d48', fontWeight: 600 }}>🩺 Ayushman Bharat Covered</span>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="Beneficiary Master Directory & Verification Log"
        subtitle="Manage recipient profiles, family records, Aadhaar/PAN, education, financial status, case history & health data"
        columns={columns}
        data={beneficiaries}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Active', 'Completed', 'Onboarding']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchBeneficiaries}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT BENEFICIARY MASTER MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '720px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0f766e', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#99f6e4" />
                {editRecord ? 'Edit Beneficiary Profile' : 'Register New Beneficiary Profile'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                
                {/* 1. BASIC IDENTITY & DEMOGRAPHICS */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0f766e', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Users size={16} color="#0d9488" /> 1. Personal & Identity Verification
                  </h4>
                </div>

                <div className="form-group">
                  <label>Full Beneficiary Name</label>
                  <input className="form-control" value={formData.name || ''} onChange={(e) => setFormData({...formData, name: e.target.value})} placeholder="e.g. Aarav Mehra" required />
                </div>

                <div className="form-group">
                  <label>Age (Years)</label>
                  <input type="number" className="form-control" value={formData.age || ''} onChange={(e) => setFormData({...formData, age: parseInt(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Gender</label>
                  <select className="form-control" value={formData.gender || 'Male'} onChange={(e) => setFormData({...formData, gender: e.target.value})}>
                    <option>Male</option>
                    <option>Female</option>
                    <option>Other</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Support Domain / Category</label>
                  <select className="form-control" value={formData.category || 'Education'} onChange={(e) => setFormData({...formData, category: e.target.value})}>
                    <option>Education</option>
                    <option>Healthcare</option>
                    <option>Nutrition & Relief</option>
                    <option>Shelter & Housing</option>
                    <option>Women Empowerment</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Aadhaar UID Number</label>
                  <input className="form-control" value={formData.aadhaarNo || ''} onChange={(e) => setFormData({...formData, aadhaarNo: e.target.value})} placeholder="4582-9912-4521" required />
                </div>

                <div className="form-group">
                  <label>PAN Card Number</label>
                  <input className="form-control" value={formData.panNumber || ''} onChange={(e) => setFormData({...formData, panNumber: e.target.value})} placeholder="ABCDE1234F (Optional)" />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Location & Address</label>
                  <input className="form-control" value={formData.location || ''} onChange={(e) => setFormData({...formData, location: e.target.value})} placeholder="Village/Town, District, State" required />
                </div>

                {/* 2. FAMILY & FINANCIAL STATUS */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0f766e', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Coins size={16} color="#059669" /> 2. Family Structure & Financial Status
                  </h4>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Family Details</label>
                  <textarea className="form-control" rows={2} value={formData.familyDetails || ''} onChange={(e) => setFormData({...formData, familyDetails: e.target.value})} placeholder="Household structure, parent occupation, dependent siblings..." />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Financial Status & BPL Card Details</label>
                  <input className="form-control" value={formData.financialStatus || ''} onChange={(e) => setFormData({...formData, financialStatus: e.target.value})} placeholder="e.g. BPL Card #88920 (Monthly Household Income < ₹4,500)" />
                </div>

                {/* 3. EDUCATION & HEALTH INFORMATION */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0f766e', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <HeartPulse size={16} color="#dc2626" /> 3. Education & Health Information
                  </h4>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Education Details</label>
                  <input className="form-control" value={formData.educationDetails || ''} onChange={(e) => setFormData({...formData, educationDetails: e.target.value})} placeholder="Current school name, grade, academic status..." />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Comprehensive Health Information</label>
                  <textarea className="form-control" rows={2} value={formData.healthInformation || ''} onChange={(e) => setFormData({...formData, healthInformation: e.target.value})} placeholder="Blood group, chronic conditions, disability status, Ayushman Bharat Card info..." />
                </div>

                {/* 4. CASE HISTORY & SUPPORT TRACKING */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0f766e', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <FileText size={16} color="#2563eb" /> 4. Intake Case History & Support History
                  </h4>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Intake Case History</label>
                  <textarea className="form-control" rows={2} value={formData.caseHistory || ''} onChange={(e) => setFormData({...formData, caseHistory: e.target.value})} placeholder="Background intake story & enrolment circumstance..." />
                </div>

                <div className="form-group">
                  <label>Current Support Provided</label>
                  <input className="form-control" value={formData.supportProvided || ''} onChange={(e) => setFormData({...formData, supportProvided: e.target.value})} placeholder="e.g. Full Scholarship & Laptop Support" required />
                </div>

                <div className="form-group">
                  <label>Past Support History</label>
                  <input className="form-control" value={formData.supportHistory || ''} onChange={(e) => setFormData({...formData, supportHistory: e.target.value})} placeholder="e.g. Academic Grant FY25, Monthly Rations" />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Status</label>
                  <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Active</option>
                    <option>Completed</option>
                    <option>Onboarding</option>
                  </select>
                </div>

              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#0f766e', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Beneficiary' : 'Save Beneficiary Profile'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* 2. INSPECT DETAILS MODAL */}
      {viewRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '600px', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0f766e', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#99f6e4" /> Beneficiary Full Profile (#{viewRecord.id})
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
            <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end' }}>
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Beneficiary Profile?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete beneficiary profile for <strong>"{deleteRecord.name}"</strong> (ID #{deleteRecord.id})?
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
