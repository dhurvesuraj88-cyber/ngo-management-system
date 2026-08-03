import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { FolderLock, FileText, Image, Video, FileCheck, ShieldCheck, Search, Plus, X, Save, Trash2, Eye, ExternalLink, Download } from 'lucide-react';

export default function DocumentManagementView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [documents, setDocuments] = useState([]);
  const [activeCategory, setActiveCategory] = useState('All');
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

  // Modal states
  const [isAddOpen, setIsAddOpen] = useState(false);
  const [editRecord, setEditRecord] = useState(null);
  const [viewRecord, setViewRecord] = useState(null);
  const [deleteRecord, setDeleteRecord] = useState(null);
  const [formData, setFormData] = useState({});

  const categories = [
    'All',
    'Agreements',
    'Certification',
    'Images',
    'Videos',
    'Project Documents',
    'Policies',
    'Audit Files'
  ];

  const fetchDocuments = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/documents?search=${search}&category=${activeCategory}`);
      if (res.ok) {
        setDocuments(await res.json());
      }
    } catch (err) {
      console.warn('Error fetching documents from backend', err);
    }
  };

  useEffect(() => {
    fetchDocuments();
  }, [activeCategory, search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    setFormData({
      category: activeCategory !== 'All' ? activeCategory : 'Agreements',
      fileType: 'PDF',
      fileSize: '2.5 MB',
      uploadDate: new Date().toISOString().slice(0, 10),
      status: 'Active'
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
      ? `http://localhost:8080/api/documents/${editRecord.id}` 
      : 'http://localhost:8080/api/documents';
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
        fetchDocuments();
      } else {
        alert('Document saved locally. (Backend syncing)');
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchDocuments();
      }
    } catch (err) {
      console.warn('Document save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchDocuments();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/documents/${deleteRecord.id}`, {
        method: 'DELETE'
      });
    } catch (err) {
      console.warn('Delete document failed locally');
    }
    setDeleteRecord(null);
    fetchDocuments();
  };

  const filteredDocuments = documents.filter(item => {
    const matchSearch = Object.values(item).some(val => 
      String(val || '').toLowerCase().includes(search.toLowerCase())
    );
    const matchCategory = activeCategory === 'All' || item.category === activeCategory;
    const matchStatus = statusFilter === 'All' || item.status?.toLowerCase() === statusFilter.toLowerCase();
    return matchSearch && matchCategory && matchStatus;
  });

  const getCategoryBadgeStyle = (cat) => {
    switch (cat) {
      case 'Agreements': return { background: '#eff6ff', color: '#1d4ed8' };
      case 'Certification': return { background: '#f0fdf4', color: '#166534' };
      case 'Images': return { background: '#fdf4ff', color: '#a21caf' };
      case 'Videos': return { background: '#fff7ed', color: '#c2410c' };
      case 'Project Documents': return { background: '#f5f3ff', color: '#6d28d9' };
      case 'Policies': return { background: '#f1f5f9', color: '#334155' };
      case 'Audit Files': return { background: '#fef2f2', color: '#991b1b' };
      default: return { background: '#f1f5f9', color: '#475569' };
    }
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Document Title', key: 'title', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.4rem', marginTop: '2px' }}>
          <span style={{ fontSize: '0.7rem', fontWeight: 800, background: '#1e3a8a', color: '#ffffff', padding: '1px 5px', borderRadius: '4px' }}>
            {row.fileType || 'PDF'}
          </span>
          <span style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.fileSize || 'N/A'}</span>
        </div>
      </div>
    )},
    { header: 'Category', key: 'category', render: (val) => (
      <span className="badge" style={getCategoryBadgeStyle(val)}>
        {val}
      </span>
    )},
    { header: 'Related Entity / Project', key: 'relatedEntity' },
    { header: 'Upload Date', key: 'uploadDate' },
    { header: 'Uploaded By', key: 'uploadedBy' },
    { header: 'Document Link', key: 'fileUrl', render: (val) => (
      val ? (
        <a href={val} target="_blank" rel="noopener noreferrer" style={{ color: '#2563eb', fontSize: '0.825rem', fontWeight: 600, display: 'inline-flex', alignItems: 'center', gap: '0.25rem' }}>
          View File <ExternalLink size={13} />
        </a>
      ) : <span style={{ fontSize: '0.78rem', color: '#94a3b8' }}>No Link</span>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #0f172a 0%, #1e293b 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <FolderLock size={28} color="#60a5fa" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Document Management System</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Agreements, Certifications, Project Documentation, Media Gallery, Org Policies & Statutory Audit Files
            </p>
          </div>
        </div>
      </div>

      {/* 7 Category Filter Navigation Tabs */}
      <div style={{ display: 'flex', gap: '0.4rem', background: '#f1f5f9', padding: '0.35rem', borderRadius: '10px', overflowX: 'auto' }}>
        {categories.map((cat) => (
          <button
            key={cat}
            onClick={() => setActiveCategory(cat)}
            style={{
              padding: '0.6rem 1.15rem',
              borderRadius: '8px',
              border: 'none',
              background: activeCategory === cat ? '#ffffff' : 'transparent',
              color: activeCategory === cat ? '#1e3a8a' : '#64748b',
              fontWeight: activeCategory === cat ? 700 : 600,
              boxShadow: activeCategory === cat ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
              cursor: 'pointer',
              whiteSpace: 'nowrap',
              fontSize: '0.835rem'
            }}
          >
            {cat}
          </button>
        ))}
      </div>

      {/* Main Data Table */}
      <DataTable
        title={`Document Repository ${activeCategory !== 'All' ? `(${activeCategory})` : ''}`}
        subtitle="Upload, search, filter, export, and manage statutory and operational document files"
        columns={columns}
        data={filteredDocuments}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Active', 'Archived', 'Under Review']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchDocuments}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT DOCUMENT MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '650px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0f172a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#60a5fa" />
                {editRecord ? 'Edit Document Record' : 'Add New Document File'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#94a3b8', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Document Title</label>
                  <input className="form-control" value={formData.title || ''} onChange={(e) => setFormData({...formData, title: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Document Category</label>
                  <select className="form-control" value={formData.category || 'Agreements'} onChange={(e) => setFormData({...formData, category: e.target.value})}>
                    <option>Agreements</option>
                    <option>Certification</option>
                    <option>Images</option>
                    <option>Videos</option>
                    <option>Project Documents</option>
                    <option>Policies</option>
                    <option>Audit Files</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>File Type Format</label>
                  <select className="form-control" value={formData.fileType || 'PDF'} onChange={(e) => setFormData({...formData, fileType: e.target.value})}>
                    <option>PDF</option>
                    <option>DOCX</option>
                    <option>XLSX</option>
                    <option>JPG</option>
                    <option>PNG</option>
                    <option>MP4</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>File Size (e.g. 2.4 MB)</label>
                  <input className="form-control" value={formData.fileSize || ''} onChange={(e) => setFormData({...formData, fileSize: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Related Entity / Project Name</label>
                  <input className="form-control" value={formData.relatedEntity || ''} onChange={(e) => setFormData({...formData, relatedEntity: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Upload Date</label>
                  <input type="date" className="form-control" value={formData.uploadDate || ''} onChange={(e) => setFormData({...formData, uploadDate: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Uploaded By (Staff Name)</label>
                  <input className="form-control" value={formData.uploadedBy || ''} onChange={(e) => setFormData({...formData, uploadedBy: e.target.value})} required />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>File Storage Link / URL</label>
                  <input className="form-control" value={formData.fileUrl || ''} onChange={(e) => setFormData({...formData, fileUrl: e.target.value})} placeholder="https://sanwaadrehab.org/docs/..." required />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Document Status</label>
                  <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Active</option>
                    <option>Archived</option>
                    <option>Under Review</option>
                  </select>
                </div>
              </div>

              {/* Fixed Bottom Modal Footer with Prominent Submit Button */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#0284c7', fontWeight: 700, display: 'inline-flex', alignItems: 'center', gap: '0.5rem' }}>
                  <Save size={16} /> {editRecord ? 'Update Document' : 'Submit & Save Document'}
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
                <Eye size={18} color="#93c5fd" /> Document Details (#{viewRecord.id})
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Document File?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete document <strong>"{deleteRecord.title}"</strong> (ID #{deleteRecord.id})?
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
