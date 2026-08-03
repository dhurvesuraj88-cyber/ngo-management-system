import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { Calendar, Mail, UserCheck, Star, DollarSign, Download, Plus, X, Save, Eye, Trash2, ShieldCheck, Clock, Users } from 'lucide-react';

export default function EventManagementView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [events, setEvents] = useState([]);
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

  const fetchEvents = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/events?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setEvents(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for events", err);
    }
  };

  useEffect(() => {
    fetchEvents();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    const timestamp = Date.now().toString().slice(-4);
    setFormData({
      eventType: 'Fundraiser',
      eventDate: new Date().toISOString().slice(0, 10),
      status: 'Planning',
      invitationCount: 300,
      invitationStatus: 'Pending Dispatch',
      invitationLink: `https://sanwaad.org/invites/event_invitation_${timestamp}.pdf`,
      registeredCount: 150,
      maxCapacity: 200,
      registrationFee: 0.0,
      attendedCount: 135,
      attendancePercentage: 90,
      feedbackRating: 'Excellent',
      feedbackSummary: 'High attendee engagement and positive feedback on organizers.',
      allocatedBudget: 300000.0,
      actualExpense: 210000.0,
      expenseCategory: 'Catering, Stage AV & Venue'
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
      ? `http://localhost:8080/api/events/${editRecord.id}` 
      : 'http://localhost:8080/api/events';
    const method = isUpdating ? 'PUT' : 'POST';

    const safeTitle = (formData.title || 'event').replaceAll(/[^a-zA-Z0-9]/g, '_').toLowerCase();
    const calcAttendancePct = formData.registeredCount ? Math.min(100, Math.round(((formData.attendedCount || 0) / formData.registeredCount) * 100)) : 0;
    
    const payload = {
      ...formData,
      attendancePercentage: formData.attendancePercentage || calcAttendancePct,
      invitationLink: formData.invitationLink || `https://sanwaad.org/invites/event_${safeTitle}.pdf`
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
        fetchEvents();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchEvents();
      }
    } catch (err) {
      console.warn('Event save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchEvents();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/events/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete event error');
    }
    setDeleteRecord(null);
    fetchEvents();
  };

  const getFeedbackBadge = (rating) => {
    switch (rating) {
      case 'Excellent':
        return <span className="badge" style={{ background: '#fef3c7', color: '#92400e', border: '1px solid #f59e0b', fontWeight: 800 }}>⭐ Excellent</span>;
      case 'Good':
        return <span className="badge" style={{ background: '#f0fdf4', color: '#166534', border: '1px solid #86efac', fontWeight: 700 }}>👍 Good</span>;
      case 'Average':
        return <span className="badge" style={{ background: '#eff6ff', color: '#1d4ed8', border: '1px solid #93c5fd', fontWeight: 700 }}>👌 Average</span>;
      case 'Needs Improvement':
        return <span className="badge" style={{ background: '#fef2f2', color: '#991b1b', border: '1px solid #fca5a5', fontWeight: 700 }}>⚠️ Needs Improvement</span>;
      default:
        return <span className="badge" style={{ background: '#f1f5f9', color: '#475569' }}>{rating || 'Good'}</span>;
    }
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Event Title & Planning', key: 'title', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>
          📍 {row.location || 'Venue TBD'} • Lead: {row.organizer || 'Unassigned'}
        </div>
        <div style={{ fontSize: '0.72rem', color: '#2563eb', fontWeight: 600 }}>📅 Date: {row.eventDate}</div>
      </div>
    )},
    { header: 'Invitation & Registration', key: 'invitationCount', render: (val, row) => (
      <div>
        <div style={{ fontSize: '0.78rem', color: '#0f172a', fontWeight: 700 }}>
          ✉️ {row.registeredCount || 0} / {row.maxCapacity || 0} Registered
        </div>
        <a
          href={row.invitationLink || `https://sanwaad.org/invites/event_${(row.title || 'card').replaceAll(/[^a-zA-Z0-9]/g, '_').toLowerCase()}.pdf`}
          target="_blank"
          rel="noopener noreferrer"
          style={{ fontSize: '0.73rem', color: '#2563eb', fontWeight: 700, textDecoration: 'underline', display: 'inline-flex', alignItems: 'center', gap: '0.2rem' }}
        >
          <Download size={12} /> Invite Card PDF ({val || 0} Sent)
        </a>
      </div>
    )},
    { header: 'Attendance Rate', key: 'attendedCount', render: (val, row) => {
      const pct = row.attendancePercentage !== undefined && row.attendancePercentage !== null 
        ? row.attendancePercentage 
        : (row.registeredCount ? Math.round(((val || 0) / row.registeredCount) * 100) : 0);
      return (
        <div style={{ minWidth: '130px' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.75rem', fontWeight: 700, marginBottom: '3px' }}>
            <span style={{ color: '#0f766e' }}>{val || 0} Attended</span>
            <span style={{ color: '#2563eb' }}>{pct}%</span>
          </div>
          <div style={{ height: 6, background: '#e2e8f0', borderRadius: 9999, overflow: 'hidden' }}>
            <div style={{ width: `${pct}%`, height: '100%', background: '#0d9488' }}></div>
          </div>
        </div>
      );
    }},
    { header: 'Feedback Rating', key: 'feedbackRating', render: (val) => getFeedbackBadge(val || 'Good') },
    { header: 'Expense & Budget', key: 'actualExpense', render: (val, row) => (
      <div>
        <div style={{ fontWeight: 700, color: '#059669', fontSize: '0.82rem' }}>
          Spent: ₹{(val || 0).toLocaleString('en-IN')}
        </div>
        <div style={{ fontSize: '0.72rem', color: '#64748b' }}>
          Budget: ₹{(row.allocatedBudget || 0).toLocaleString('en-IN')}
        </div>
      </div>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'planning').toLowerCase().replace(' ', '-')}`}>{val}</span> }
  ];

  // Metrics
  const totalEvents = events.length;
  const totalRegistered = events.reduce((acc, e) => acc + (e.registeredCount || 0), 0);
  const totalAttended = events.reduce((acc, e) => acc + (e.attendedCount || 0), 0);
  const totalBudget = events.reduce((acc, e) => acc + (e.allocatedBudget || 0), 0);
  const totalExpense = events.reduce((acc, e) => acc + (e.actualExpense || 0), 0);

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #0d9488 0%, #0f766e 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <Calendar size={28} color="#99f6e4" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Event Management & Logistics Portal</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Event planning, invitation dispatch, registration tracking, attendance logs, feedback ratings & expense accounting
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #0d9488', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Events Organized</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f766e', marginTop: '0.25rem' }}>{totalEvents}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Planned & Completed</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Registered & Attended</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#1d4ed8', marginTop: '0.25rem' }}>{totalAttended} / {totalRegistered}</h3>
          <span style={{ fontSize: '0.75rem', color: '#1d4ed8', fontWeight: 600 }}>
            {totalRegistered ? Math.round((totalAttended / totalRegistered) * 100) : 0}% Overall Attendance
          </span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #059669', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Allocated Event Budget</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>₹{totalBudget.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Total Funds Sanctioned</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #f59e0b', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Actual Expense Spent</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#d97706', marginTop: '0.25rem' }}>₹{totalExpense.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#d97706', fontWeight: 600 }}>
            ₹{(totalBudget - totalExpense).toLocaleString('en-IN')} Surplus Saved
          </span>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="Event Master Registry & Logistics Tracker"
        subtitle="Manage event planning, invitation cards, registration lists, attendance tracking, attendee feedback & expense logs"
        columns={columns}
        data={events}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Planning', 'Invitation Sent', 'Ongoing', 'Completed']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchEvents}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT EVENT MASTER MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '720px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0d9488', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#99f6e4" />
                {editRecord ? 'Edit Event Details & Logistics' : 'Plan New Event'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                
                {/* 1. EVENT PLANNING */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0d9488', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Calendar size={16} color="#0f766e" /> 1. Event Planning & Schedule
                  </h4>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Event Title</label>
                  <input className="form-control" value={formData.title || ''} onChange={(e) => setFormData({...formData, title: e.target.value})} placeholder="e.g. Annual NGO Fundraiser & Philanthropy Gala 2026" required />
                </div>

                <div className="form-group">
                  <label>Event Category / Type</label>
                  <select className="form-control" value={formData.eventType || 'Fundraiser'} onChange={(e) => setFormData({...formData, eventType: e.target.value})}>
                    <option>Fundraiser</option>
                    <option>Medical Camp</option>
                    <option>Workshop</option>
                    <option>Awareness Drive</option>
                    <option>CSR Summit</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Scheduled Event Date</label>
                  <input type="date" className="form-control" value={formData.eventDate || ''} onChange={(e) => setFormData({...formData, eventDate: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Venue Location</label>
                  <input className="form-control" value={formData.location || ''} onChange={(e) => setFormData({...formData, location: e.target.value})} placeholder="e.g. Taj Palace Convention Centre, Mumbai" required />
                </div>

                <div className="form-group">
                  <label>Event Organizer / Lead</label>
                  <input className="form-control" value={formData.organizer || ''} onChange={(e) => setFormData({...formData, organizer: e.target.value})} placeholder="e.g. Ananya Gupta" required />
                </div>

                {/* 2. INVITATION MANAGEMENT */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0d9488', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Mail size={16} color="#2563eb" /> 2. Invitation Management
                  </h4>
                </div>

                <div className="form-group">
                  <label>Total Invitations Dispatched</label>
                  <input type="number" className="form-control" value={formData.invitationCount || ''} onChange={(e) => setFormData({...formData, invitationCount: parseInt(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Invitation Card PDF URL</label>
                  <input className="form-control" value={formData.invitationLink || ''} onChange={(e) => setFormData({...formData, invitationLink: e.target.value})} placeholder="https://sanwaad.org/invites/..." />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Invitation Dispatch Status</label>
                  <input className="form-control" value={formData.invitationStatus || ''} onChange={(e) => setFormData({...formData, invitationStatus: e.target.value})} placeholder="e.g. Dispatched to 500 Corporate & HNI Donors" />
                </div>

                {/* 3. REGISTRATION & ATTENDANCE TRACKING */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0d9488', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <UserCheck size={16} color="#059669" /> 3. Registration & Attendance Tracking
                  </h4>
                </div>

                <div className="form-group">
                  <label>Registered Attendees Count</label>
                  <input type="number" className="form-control" value={formData.registeredCount || ''} onChange={(e) => setFormData({...formData, registeredCount: parseInt(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Maximum Venue Capacity</label>
                  <input type="number" className="form-control" value={formData.maxCapacity || ''} onChange={(e) => setFormData({...formData, maxCapacity: parseInt(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Registration Fee (₹)</label>
                  <input type="number" className="form-control" value={formData.registrationFee || 0} onChange={(e) => setFormData({...formData, registrationFee: parseFloat(e.target.value)})} placeholder="0 for Free" />
                </div>

                <div className="form-group">
                  <label>Actual Attended Count</label>
                  <input type="number" className="form-control" value={formData.attendedCount || ''} onChange={(e) => setFormData({...formData, attendedCount: parseInt(e.target.value)})} />
                </div>

                {/* 4. FEEDBACK & EXPENSE TRACKING */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0d9488', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Star size={16} color="#d97706" /> 4. Feedback & Expense Tracking
                  </h4>
                </div>

                <div className="form-group">
                  <label>Attendee Feedback Rating</label>
                  <select className="form-control" value={formData.feedbackRating || 'Excellent'} onChange={(e) => setFormData({...formData, feedbackRating: e.target.value})}>
                    <option value="Excellent">⭐ Excellent</option>
                    <option value="Good">👍 Good</option>
                    <option value="Average">👌 Average</option>
                    <option value="Needs Improvement">⚠️ Needs Improvement</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Event Status</label>
                  <select className="form-control" value={formData.status || 'Planning'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Planning</option>
                    <option>Invitation Sent</option>
                    <option>Ongoing</option>
                    <option>Completed</option>
                  </select>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Feedback Summary</label>
                  <textarea className="form-control" rows={2} value={formData.feedbackSummary || ''} onChange={(e) => setFormData({...formData, feedbackSummary: e.target.value})} placeholder="Summary of participant ratings, notes, and testimonials..." />
                </div>

                <div className="form-group">
                  <label>Allocated Approved Budget (₹)</label>
                  <input type="number" className="form-control" value={formData.allocatedBudget || ''} onChange={(e) => setFormData({...formData, allocatedBudget: parseFloat(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Actual Spent Expense (₹)</label>
                  <input type="number" className="form-control" value={formData.actualExpense || ''} onChange={(e) => setFormData({...formData, actualExpense: parseFloat(e.target.value)})} />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Expense Category Breakdown</label>
                  <input className="form-control" value={formData.expenseCategory || ''} onChange={(e) => setFormData({...formData, expenseCategory: e.target.value})} placeholder="e.g. Catering, Stage AV, Printing, Logistics" />
                </div>

              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#0d9488', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Event Record' : 'Save Event Details'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* 2. INSPECT DETAILS MODAL */}
      {viewRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '580px', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0d9488', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#99f6e4" /> Event Logistics Profile (#{viewRecord.id})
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
                href={viewRecord.invitationLink || `https://sanwaad.org/invites/event_${(viewRecord.title || 'card').replaceAll(/[^a-zA-Z0-9]/g, '_').toLowerCase()}.pdf`}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-primary"
                style={{ background: '#2563eb' }}
              >
                <Download size={16} /> Download Invitation Card PDF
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Event Record?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete event <strong>"{deleteRecord.title}"</strong> (ID #{deleteRecord.id})?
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
