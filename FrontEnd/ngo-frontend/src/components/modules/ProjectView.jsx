import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { Briefcase, BarChart2, FileText, Download, Plus, X, Save, Eye, Trash2, ShieldCheck, CheckCircle2, TrendingUp } from 'lucide-react';

export default function ProjectView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [projects, setProjects] = useState([]);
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

  const fetchProjects = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/projects?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setProjects(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for projects", err);
    }
  };

  useEffect(() => {
    fetchProjects();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    setFormData({
      status: 'In Progress',
      budget: 1500000.0,
      spent: 500000.0,
      beneficiariesTarget: 2000,
      beneficiariesReached: 800,
      progressPercentage: 50,
      progressMilestones: 'Phase 1: 100% (Site Acquisition); Phase 2: 50% (Equipment Procurement); Phase 3: Pending',
      projectReportSummary: 'Project running on schedule with active field monitoring and transparent fund utilization.',
      projectReportUrl: 'https://sanwaad.org/reports/project_status_report.pdf',
      reportDate: new Date().toISOString().slice(0, 10),
      startDate: new Date().toISOString().slice(0, 10),
      endDate: new Date(Date.now() + 365 * 24 * 60 * 60 * 1000).toISOString().slice(0, 10)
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
      ? `http://localhost:8080/api/projects/${editRecord.id}` 
      : 'http://localhost:8080/api/projects';
    const method = isUpdating ? 'PUT' : 'POST';

    const calcPct = Math.min(100, Math.round(((formData.spent || 0) / (formData.budget || 1)) * 100));
    const payload = {
      ...formData,
      progressPercentage: formData.progressPercentage || calcPct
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
        fetchProjects();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchProjects();
      }
    } catch (err) {
      console.warn('Project save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchProjects();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/projects/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete project error');
    }
    setDeleteRecord(null);
    fetchProjects();
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Project Name', key: 'name', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>Lead: {row.leader || 'Unassigned'} • {row.location}</div>
      </div>
    )},
    { header: 'Progress Tracking', key: 'progressPercentage', render: (val, row) => {
      const pct = val !== undefined && val !== null ? val : Math.min(100, Math.round(((row.spent || 0) / (row.budget || 1)) * 100));
      return (
        <div style={{ minWidth: '150px' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.75rem', fontWeight: 700, marginBottom: '3px' }}>
            <span style={{ color: '#2563eb' }}>{pct}% Complete</span>
            <span style={{ color: '#059669' }}>₹{(row.spent || 0).toLocaleString('en-IN')}</span>
          </div>
          <div style={{ height: 7, background: '#e2e8f0', borderRadius: 9999, overflow: 'hidden' }}>
            <div style={{ width: `${pct}%`, height: '100%', background: pct >= 100 ? '#10b981' : 'linear-gradient(90deg, #2563eb, #0284c7)' }}></div>
          </div>
          <div style={{ fontSize: '0.7rem', color: '#64748b', marginTop: '3px' }}>Budget: ₹{(row.budget || 0).toLocaleString('en-IN')}</div>
        </div>
      );
    }},
    { header: 'Beneficiaries Impacted', key: 'beneficiariesReached', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f766e', fontSize: '0.85rem' }}>👥 {val || 0} / {row.beneficiariesTarget || 0}</strong>
        <div style={{ fontSize: '0.72rem', color: '#64748b' }}>
          {row.beneficiariesTarget ? Math.round(((val || 0) / row.beneficiariesTarget) * 100) : 0}% Target Reached
        </div>
      </div>
    )},
    { header: 'Project Audit Report', key: 'projectReportUrl', render: (val, row) => (
      <div style={{ display: 'flex', flexDirection: 'column', gap: '0.2rem' }}>
        <a
          href={val || `https://sanwaad.org/reports/project_${(row.name || 'status').replaceAll(/[^a-zA-Z0-9]/g, '_').toLowerCase()}_report.pdf`}
          target="_blank"
          rel="noopener noreferrer"
          style={{ fontSize: '0.75rem', color: '#2563eb', fontWeight: 700, textDecoration: 'underline', display: 'inline-flex', alignItems: 'center', gap: '0.25rem' }}
        >
          <Download size={13} /> Download Status PDF
        </a>
        <span style={{ fontSize: '0.7rem', color: '#64748b' }}>Filing Date: {row.reportDate || row.startDate}</span>
      </div>
    )},
    { header: 'Timeline', key: 'startDate', render: (val, row) => `${val} - ${row.endDate}` },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'in-progress').toLowerCase().replace(' ', '-')}`}>{val}</span> }
  ];

  // Metrics
  const totalProjects = projects.length;
  const totalBudget = projects.reduce((acc, p) => acc + (p.budget || 0), 0);
  const totalSpent = projects.reduce((acc, p) => acc + (p.spent || 0), 0);
  const totalImpacted = projects.reduce((acc, p) => acc + (p.beneficiariesReached || 0), 0);

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #0284c7 0%, #0369a1 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <Briefcase size={28} color="#bae6fd" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Project Management & Progress Tracking Portal</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Project progress tracking, milestone logs, budget utilization, beneficiary targets & downloadable audit status reports
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #0284c7', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Active Field Projects</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0369a1', marginTop: '0.25rem' }}>{totalProjects}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Ongoing Missions</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Approved Budget</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#1d4ed8', marginTop: '0.25rem' }}>₹{totalBudget.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Allocated Funds</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #10b981', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Utilized Budget</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>₹{totalSpent.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#059669', fontWeight: 600 }}>{Math.round((totalSpent / (totalBudget || 1)) * 100)}% Overall Spent</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #0f766e', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Beneficiaries Impacted</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f766e', marginTop: '0.25rem' }}>{totalImpacted.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#0f766e', fontWeight: 600 }}>👥 Verified Lives Reached</span>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="Field Projects & Progress Milestone Matrix"
        subtitle="Manage project creation, progress completion %, phase milestones, budget utilization, and status report PDFs"
        columns={columns}
        data={projects}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'In Progress', 'Planning', 'Completed', 'On Hold']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchProjects}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT PROJECT MASTER MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '700px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0284c7', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#bae6fd" />
                {editRecord ? 'Edit Project & Progress Details' : 'Create New Field Project'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                
                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Project Name</label>
                  <input className="form-control" value={formData.name || ''} onChange={(e) => setFormData({...formData, name: e.target.value})} placeholder="e.g. Project Vidya 2026" required />
                </div>

                <div className="form-group">
                  <label>Project Lead / Manager</label>
                  <input className="form-control" value={formData.leader || ''} onChange={(e) => setFormData({...formData, leader: e.target.value})} placeholder="e.g. Ananya Gupta" required />
                </div>

                <div className="form-group">
                  <label>Target Region / Location</label>
                  <input className="form-control" value={formData.location || ''} onChange={(e) => setFormData({...formData, location: e.target.value})} placeholder="e.g. Rajasthan & MP" required />
                </div>

                <div className="form-group">
                  <label>Total Allocated Budget (₹)</label>
                  <input type="number" className="form-control" value={formData.budget || ''} onChange={(e) => setFormData({...formData, budget: parseFloat(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Budget Utilized / Spent (₹)</label>
                  <input type="number" className="form-control" value={formData.spent || ''} onChange={(e) => setFormData({...formData, spent: parseFloat(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Target Beneficiaries Count</label>
                  <input type="number" className="form-control" value={formData.beneficiariesTarget || ''} onChange={(e) => setFormData({...formData, beneficiariesTarget: parseInt(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Beneficiaries Reached Count</label>
                  <input type="number" className="form-control" value={formData.beneficiariesReached || ''} onChange={(e) => setFormData({...formData, beneficiariesReached: parseInt(e.target.value)})} />
                </div>

                {/* PROGRESS TRACKING FIELDS */}
                <div style={{ gridColumn: 'span 2', borderTop: '1px solid #e2e8f0', paddingTop: '1rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '1rem', fontWeight: 700, color: '#0284c7', marginBottom: '0.75rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                    <BarChart2 size={18} color="#0369a1" /> Progress Tracking & Phase Milestones
                  </h4>
                </div>

                <div className="form-group">
                  <label>Progress Completion Percentage (%)</label>
                  <input type="number" min="0" max="100" className="form-control" value={formData.progressPercentage || ''} onChange={(e) => setFormData({...formData, progressPercentage: parseInt(e.target.value)})} placeholder="e.g. 63" />
                </div>

                <div className="form-group">
                  <label>Project Status</label>
                  <select className="form-control" value={formData.status || 'In Progress'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>In Progress</option>
                    <option>Planning</option>
                    <option>Completed</option>
                    <option>On Hold</option>
                  </select>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Phase Milestone Completion Log</label>
                  <textarea className="form-control" rows={2} value={formData.progressMilestones || ''} onChange={(e) => setFormData({...formData, progressMilestones: e.target.value})} placeholder="e.g. Phase 1: 100% (Infrastructure); Phase 2: 75% (Tablets); Phase 3: 40% (Teacher Training)" />
                </div>

                {/* PROJECT REPORT FIELDS */}
                <div style={{ gridColumn: 'span 2', borderTop: '1px solid #e2e8f0', paddingTop: '1rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '1rem', fontWeight: 700, color: '#166534', marginBottom: '0.75rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                    <FileText size={18} color="#059669" /> Project Report & Audit Documentation
                  </h4>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Project Executive Report Summary</label>
                  <textarea className="form-control" rows={2} value={formData.projectReportSummary || ''} onChange={(e) => setFormData({...formData, projectReportSummary: e.target.value})} placeholder="Executive summary of current project status, challenges, and upcoming deliverables..." />
                </div>

                <div className="form-group">
                  <label>Downloadable Project Report PDF URL</label>
                  <input className="form-control" value={formData.projectReportUrl || ''} onChange={(e) => setFormData({...formData, projectReportUrl: e.target.value})} placeholder="https://sanwaad.org/reports/project_..." />
                </div>

                <div className="form-group">
                  <label>Last Report Audit Date</label>
                  <input type="date" className="form-control" value={formData.reportDate || ''} onChange={(e) => setFormData({...formData, reportDate: e.target.value})} />
                </div>

                <div className="form-group">
                  <label>Start Date</label>
                  <input type="date" className="form-control" value={formData.startDate || ''} onChange={(e) => setFormData({...formData, startDate: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Estimated End Date</label>
                  <input type="date" className="form-control" value={formData.endDate || ''} onChange={(e) => setFormData({...formData, endDate: e.target.value})} required />
                </div>

              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#0284c7', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Project' : 'Save Project Profile'}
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
            <div style={{ padding: '1.25rem 1.5rem', background: '#0284c7', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#bae6fd" /> Project Profile (#{viewRecord.id})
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
                href={viewRecord.projectReportUrl || `https://sanwaad.org/reports/project_${(viewRecord.name || 'status').replaceAll(/[^a-zA-Z0-9]/g, '_').toLowerCase()}_report.pdf`}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-primary"
                style={{ background: '#2563eb' }}
              >
                <Download size={16} /> Download Project Report PDF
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Project Profile?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete project <strong>"{deleteRecord.name}"</strong> (ID #{deleteRecord.id})?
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
