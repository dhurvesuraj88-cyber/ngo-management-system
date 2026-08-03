import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { UserCog, Plus, X, Save, Eye, Trash2, ShieldCheck, UserCheck, Key, Building2 } from 'lucide-react';

export default function UserView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [users, setUsers] = useState([]);
  const [search, setSearch] = useState(globalSearch || '');
  const [roleFilter, setRoleFilter] = useState('All');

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

  const fetchUsers = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/users?search=${search}&role=${roleFilter}`);
      if (res.ok) {
        setUsers(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for users", err);
    }
  };

  useEffect(() => {
    fetchUsers();
  }, [search, roleFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    setFormData({
      username: '',
      name: '',
      email: '',
      role: 'NGO Admin',
      department: 'Executive Management',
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
      ? `http://localhost:8080/api/users/${editRecord.id}` 
      : 'http://localhost:8080/api/users';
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
        fetchUsers();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchUsers();
      }
    } catch (err) {
      console.warn('User save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchUsers();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/users/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete user error');
    }
    setDeleteRecord(null);
    fetchUsers();
  };

  const getRoleBadge = (role) => {
    switch (role) {
      case 'NGO Admin':
        return <span className="badge" style={{ background: '#0284c7', color: '#ffffff', fontWeight: 800 }}>👑 NGO Admin</span>;
      case 'Data Entry Operator':
        return <span className="badge" style={{ background: '#fef3c7', color: '#92400e', border: '1px solid #f59e0b', fontWeight: 700 }}>⌨️ Data Entry Operator</span>;
      case 'Super Admin':
        return <span className="badge" style={{ background: '#0f172a', color: '#ffffff', fontWeight: 800 }}>⚡ Super Admin</span>;
      case 'Accountant':
        return <span className="badge" style={{ background: '#f0fdf4', color: '#166534', border: '1px solid #86efac', fontWeight: 700 }}>💵 Accountant</span>;
      case 'Project Manager':
        return <span className="badge" style={{ background: '#e0f2fe', color: '#0369a1', fontWeight: 700 }}>🚀 Project Manager</span>;
      case 'Auditor':
        return <span className="badge" style={{ background: '#fef2f2', color: '#991b1b', fontWeight: 700 }}>📋 Auditor</span>;
      default:
        return <span className="badge" style={{ background: '#f3e8ff', color: '#6b21a8', fontWeight: 700 }}>{role || 'Staff'}</span>;
    }
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'System Username', key: 'username', render: (val) => <strong style={{ color: '#2563eb', fontSize: '0.875rem' }}>@{val}</strong> },
    { header: 'Full Name & Email', key: 'name', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.email}</div>
      </div>
    )},
    { header: 'Assigned Role (RBAC)', key: 'role', render: (val) => getRoleBadge(val) },
    { header: 'Department', key: 'department' },
    { header: 'Account Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #0f172a 0%, #1e293b 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <UserCog size={28} color="#38bdf8" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>User & Role Management (RBAC)</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              System accounts, role-based access control (NGO Admin, Data Entry Operator, Super Admin, Accountant, Auditor)
            </p>
          </div>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="System User Registry & RBAC Permissions"
        subtitle="Manage active user credentials, role permissions, and department access control"
        columns={columns}
        data={users}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'NGO Admin', 'Data Entry Operator', 'Super Admin', 'Accountant', 'Project Manager', 'Volunteer Coordinator', 'HR Manager', 'Auditor']}
        selectedFilter={roleFilter}
        setSelectedFilter={setRoleFilter}
        onRefresh={fetchUsers}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT USER MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '600px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0f172a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#38bdf8" />
                {editRecord ? 'Edit User Account' : 'Register New User Account'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#94a3b8', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                <div className="form-group">
                  <label>System Username</label>
                  <input className="form-control" value={formData.username || ''} onChange={(e) => setFormData({...formData, username: e.target.value})} placeholder="e.g. ngoadmin" required />
                </div>

                <div className="form-group">
                  <label>User Full Name</label>
                  <input className="form-control" value={formData.name || ''} onChange={(e) => setFormData({...formData, name: e.target.value})} placeholder="e.g. Dr. Ramesh Nair" required />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Official Email Address</label>
                  <input type="email" className="form-control" value={formData.email || ''} onChange={(e) => setFormData({...formData, email: e.target.value})} placeholder="user@ngo.org" required />
                </div>

                {/* ROLE DROPDOWN INCLUDING NGO ADMIN AND DATA ENTRY OPERATOR */}
                <div className="form-group">
                  <label>System Access Role (RBAC Dropdown)</label>
                  <select className="form-control" value={formData.role || 'NGO Admin'} onChange={(e) => setFormData({...formData, role: e.target.value})}>
                    <option value="NGO Admin">👑 NGO Admin</option>
                    <option value="Data Entry Operator">⌨️ Data Entry Operator</option>
                    <option value="Super Admin">⚡ Super Admin</option>
                    <option value="Accountant">💵 Accountant</option>
                    <option value="Project Manager">🚀 Project Manager</option>
                    <option value="Volunteer Coordinator">🤝 Volunteer Coordinator</option>
                    <option value="HR Manager">👥 HR Manager</option>
                    <option value="Auditor">📋 Auditor</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Department / Functional Unit</label>
                  <select className="form-control" value={formData.department || 'Executive Management'} onChange={(e) => setFormData({...formData, department: e.target.value})}>
                    <option>Executive Management</option>
                    <option>Data Entry & Operations</option>
                    <option>IT & Systems</option>
                    <option>Finance & Accounts</option>
                    <option>Project Operations</option>
                    <option>Human Resources</option>
                    <option>Compliance & Audit</option>
                  </select>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Account Status</label>
                  <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Active</option>
                    <option>Suspended</option>
                    <option>Pending Verification</option>
                  </select>
                </div>
              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#0284c7', fontWeight: 700, display: 'inline-flex', alignItems: 'center', gap: '0.5rem' }}>
                  <Save size={16} /> {editRecord ? 'Update User Account' : 'Save User Account'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* 2. INSPECT DETAILS MODAL */}
      {viewRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '500px', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0f172a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#38bdf8" /> User Account Details (#{viewRecord.id})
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete User Account?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete user account <strong>"@{deleteRecord.username}"</strong> (ID #{deleteRecord.id})?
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
