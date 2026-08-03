import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { Target, QrCode, Share2, FileBarChart, Plus, X, Save, Eye, Trash2, Download, ExternalLink, Award, Users, CheckCircle2 } from 'lucide-react';

export default function CampaignView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [campaigns, setCampaigns] = useState([]);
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
  const [qrModalRecord, setQrModalRecord] = useState(null);
  const [formData, setFormData] = useState({});

  const fetchCampaigns = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/campaigns?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setCampaigns(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for campaigns", err);
    }
  };

  useEffect(() => {
    fetchCampaigns();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    setFormData({
      category: 'Education',
      targetAmount: 1000000.0,
      raisedAmount: 0.0,
      donorCount: 0,
      status: 'Active',
      upiId: 'sanwaad@sbi',
      qrCodeUrl: 'https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=upi://pay?pa=sanwaad@sbi&pn=SANWAAD_FOUNDATION',
      socialShareLinks: '#SanwaadFoundation #EducateIndia',
      campaignReportSummary: 'Campaign launched for transparent community fundraising.',
      impactReportUrl: 'https://sanwaad.org/reports/impact_summary.pdf',
      startDate: new Date().toISOString().slice(0, 10),
      endDate: new Date(Date.now() + 180 * 24 * 60 * 60 * 1000).toISOString().slice(0, 10)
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
      ? `http://localhost:8080/api/campaigns/${editRecord.id}` 
      : 'http://localhost:8080/api/campaigns';
    const method = isUpdating ? 'PUT' : 'POST';

    const pct = Math.min(100, Math.round(((formData.raisedAmount || 0) / (formData.targetAmount || 1)) * 100));
    const payload = {
      ...formData,
      goalStatus: `${pct}% Target Achieved`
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
        fetchCampaigns();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchCampaigns();
      }
    } catch (err) {
      console.warn('Campaign save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchCampaigns();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/campaigns/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete campaign error');
    }
    setDeleteRecord(null);
    fetchCampaigns();
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Campaign Title', key: 'title', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.category}</div>
      </div>
    )},
    { header: 'Goal Tracking Progress', key: 'targetAmount', render: (val, row) => {
      const raised = row.raisedAmount || 0;
      const pct = Math.min(100, Math.round((raised / (val || 1)) * 100));
      return (
        <div style={{ minWidth: '150px' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.75rem', fontWeight: 700, marginBottom: '3px' }}>
            <span style={{ color: '#059669' }}>₹{raised.toLocaleString('en-IN')}</span>
            <span style={{ color: '#2563eb' }}>{pct}% Goal</span>
          </div>
          <div style={{ height: 7, background: '#e2e8f0', borderRadius: 9999, overflow: 'hidden' }}>
            <div style={{ width: `${pct}%`, height: '100%', background: pct >= 100 ? '#10b981' : 'linear-gradient(90deg, #2563eb, #3b82f6)' }}></div>
          </div>
          <div style={{ fontSize: '0.7rem', color: '#64748b', marginTop: '3px' }}>Target: ₹{(val || 0).toLocaleString('en-IN')}</div>
        </div>
      );
    }},
    { header: 'Donation Progress & Donors', key: 'donorCount', render: (val, row) => (
      <div style={{ fontSize: '0.8rem', color: '#334155' }}>
        <strong>👥 {val || 0} Donors</strong>
        <div style={{ fontSize: '0.72rem', color: '#64748b' }}>
          Avg: ₹{row.donorCount ? Math.round((row.raisedAmount || 0) / row.donorCount).toLocaleString('en-IN') : 0} / gift
        </div>
      </div>
    )},
    { header: 'QR Payment', key: 'upiId', render: (val, row) => (
      <button
        type="button"
        onClick={() => setQrModalRecord(row)}
        className="btn btn-secondary"
        style={{ padding: '0.35rem 0.65rem', fontSize: '0.75rem', display: 'inline-flex', alignItems: 'center', gap: '0.35rem', fontWeight: 700, color: '#1d4ed8', border: '1px solid #bfdbfe', background: '#eff6ff' }}
      >
        <QrCode size={14} /> Scan QR
      </button>
    )},
    { header: 'Social Sharing', key: 'socialShareLinks', render: (val) => (
      <span className="badge" style={{ background: '#f0fdf4', color: '#166534', border: '1px solid #bbf7d0', fontSize: '0.72rem' }}>
        <Share2 size={12} style={{ marginRight: '3px' }} /> {val || '#SanwaadCause'}
      </span>
    )},
    { header: 'Campaign Report', key: 'impactReportUrl', render: (val) => (
      <a
        href={val || 'https://sanwaad.org/reports/impact_summary.pdf'}
        target="_blank"
        rel="noopener noreferrer"
        style={{ fontSize: '0.75rem', color: '#2563eb', fontWeight: 700, textDecoration: 'underline', display: 'inline-flex', alignItems: 'center', gap: '0.25rem' }}
      >
        <Download size={13} /> Impact Report PDF
      </a>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  // Metrics
  const totalTarget = campaigns.reduce((acc, c) => acc + (c.targetAmount || 0), 0);
  const totalRaised = campaigns.reduce((acc, c) => acc + (c.raisedAmount || 0), 0);
  const totalDonors = campaigns.reduce((acc, c) => acc + (c.donorCount || 0), 0);

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #1e3a8a 0%, #312e81 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <Target size={28} color="#93c5fd" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Fundraising Campaigns & Goal Tracking</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Goal tracking, live donation progress, UPI payment QR codes, social media viral sharing & campaign impact reports
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Campaign Target</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#1d4ed8', marginTop: '0.25rem' }}>₹{totalTarget.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Fundraising Goals</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #10b981', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Funds Raised</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>₹{totalRaised.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#059669', fontWeight: 600 }}>{Math.round((totalRaised / (totalTarget || 1)) * 100)}% Overall Progress</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #f59e0b', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Campaign Donors</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#d97706', marginTop: '0.25rem' }}>{totalDonors}</h3>
          <span style={{ fontSize: '0.75rem', color: '#d97706', fontWeight: 600 }}>👥 Community Supporters</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #8b5cf6', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>QR Code Payment Ready</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#7c3aed', marginTop: '0.25rem' }}>{campaigns.length}</h3>
          <span style={{ fontSize: '0.75rem', color: '#7c3aed', fontWeight: 600 }}>📱 Instant UPI QR Gateway</span>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="Fundraising Drives & Campaign Directory"
        subtitle="Manage cause goals, donation progress, UPI QR codes, social hashtags, and impact audit reports"
        columns={columns}
        data={campaigns}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Active', 'Completed', 'Draft']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchCampaigns}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT CAMPAIGN MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '680px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#1e3a8a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#93c5fd" />
                {editRecord ? 'Edit Campaign Details' : 'Launch New Campaign'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                
                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Campaign Title</label>
                  <input className="form-control" value={formData.title || ''} onChange={(e) => setFormData({...formData, title: e.target.value})} placeholder="e.g. Shiksha Rural Education Mission" required />
                </div>

                <div className="form-group">
                  <label>Category</label>
                  <select className="form-control" value={formData.category || 'Education'} onChange={(e) => setFormData({...formData, category: e.target.value})}>
                    <option>Education</option>
                    <option>Healthcare</option>
                    <option>Disaster Relief</option>
                    <option>Rural Dev</option>
                    <option>Environment</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Status</label>
                  <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Active</option>
                    <option>Completed</option>
                    <option>Draft</option>
                  </select>
                </div>

                {/* GOAL TRACKING & DONATION PROGRESS FIELDS */}
                <div className="form-group">
                  <label>Target Goal Amount (₹)</label>
                  <input type="number" className="form-control" value={formData.targetAmount || ''} onChange={(e) => setFormData({...formData, targetAmount: parseFloat(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Raised So Far (₹)</label>
                  <input type="number" className="form-control" value={formData.raisedAmount || ''} onChange={(e) => setFormData({...formData, raisedAmount: parseFloat(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Total Donor Count</label>
                  <input type="number" className="form-control" value={formData.donorCount || ''} onChange={(e) => setFormData({...formData, donorCount: parseInt(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Campaign Start Date</label>
                  <input type="date" className="form-control" value={formData.startDate || ''} onChange={(e) => setFormData({...formData, startDate: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Campaign End Date</label>
                  <input type="date" className="form-control" value={formData.endDate || ''} onChange={(e) => setFormData({...formData, endDate: e.target.value})} required />
                </div>

                {/* QR CODE PAYMENT FIELDS */}
                <div style={{ gridColumn: 'span 2', borderTop: '1px solid #e2e8f0', paddingTop: '1rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '1rem', fontWeight: 700, color: '#1e3a8a', marginBottom: '0.75rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                    <QrCode size={18} color="#2563eb" /> QR Code Payment Settings
                  </h4>
                </div>

                <div className="form-group">
                  <label>UPI ID for Payment Gateway</label>
                  <input className="form-control" value={formData.upiId || ''} onChange={(e) => setFormData({...formData, upiId: e.target.value})} placeholder="sanwaad@sbi" />
                </div>

                <div className="form-group">
                  <label>Payment QR Code Image URL</label>
                  <input className="form-control" value={formData.qrCodeUrl || ''} onChange={(e) => setFormData({...formData, qrCodeUrl: e.target.value})} placeholder="https://api.qrserver.com/v1/..." />
                </div>

                {/* SOCIAL MEDIA SHARING & CAMPAIGN REPORTS */}
                <div style={{ gridColumn: 'span 2', borderTop: '1px solid #e2e8f0', paddingTop: '1rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '1rem', fontWeight: 700, color: '#166534', marginBottom: '0.75rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                    <Share2 size={18} color="#059669" /> Social Media Sharing & Impact Reports
                  </h4>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Social Media Share Hashtags & Links</label>
                  <input className="form-control" value={formData.socialShareLinks || ''} onChange={(e) => setFormData({...formData, socialShareLinks: e.target.value})} placeholder="#EducateRuralIndia #SanwaadFoundation" />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Campaign Impact Report Summary</label>
                  <textarea className="form-control" rows={2} value={formData.campaignReportSummary || ''} onChange={(e) => setFormData({...formData, campaignReportSummary: e.target.value})} placeholder="Summary of campaign impact achievements..." />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Downloadable Impact Audit Report PDF URL</label>
                  <input className="form-control" value={formData.impactReportUrl || ''} onChange={(e) => setFormData({...formData, impactReportUrl: e.target.value})} placeholder="https://sanwaad.org/reports/impact_summary.pdf" />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Campaign Banner Image URL</label>
                  <input className="form-control" value={formData.image || ''} onChange={(e) => setFormData({...formData, image: e.target.value})} placeholder="https://images.unsplash.com/..." />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Detailed Description</label>
                  <textarea className="form-control" rows={3} value={formData.description || ''} onChange={(e) => setFormData({...formData, description: e.target.value})} placeholder="Campaign cause details..." />
                </div>

              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#1e3a8a', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Campaign' : 'Save Campaign'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* 2. QR CODE PAYMENT PREVIEW MODAL */}
      {qrModalRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '420px', padding: '1.75rem', textAlign: 'center' }}>
            <div style={{ padding: '0.5rem', background: '#f8fafc', borderRadius: '12px', display: 'inline-block', border: '1px solid #e2e8f0' }}>
              <img
                src={qrModalRecord.qrCodeUrl || `https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=upi://pay?pa=${qrModalRecord.upiId || 'sanwaad@sbi'}&pn=${encodeURIComponent(qrModalRecord.title)}`}
                alt="UPI QR Payment"
                style={{ width: '220px', height: '220px', display: 'block', margin: '0 auto' }}
              />
            </div>
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a', marginTop: '1rem' }}>Instant UPI QR Payment</h3>
            <p style={{ fontSize: '0.85rem', color: '#475569', marginTop: '0.25rem' }}>
              Scan using PhonePe, Google Pay, Paytm or BHIM UPI
            </p>
            <div style={{ background: '#eff6ff', color: '#1d4ed8', padding: '0.5rem 1rem', borderRadius: '8px', fontWeight: 700, fontSize: '0.9rem', marginTop: '0.75rem' }}>
              UPI ID: {qrModalRecord.upiId || 'sanwaad@sbi'}
            </div>
            <div style={{ display: 'flex', justifyContent: 'center', gap: '0.75rem', marginTop: '1.25rem' }}>
              <button className="btn btn-secondary" onClick={() => setQrModalRecord(null)}>Close</button>
              <a href={`upi://pay?pa=${qrModalRecord.upiId || 'sanwaad@sbi'}&pn=${encodeURIComponent(qrModalRecord.title)}`} className="btn btn-primary" style={{ background: '#2563eb' }}>
                Open Payment App
              </a>
            </div>
          </div>
        </div>
      )}

      {/* 3. INSPECT DETAILS MODAL */}
      {viewRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '580px', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#1e3a8a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#93c5fd" /> Campaign Details (#{viewRecord.id})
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
                href={viewRecord.impactReportUrl || 'https://sanwaad.org/reports/impact_summary.pdf'}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-primary"
                style={{ background: '#2563eb' }}
              >
                <Download size={16} /> Download Impact Audit PDF
              </a>
              <button className="btn btn-secondary" onClick={() => setViewRecord(null)}>Close</button>
            </div>
          </div>
        </div>
      )}

      {/* 4. DELETE CONFIRMATION MODAL */}
      {deleteRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '450px', padding: '1.75rem', textAlign: 'center' }}>
            <div style={{ width: '56px', height: '56px', background: '#fee2e2', color: '#dc2626', borderRadius: '50%', display: 'flex', alignItems: 'center', justifyContent: 'center', margin: '0 auto 1rem auto' }}>
              <Trash2 size={26} />
            </div>
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Campaign Record?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete campaign <strong>"{deleteRecord.title}"</strong> (ID #{deleteRecord.id})?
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
