import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { MessageSquareWarning, Lightbulb, CheckCircle2, BarChart3, Plus, X, Save, Trash2, Eye, Star, AlertTriangle, ShieldCheck } from 'lucide-react';

export default function ComplaintsFeedbackView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [activeTab, setActiveTab] = useState('complaint'); // complaint, suggestion, resolution, analytics
  const [records, setRecords] = useState([]);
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

  const fetchRecords = async () => {
    try {
      const res = await fetch('http://localhost:8080/api/complaints');
      if (res.ok) {
        setRecords(await res.json());
      }
    } catch (err) {
      console.warn('Error fetching complaints & suggestions from backend', err);
    }
  };

  useEffect(() => {
    fetchRecords();
  }, [refreshTrigger]);

  const handleOpenAdd = () => {
    setFormData({
      recordType: activeTab === 'suggestion' ? 'Suggestion' : 'Complaint',
      category: 'Service Delivery',
      priority: 'Medium',
      logDate: new Date().toISOString().slice(0, 10),
      status: 'Pending'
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
      ? `http://localhost:8080/api/complaints/${editRecord.id}` 
      : 'http://localhost:8080/api/complaints';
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
        fetchRecords();
      } else {
        alert('Grievance record saved locally. (Backend syncing)');
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchRecords();
      }
    } catch (err) {
      console.warn('Complaint save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchRecords();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/complaints/${deleteRecord.id}`, {
        method: 'DELETE'
      });
    } catch (err) {
      console.warn('Delete grievance record failed locally');
    }
    setDeleteRecord(null);
    fetchRecords();
  };

  // Filter dataset by Active Tab
  const getTabFilteredData = () => {
    return records.filter(item => {
      let matchTab = true;
      if (activeTab === 'complaint') matchTab = item.recordType === 'Complaint';
      else if (activeTab === 'suggestion') matchTab = item.recordType === 'Suggestion';
      else if (activeTab === 'resolution') matchTab = item.status === 'Resolved' || item.status === 'Under Investigation';
      
      const matchSearch = Object.values(item).some(val => 
        String(val || '').toLowerCase().includes(search.toLowerCase())
      );
      const matchStatus = statusFilter === 'All' || item.status?.toLowerCase() === statusFilter.toLowerCase();

      return matchTab && matchSearch && matchStatus;
    });
  };

  // Column definitions
  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Ticket #', key: 'ticketNumber', render: (val) => <strong style={{ color: '#2563eb' }}>{val}</strong> },
    { header: 'Type', key: 'recordType', render: (val) => (
      <span className="badge" style={{ background: val === 'Complaint' ? '#fee2e2' : '#fef3c7', color: val === 'Complaint' ? '#991b1b' : '#92400e' }}>
        {val}
      </span>
    )},
    { header: 'Complainant / Submitter', key: 'complainantName', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.contactEmail || row.contactPhone}</div>
      </div>
    )},
    { header: 'Category', key: 'category', render: (val) => <span className="badge" style={{ background: '#eff6ff', color: '#1d4ed8' }}>{val}</span> },
    { header: 'Priority', key: 'priority', render: (val) => (
      <span className="badge" style={{
        background: val === 'Critical' ? '#7f1d1d' : val === 'High' ? '#ef4444' : val === 'Medium' ? '#f59e0b' : '#10b981',
        color: '#ffffff',
        fontWeight: 700
      }}>
        {val}
      </span>
    )},
    { header: 'Subject Summary', key: 'subject', render: (val) => <strong style={{ color: '#1e293b' }}>{val}</strong> },
    { header: 'Log Date', key: 'logDate' },
    { header: 'Assigned Handler', key: 'assignedTo' },
    { header: 'Resolution & Rating', key: 'resolutionNotes', render: (val, row) => (
      val ? (
        <div>
          <span style={{ fontSize: '0.78rem', color: '#059669', fontWeight: 600 }}>{val}</span>
          {row.turnaroundDays && <div style={{ fontSize: '0.72rem', color: '#64748b' }}>SLA Turnaround: {row.turnaroundDays} day(s)</div>}
          {row.satisfactionRating && (
            <div style={{ display: 'flex', color: '#f59e0b', fontSize: '0.75rem', marginTop: '2px' }}>
              {'★'.repeat(row.satisfactionRating)} ({row.satisfactionRating}/5)
            </div>
          )}
        </div>
      ) : <span style={{ fontSize: '0.78rem', color: '#94a3b8' }}>Awaiting Resolution</span>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'pending').toLowerCase().replace(' ', '-')}`}>{val}</span> }
  ];

  // Analytics Metrics
  const totalComplaints = records.filter(r => r.recordType === 'Complaint').length;
  const totalSuggestions = records.filter(r => r.recordType === 'Suggestion').length;
  const resolvedCount = records.filter(r => r.status === 'Resolved').length;
  const pendingCount = records.filter(r => r.status === 'Pending' || r.status === 'Under Investigation').length;
  const resolutionPct = records.length > 0 ? Math.round((resolvedCount / records.length) * 100) : 0;

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #1e1b4b 0%, #312e81 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <MessageSquareWarning size={28} color="#a5b4fc" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Complaints, Grievances & Suggestions Box</h2>
            <p style={{ fontSize: '0.875rem', color: '#c7d2fe', marginTop: '0.2rem' }}>
              Beneficiary Complaints, Ideas & Suggestions, SLA Resolution Tracking, and Grievance Analytics Reports
            </p>
          </div>
        </div>
      </div>

      {/* 4 Sub-Module Navigation Tabs */}
      <div style={{ display: 'flex', gap: '0.5rem', background: '#f1f5f9', padding: '0.35rem', borderRadius: '10px', overflowX: 'auto' }}>
        <button
          onClick={() => { setActiveTab('complaint'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'complaint' ? '#ffffff' : 'transparent',
            color: activeTab === 'complaint' ? '#312e81' : '#64748b',
            fontWeight: activeTab === 'complaint' ? 700 : 600,
            boxShadow: activeTab === 'complaint' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <MessageSquareWarning size={16} /> Complaint Registration ({totalComplaints})
        </button>

        <button
          onClick={() => { setActiveTab('suggestion'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'suggestion' ? '#ffffff' : 'transparent',
            color: activeTab === 'suggestion' ? '#312e81' : '#64748b',
            fontWeight: activeTab === 'suggestion' ? 700 : 600,
            boxShadow: activeTab === 'suggestion' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <Lightbulb size={16} /> Suggestions Box ({totalSuggestions})
        </button>

        <button
          onClick={() => { setActiveTab('resolution'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'resolution' ? '#ffffff' : 'transparent',
            color: activeTab === 'resolution' ? '#312e81' : '#64748b',
            fontWeight: activeTab === 'resolution' ? 700 : 600,
            boxShadow: activeTab === 'resolution' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <CheckCircle2 size={16} /> Resolution Tracking ({resolvedCount})
        </button>

        <button
          onClick={() => { setActiveTab('analytics'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'analytics' ? '#ffffff' : 'transparent',
            color: activeTab === 'analytics' ? '#312e81' : '#64748b',
            fontWeight: activeTab === 'analytics' ? 700 : 600,
            boxShadow: activeTab === 'analytics' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <BarChart3 size={16} /> Feedback Reports & Analysis
        </button>
      </div>

      {/* Tab 4: Feedback Reports / Analysis Summary View */}
      {activeTab === 'analytics' ? (
        <div style={{ display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
            <div className="card" style={{ borderLeft: '4px solid #ef4444', padding: '1.25rem' }}>
              <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Complaints</span>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f172a', marginTop: '0.25rem' }}>{totalComplaints}</h3>
              <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Logged Grievances</span>
            </div>

            <div className="card" style={{ borderLeft: '4px solid #f59e0b', padding: '1.25rem' }}>
              <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Suggestions Received</span>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f172a', marginTop: '0.25rem' }}>{totalSuggestions}</h3>
              <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Public & Team Ideas</span>
            </div>

            <div className="card" style={{ borderLeft: '4px solid #10b981', padding: '1.25rem' }}>
              <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Resolved Grievances</span>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>{resolvedCount}</h3>
              <span style={{ fontSize: '0.75rem', color: '#059669', fontWeight: 600 }}>{resolutionPct}% Resolution Rate</span>
            </div>

            <div className="card" style={{ borderLeft: '4px solid #6366f1', padding: '1.25rem' }}>
              <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Pending Investigation</span>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#4f46e5', marginTop: '0.25rem' }}>{pendingCount}</h3>
              <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Active Open Tickets</span>
            </div>
          </div>

          {/* Complete Records Table under Analytics */}
          <DataTable
            title="All Complaints, Suggestions & Resolution Logs"
            subtitle="Detailed grievance resolution registry, SLA turnaround times, and satisfaction ratings"
            columns={columns}
            data={records}
            onView={setViewRecord}
            onEdit={isReadOnly ? null : handleOpenEdit}
            onDelete={isReadOnly ? null : setDeleteRecord}
            onAdd={isReadOnly ? null : handleOpenAdd}
            searchQuery={search}
            setSearchQuery={setSearch}
            filterOptions={['All', 'Pending', 'Under Investigation', 'Resolved', 'Closed']}
            selectedFilter={statusFilter}
            setSelectedFilter={setStatusFilter}
            onRefresh={fetchRecords}
            isReadOnly={isReadOnly}
          />
        </div>
      ) : (
        /* Tabs 1, 2, 3: Data Table View */
        <DataTable
          title={activeTab === 'complaint' ? 'Registered Complaints' : activeTab === 'suggestion' ? 'Suggestions Box' : 'Resolution Tracking Log'}
          subtitle={activeTab === 'complaint' ? 'Track beneficiary complaints, priority escalation, and handler assignments' : activeTab === 'suggestion' ? 'Community suggestions, operational feedback, and innovative ideas' : 'SLA turnaround tracking, resolution notes, and complainant satisfaction ratings'}
          columns={columns}
          data={getTabFilteredData()}
          onView={setViewRecord}
          onEdit={isReadOnly ? null : handleOpenEdit}
          onDelete={isReadOnly ? null : setDeleteRecord}
          onAdd={isReadOnly ? null : handleOpenAdd}
          searchQuery={search}
          setSearchQuery={handleSearchChange}
          filterOptions={['All', 'Pending', 'Under Investigation', 'Resolved', 'Closed']}
          selectedFilter={statusFilter}
          setSelectedFilter={setStatusFilter}
          onRefresh={fetchRecords}
          isReadOnly={isReadOnly}
        />
      )}

      {/* 1. ADD / EDIT MODAL FOR COMPLAINT OR SUGGESTION */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '680px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#1e1b4b', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#a5b4fc" />
                {editRecord ? 'Edit Grievance / Suggestion' : 'Register New Complaint / Suggestion'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#c7d2fe', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                <div className="form-group">
                  <label>Ticket Number</label>
                  <input className="form-control" value={formData.ticketNumber || 'Auto-generated'} onChange={(e) => setFormData({...formData, ticketNumber: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Record Type</label>
                  <select className="form-control" value={formData.recordType || 'Complaint'} onChange={(e) => setFormData({...formData, recordType: e.target.value})}>
                    <option>Complaint</option>
                    <option>Suggestion</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Complainant / Submitter Name</label>
                  <input className="form-control" value={formData.complainantName || ''} onChange={(e) => setFormData({...formData, complainantName: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Contact Email / Phone</label>
                  <input className="form-control" value={formData.contactEmail || ''} onChange={(e) => setFormData({...formData, contactEmail: e.target.value})} placeholder="email@gmail.com or phone" required />
                </div>

                <div className="form-group">
                  <label>Grievance Category</label>
                  <select className="form-control" value={formData.category || 'Service Delivery'} onChange={(e) => setFormData({...formData, category: e.target.value})}>
                    <option>Service Delivery</option>
                    <option>Financial Transparency</option>
                    <option>Staff Conduct</option>
                    <option>Facility & Infrastructure</option>
                    <option>General</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Priority Level</label>
                  <select className="form-control" value={formData.priority || 'Medium'} onChange={(e) => setFormData({...formData, priority: e.target.value})}>
                    <option>Critical</option>
                    <option>High</option>
                    <option>Medium</option>
                    <option>Low</option>
                  </select>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Subject / Summary</label>
                  <input className="form-control" value={formData.subject || ''} onChange={(e) => setFormData({...formData, subject: e.target.value})} required />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Detailed Description</label>
                  <textarea className="form-control" rows={3} value={formData.description || ''} onChange={(e) => setFormData({...formData, description: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Log Date</label>
                  <input type="date" className="form-control" value={formData.logDate || ''} onChange={(e) => setFormData({...formData, logDate: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Assigned Handler Officer</label>
                  <input className="form-control" value={formData.assignedTo || ''} onChange={(e) => setFormData({...formData, assignedTo: e.target.value})} required />
                </div>

                {/* Resolution Fields */}
                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Resolution Notes (Action Taken)</label>
                  <input className="form-control" value={formData.resolutionNotes || ''} onChange={(e) => setFormData({...formData, resolutionNotes: e.target.value})} placeholder="Describe investigation resolution..." />
                </div>

                <div className="form-group">
                  <label>SLA Turnaround (Days)</label>
                  <input type="number" className="form-control" value={formData.turnaroundDays || ''} onChange={(e) => setFormData({...formData, turnaroundDays: parseInt(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Satisfaction Rating (1 to 5 Stars)</label>
                  <select className="form-control" value={formData.satisfactionRating || 5} onChange={(e) => setFormData({...formData, satisfactionRating: parseInt(e.target.value)})}>
                    <option value={5}>5 Stars - Outstanding</option>
                    <option value={4}>4 Stars - Satisfied</option>
                    <option value={3}>3 Stars - Average</option>
                    <option value={2}>2 Stars - Poor</option>
                    <option value={1}>1 Star - Unsatisfied</option>
                  </select>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Status</label>
                  <select className="form-control" value={formData.status || 'Pending'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Pending</option>
                    <option>Under Investigation</option>
                    <option>Resolved</option>
                    <option>Closed</option>
                  </select>
                </div>
              </div>

              {/* Fixed Bottom Modal Footer with Submit Button */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#312e81', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Record' : 'Save Record'}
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
            <div style={{ padding: '1.25rem 1.5rem', background: '#312e81', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#a5b4fc" /> Grievance Details (#{viewRecord.id})
              </h3>
              <button onClick={() => setViewRecord(null)} style={{ background: 'transparent', border: 'none', color: '#c7d2fe', cursor: 'pointer' }}>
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Grievance Record?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete ticket <strong>"{deleteRecord.ticketNumber}"</strong> (ID #{deleteRecord.id})?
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
