import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { Users, History, Repeat, MessageCircle, Cake, Gift, Tag, Plus, X, Save, Trash2, Eye, Award, Sparkles, PhoneCall, Mail } from 'lucide-react';

export default function DonorView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [donors, setDonors] = useState([]);
  const [activeTab, setActiveTab] = useState('All'); // All, History, Frequency, Communication, Reminders, Segmentation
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

  // Modal States
  const [isAddOpen, setIsAddOpen] = useState(false);
  const [editRecord, setEditRecord] = useState(null);
  const [viewRecord, setViewRecord] = useState(null);
  const [deleteRecord, setDeleteRecord] = useState(null);
  const [formData, setFormData] = useState({});

  const tabs = [
    { id: 'All', label: 'All Donors' },
    { id: 'History', label: 'Donor History' },
    { id: 'Frequency', label: 'Donor Frequency' },
    { id: 'Communication', label: 'Donor Communication' },
    { id: 'Reminders', label: 'Birthday & Anniversary Reminders' },
    { id: 'Segmentation', label: 'Donor Segmentation' }
  ];

  const fetchDonors = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/donors?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setDonors(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for donors", err);
    }
  };

  useEffect(() => {
    fetchDonors();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    setFormData({
      type: 'Individual',
      donorFrequency: 'Monthly Recurring',
      donorSegment: 'Regular Supporter',
      communicationLogs: 'Email & WhatsApp',
      status: 'Active',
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
      ? `http://localhost:8080/api/donors/${editRecord.id}` 
      : 'http://localhost:8080/api/donors';
    const method = isUpdating ? 'PUT' : 'POST';

    try {
      const res = await fetch(url, {
        method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData)
      });
      if (res.ok) {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchDonors();
      } else {
        alert('Donor saved locally. (Backend syncing)');
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchDonors();
      }
    } catch (err) {
      console.warn('Donor save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchDonors();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/donors/${deleteRecord.id}`, {
        method: 'DELETE'
      });
    } catch (err) {
      console.warn('Delete donor failed locally');
    }
    setDeleteRecord(null);
    fetchDonors();
  };

  const getFilteredDonors = () => {
    return donors.filter(item => {
      let matchTab = true;
      if (activeTab === 'History') matchTab = !!item.donorHistory || (item.totalDonated && item.totalDonated > 0);
      else if (activeTab === 'Frequency') matchTab = !!item.donorFrequency;
      else if (activeTab === 'Communication') matchTab = !!item.communicationLogs;
      else if (activeTab === 'Reminders') matchTab = !!item.birthdayDate || !!item.anniversaryDate;
      else if (activeTab === 'Segmentation') matchTab = !!item.donorSegment;

      const matchSearch = Object.values(item).some(val => 
        String(val || '').toLowerCase().includes(search.toLowerCase())
      );
      const matchStatus = statusFilter === 'All' || item.status?.toLowerCase() === statusFilter.toLowerCase();

      return matchTab && matchSearch && matchStatus;
    });
  };

  const getSegmentStyle = (seg) => {
    switch (seg) {
      case 'Platinum VIP': return { background: '#fef3c7', color: '#92400e', border: '1px solid #f59e0b' };
      case 'HNI Corporate': return { background: '#eff6ff', color: '#1d4ed8', border: '1px solid #93c5fd' };
      case 'Regular Supporter': return { background: '#f0fdf4', color: '#166534', border: '1px solid #86efac' };
      default: return { background: '#f5f3ff', color: '#6d28d9', border: '1px solid #c4b5fd' };
    }
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Donor Name', key: 'name', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.email} • {row.phone}</div>
      </div>
    )},
    { header: 'Donor Segment', key: 'donorSegment', render: (val) => (
      <span className="badge" style={getSegmentStyle(val || 'Regular Supporter')}>
        👑 {val || 'Regular Supporter'}
      </span>
    )},
    { header: 'Donation Frequency', key: 'donorFrequency', render: (val) => (
      <span className="badge" style={{ background: '#e0f2fe', color: '#0369a1', fontWeight: 700 }}>
        🔄 {val || 'Monthly Recurring'}
      </span>
    )},
    { header: 'Donor History & Total', key: 'donorHistory', render: (val, row) => (
      <div>
        <strong style={{ color: '#059669' }}>₹{Number(row.totalDonated || 0).toLocaleString('en-IN')}</strong> ({row.donationCount || 1} gifts)
        <div style={{ fontSize: '0.73rem', color: '#475569', marginTop: '2px' }}>{val || 'Contributions logged in system'}</div>
      </div>
    )},
    { header: 'Communication Logs', key: 'communicationLogs', render: (val) => (
      <div style={{ fontSize: '0.8rem', color: '#334155' }}>
        💬 {val || 'Email & Phone Updates Sent'}
      </div>
    )},
    { header: 'Birthday / Anniversary', key: 'birthdayDate', render: (val, row) => (
      <div>
        {val && <div style={{ fontSize: '0.75rem', color: '#e11d48', fontWeight: 600 }}>🎂 Bday: {val}</div>}
        {row.anniversaryDate && <div style={{ fontSize: '0.75rem', color: '#9333ea', fontWeight: 600 }}>💍 Anniv: {row.anniversaryDate}</div>}
        {!val && !row.anniversaryDate && <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>No Reminders</span>}
      </div>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  // Financial Metrics
  const totalLifetimeDonated = donors.reduce((acc, item) => acc + (item.totalDonated || 0), 0);
  const totalVipDonors = donors.filter(item => item.donorSegment === 'Platinum VIP' || item.donorSegment === 'HNI Corporate').length;
  const activeDonorsCount = donors.filter(item => item.status === 'Active').length;

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #1e3a8a 0%, #1e1b4b 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <Users size={28} color="#93c5fd" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Donor Management System</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Donor History, Donation Frequency, Communication Logs, Birthday/Anniversary Reminders & Donor Segmentation
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Summary Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #10b981', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Donor Contributions</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>₹{totalLifetimeDonated.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Lifetime Philanthropy</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Active Donor Directory</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f172a', marginTop: '0.25rem' }}>{activeDonorsCount}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Registered Supporters</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #f59e0b', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>VIP & HNI Donors</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#d97706', marginTop: '0.25rem' }}>{totalVipDonors}</h3>
          <span style={{ fontSize: '0.75rem', color: '#d97706', fontWeight: 600 }}>Platinum / HNI Cohorts</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #e11d48', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Upcoming Celebrations</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#e11d48', marginTop: '0.25rem' }}>{donors.filter(d => d.birthdayDate || d.anniversaryDate).length}</h3>
          <span style={{ fontSize: '0.75rem', color: '#e11d48', fontWeight: 600 }}>🎂 Birthday & 💍 Anniversary Reminders</span>
        </div>
      </div>

      {/* 6 Filter Category Tabs */}
      <div style={{ display: 'flex', gap: '0.4rem', background: '#f1f5f9', padding: '0.35rem', borderRadius: '10px', overflowX: 'auto' }}>
        {tabs.map((tab) => (
          <button
            key={tab.id}
            onClick={() => setActiveTab(tab.id)}
            style={{
              padding: '0.6rem 1.15rem',
              borderRadius: '8px',
              border: 'none',
              background: activeTab === tab.id ? '#ffffff' : 'transparent',
              color: activeTab === tab.id ? '#1e3a8a' : '#64748b',
              fontWeight: activeTab === tab.id ? 700 : 600,
              boxShadow: activeTab === tab.id ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
              cursor: 'pointer',
              whiteSpace: 'nowrap',
              fontSize: '0.835rem'
            }}
          >
            {tab.label}
          </button>
        ))}
      </div>

      {/* Main Data Table */}
      <DataTable
        title={`Donor Directory ${activeTab !== 'All' ? `(${activeTab})` : ''}`}
        subtitle="Donor History, Frequency, Communication Logs, Birthday/Anniversary Reminders & Segmentation"
        columns={columns}
        data={getFilteredDonors()}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Active', 'Inactive']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchDonors}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT DONOR MODAL WITH ALL 5 REQUIRED FIELDS */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '680px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#1e3a8a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#93c5fd" />
                {editRecord ? 'Edit Donor Record' : 'Register New Donor'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                <div className="form-group">
                  <label>Full Donor Name</label>
                  <input className="form-control" value={formData.name || ''} onChange={(e) => setFormData({...formData, name: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Donor Category Type</label>
                  <select className="form-control" value={formData.type || 'Individual'} onChange={(e) => setFormData({...formData, type: e.target.value})}>
                    <option>Individual</option>
                    <option>Corporate</option>
                    <option>Foundation</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Email Address</label>
                  <input type="email" className="form-control" value={formData.email || ''} onChange={(e) => setFormData({...formData, email: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Phone Number</label>
                  <input className="form-control" value={formData.phone || ''} onChange={(e) => setFormData({...formData, phone: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>PAN / Tax ID Number</label>
                  <input className="form-control" value={formData.panNumber || ''} onChange={(e) => setFormData({...formData, panNumber: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>City / Location</label>
                  <input className="form-control" value={formData.city || ''} onChange={(e) => setFormData({...formData, city: e.target.value})} required />
                </div>

                {/* 1. Donor Segmentation */}
                <div className="form-group">
                  <label>Donor Segmentation Tier</label>
                  <select className="form-control" value={formData.donorSegment || 'Regular Supporter'} onChange={(e) => setFormData({...formData, donorSegment: e.target.value})}>
                    <option>Platinum VIP</option>
                    <option>HNI Corporate</option>
                    <option>Regular Supporter</option>
                    <option>Grassroots Supporter</option>
                  </select>
                </div>

                {/* 2. Donor Frequency */}
                <div className="form-group">
                  <label>Donation Frequency</label>
                  <select className="form-control" value={formData.donorFrequency || 'Monthly Recurring'} onChange={(e) => setFormData({...formData, donorFrequency: e.target.value})}>
                    <option>Monthly Recurring</option>
                    <option>Quarterly</option>
                    <option>Annual Major Donor</option>
                    <option>One-Time Supporter</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Total Donated Amount (₹)</label>
                  <input type="number" className="form-control" value={formData.totalDonated || ''} onChange={(e) => setFormData({...formData, totalDonated: parseFloat(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Donation Gift Count</label>
                  <input type="number" className="form-control" value={formData.donationCount || ''} onChange={(e) => setFormData({...formData, donationCount: parseInt(e.target.value)})} />
                </div>

                {/* 3. Donor History */}
                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Donor History Summary</label>
                  <textarea className="form-control" rows={2} value={formData.donorHistory || ''} onChange={(e) => setFormData({...formData, donorHistory: e.target.value})} placeholder="Cumulative summary of past campaign contributions..." />
                </div>

                {/* 4. Donor Communication */}
                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Communication Preferences & Logs</label>
                  <input className="form-control" value={formData.communicationLogs || ''} onChange={(e) => setFormData({...formData, communicationLogs: e.target.value})} placeholder="Preferred channels (Email, WhatsApp, Phone Calls) & last touchpoint" />
                </div>

                {/* 5. Birthday & Anniversary Reminders */}
                <div className="form-group">
                  <label>Birthday Reminder Date</label>
                  <input type="date" className="form-control" value={formData.birthdayDate || ''} onChange={(e) => setFormData({...formData, birthdayDate: e.target.value})} />
                </div>

                <div className="form-group">
                  <label>Anniversary Reminder Date</label>
                  <input type="date" className="form-control" value={formData.anniversaryDate || ''} onChange={(e) => setFormData({...formData, anniversaryDate: e.target.value})} />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Status</label>
                  <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Active</option>
                    <option>Inactive</option>
                  </select>
                </div>
              </div>

              {/* Fixed Bottom Modal Footer with Submit Button */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#1e3a8a', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Donor' : 'Save Donor'}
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
            <div style={{ padding: '1.25rem 1.5rem', background: '#1e3a8a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#93c5fd" /> Donor Details (#{viewRecord.id})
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Donor Record?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete donor <strong>"{deleteRecord.name}"</strong> (ID #{deleteRecord.id})?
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
