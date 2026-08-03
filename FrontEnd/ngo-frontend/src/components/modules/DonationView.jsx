import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { DollarSign, FileText, Download, UserX, Repeat, ShieldCheck, Plus, X, Save, Eye, Trash2, CheckCircle2, Lock } from 'lucide-react';

export default function DonationView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [donations, setDonations] = useState([]);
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

  const fetchDonations = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/donations?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setDonations(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for donations", err);
    }
  };

  useEffect(() => {
    fetchDonations();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    const timestamp = Date.now().toString().slice(-4);
    setFormData({
      receiptNo: `RCP-2026-${timestamp}`,
      isAnonymous: false,
      donationType: 'One-Time Donation',
      paymentMethod: 'NetBanking',
      is80GRequested: true,
      isCertificateIssued: true,
      certificateNumber: `CERT-80G-2026-${timestamp}`,
      certificateUrl: `https://sanwaad.org/certificates/80G_RCP-2026-${timestamp}.pdf`,
      status: 'Completed',
      donationDate: new Date().toISOString().slice(0, 10)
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
      ? `http://localhost:8080/api/donations/${editRecord.id}` 
      : 'http://localhost:8080/api/donations';
    const method = isUpdating ? 'PUT' : 'POST';

    // Auto-mask anonymous donor name if selected
    const payload = {
      ...formData,
      donorName: formData.isAnonymous ? 'Anonymous Supporter' : formData.donorName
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
        fetchDonors();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchDonations();
      }
    } catch (err) {
      console.warn('Donation save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchDonations();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/donations/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete donation error');
    }
    setDeleteRecord(null);
    fetchDonations();
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Receipt No.', key: 'receiptNo', render: (val) => <strong style={{ color: '#2563eb' }}>{val}</strong> },
    { header: 'Donor Name', key: 'donorName', render: (val, row) => (
      <div>
        <div style={{ fontWeight: 700, color: row.isAnonymous ? '#6b21a8' : '#0f172a', display: 'flex', alignItems: 'center', gap: '0.35rem' }}>
          {row.isAnonymous && <span className="badge" style={{ background: '#f3e8ff', color: '#7e22ce', padding: '0.15rem 0.4rem', fontSize: '0.7rem' }}>🔒 Anonymous</span>}
          {row.isAnonymous ? 'Anonymous Supporter' : val}
        </div>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.isAnonymous ? 'Hidden Email' : (row.donorEmail || 'N/A')}</div>
      </div>
    )},
    { header: 'Amount', key: 'amount', render: (val) => <strong style={{ color: '#059669', fontSize: '0.95rem' }}>₹{(val || 0).toLocaleString('en-IN')}</strong> },
    { header: 'Donation Type / Recurring', key: 'donationType', render: (val) => (
      <span className="badge" style={{ background: val?.includes('Recurring') ? '#e0f2fe' : '#f1f5f9', color: val?.includes('Recurring') ? '#0369a1' : '#475569', fontWeight: 700 }}>
        🔄 {val || 'One-Time Donation'}
      </span>
    )},
    { header: '80G Donation Certificate', key: 'isCertificateIssued', render: (val, row) => (
      <div style={{ display: 'flex', flexDirection: 'column', gap: '0.2rem' }}>
        {row.certificateNumber && (
          <span style={{ fontSize: '0.72rem', color: '#166534', fontWeight: 700 }}>
            📜 {row.certificateNumber}
          </span>
        )}
        <a
          href={row.certificateUrl || `https://sanwaad.org/certificates/80G_${row.receiptNo}.pdf`}
          target="_blank"
          rel="noopener noreferrer"
          style={{ fontSize: '0.75rem', color: '#2563eb', fontWeight: 700, textDecoration: 'underline', display: 'inline-flex', alignItems: 'center', gap: '0.25rem' }}
        >
          <Download size={13} /> Download Certificate PDF
        </a>
      </div>
    )},
    { header: 'Method', key: 'paymentMethod' },
    { header: 'Date', key: 'donationDate' },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'completed').toLowerCase()}`}>{val}</span> }
  ];

  // Metrics
  const totalAmount = donations.reduce((acc, d) => acc + (d.amount || 0), 0);
  const totalCertificates = donations.filter(d => d.isCertificateIssued || d.is80GRequested).length;
  const anonymousCount = donations.filter(d => d.isAnonymous).length;
  const recurringCount = donations.filter(d => d.donationType && d.donationType.includes('Recurring')).length;

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #065f46 0%, #064e3b 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <DollarSign size={28} color="#a7f3d0" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Donation & 80G Certificate Portal</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Track online/offline gifts, issue 80G tax exemption certificates, log anonymous contributions & recurring subscriptions
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #10b981', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Donations Raised</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>₹{totalAmount.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Processed Transactions</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>80G Certificates Issued</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#1d4ed8', marginTop: '0.25rem' }}>{totalCertificates}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Tax Exemption Receipts</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #8b5cf6', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Anonymous Contributions</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#7c3aed', marginTop: '0.25rem' }}>{anonymousCount}</h3>
          <span style={{ fontSize: '0.75rem', color: '#7c3aed', fontWeight: 600 }}>🔒 Confidential Donors</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #0284c7', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Recurring Subscriptions</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0369a1', marginTop: '0.25rem' }}>{recurringCount}</h3>
          <span style={{ fontSize: '0.75rem', color: '#0369a1', fontWeight: 600 }}>🔄 Monthly/Quarterly Gifts</span>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="Donation Receipts & Certificate Log"
        subtitle="Manage receipts, download 80G tax certificates, and log recurring/anonymous gifts"
        columns={columns}
        data={donations}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Completed', 'Pending', 'Failed']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchDonations}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT DONATION MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '680px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#065f46', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#a7f3d0" />
                {editRecord ? 'Edit Donation & Certificate' : 'Record New Donation'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                
                <div className="form-group">
                  <label>Receipt Number</label>
                  <input className="form-control" value={formData.receiptNo || ''} onChange={(e) => setFormData({...formData, receiptNo: e.target.value})} required />
                </div>

                {/* ANONYMOUS DONATION FIELD */}
                <div className="form-group">
                  <label>Donor Identity Privacy (Anonymous)</label>
                  <select 
                    className="form-control" 
                    value={formData.isAnonymous ? 'true' : 'false'} 
                    onChange={(e) => {
                      const isAnon = e.target.value === 'true';
                      setFormData({
                        ...formData, 
                        isAnonymous: isAnon,
                        donorName: isAnon ? 'Anonymous Supporter' : (formData.donorName === 'Anonymous Supporter' ? '' : formData.donorName)
                      });
                    }}
                  >
                    <option value="false">Standard Public Donor</option>
                    <option value="true">🔒 Anonymous Donor (Keep Confidential)</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Donor Name</label>
                  <input 
                    className="form-control" 
                    value={formData.isAnonymous ? 'Anonymous Supporter' : (formData.donorName || '')} 
                    onChange={(e) => setFormData({...formData, donorName: e.target.value})} 
                    disabled={formData.isAnonymous}
                    required={!formData.isAnonymous}
                    placeholder={formData.isAnonymous ? 'Anonymous Supporter' : 'Enter donor full name'} 
                  />
                </div>

                <div className="form-group">
                  <label>Donor Email</label>
                  <input type="email" className="form-control" value={formData.donorEmail || ''} onChange={(e) => setFormData({...formData, donorEmail: e.target.value})} placeholder="email@domain.com" />
                </div>

                {/* RECURRING DONATION DROPDOWN FIELD */}
                <div className="form-group">
                  <label>Donation Frequency / Type</label>
                  <select className="form-control" value={formData.donationType || 'One-Time Donation'} onChange={(e) => setFormData({...formData, donationType: e.target.value})}>
                    <option>One-Time Donation</option>
                    <option>Monthly Recurring</option>
                    <option>Quarterly Recurring</option>
                    <option>Annual Recurring</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Donation Amount (₹)</label>
                  <input type="number" step="0.01" className="form-control" value={formData.amount || ''} onChange={(e) => setFormData({...formData, amount: parseFloat(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Payment Method</label>
                  <select className="form-control" value={formData.paymentMethod || 'NetBanking'} onChange={(e) => setFormData({...formData, paymentMethod: e.target.value})}>
                    <option>UPI</option>
                    <option>NetBanking</option>
                    <option>Credit/Debit Card</option>
                    <option>Cash</option>
                    <option>Cheque</option>
                    <option>Bank Wire Transfer</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Campaign / Cause Allocated</label>
                  <input className="form-control" value={formData.campaignName || ''} onChange={(e) => setFormData({...formData, campaignName: e.target.value})} placeholder="e.g. Shiksha Rural Education Mission" />
                </div>

                <div className="form-group">
                  <label>Donation Date</label>
                  <input type="date" className="form-control" value={formData.donationDate || ''} onChange={(e) => setFormData({...formData, donationDate: e.target.value})} required />
                </div>

                {/* DONATION CERTIFICATE FIELDS */}
                <div style={{ gridColumn: 'span 2', borderTop: '1px solid #e2e8f0', paddingTop: '1rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '1rem', fontWeight: 700, color: '#065f46', marginBottom: '0.75rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                    <ShieldCheck size={18} color="#059669" /> 80G Tax Exemption Certificate Settings
                  </h4>
                </div>

                <div className="form-group">
                  <label>80G Certificate Number</label>
                  <input className="form-control" value={formData.certificateNumber || ''} onChange={(e) => setFormData({...formData, certificateNumber: e.target.value})} placeholder="CERT-80G-2026-XXXX" />
                </div>

                <div className="form-group">
                  <label>Downloadable Certificate PDF URL</label>
                  <input className="form-control" value={formData.certificateUrl || ''} onChange={(e) => setFormData({...formData, certificateUrl: e.target.value})} placeholder="https://sanwaad.org/certificates/80G_..." />
                </div>

                <div className="form-group">
                  <label>80G Certificate Status</label>
                  <select className="form-control" value={formData.isCertificateIssued ? 'true' : 'false'} onChange={(e) => setFormData({...formData, isCertificateIssued: e.target.value === 'true', is80GRequested: e.target.value === 'true'})}>
                    <option value="true">✅ Certificate Issued & Sent</option>
                    <option value="false">⏳ Certificate Pending / Not Issued</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Transaction Status</label>
                  <select className="form-control" value={formData.status || 'Completed'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Completed</option>
                    <option>Pending</option>
                    <option>Failed</option>
                  </select>
                </div>

              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#065f46', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Donation' : 'Save Donation & Certificate'}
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
            <div style={{ padding: '1.25rem 1.5rem', background: '#065f46', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#a7f3d0" /> Donation Receipt (#{viewRecord.receiptNo})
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
                href={viewRecord.certificateUrl || `https://sanwaad.org/certificates/80G_${viewRecord.receiptNo}.pdf`}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-primary"
                style={{ background: '#2563eb' }}
              >
                <Download size={16} /> Download 80G Certificate PDF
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Donation Receipt?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete receipt <strong>"{deleteRecord.receiptNo}"</strong> (ID #{deleteRecord.id})?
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
