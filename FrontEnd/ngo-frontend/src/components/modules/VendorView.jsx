import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { Truck, ShoppingBag, Receipt, Star, Plus, X, Save, Eye, Trash2, ShieldCheck, CheckCircle2, DollarSign, Building } from 'lucide-react';

export default function VendorView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [vendors, setVendors] = useState([]);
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

  const fetchVendors = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/vendors?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setVendors(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for vendors", err);
    }
  };

  useEffect(() => {
    fetchVendors();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    const timestamp = Date.now().toString().slice(-3);
    setFormData({
      vendorCode: `VND-2026-${timestamp}`,
      category: 'IT Hardware & Laptops',
      status: 'Active',
      poNumber: `PO-2026-${timestamp}`,
      poDate: new Date().toISOString().slice(0, 10),
      poAmount: 150000.0,
      poStatus: 'Issued',
      poDetails: 'Procurement of Student Laptops & IT Accessories',
      invoiceNumber: `INV-${timestamp}`,
      totalBillAmount: 150000.0,
      paidAmount: 100000.0,
      pendingAmount: 50000.0,
      paymentStatus: 'Partially Paid',
      paymentMode: 'Bank Transfer',
      performanceRating: 'Excellent',
      deliveryTimeliness: '98% On-Time Delivery Rate',
      qualityScore: '100% Quality Verified'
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
      ? `http://localhost:8080/api/vendors/${editRecord.id}` 
      : 'http://localhost:8080/api/vendors';
    const method = isUpdating ? 'PUT' : 'POST';

    const pending = Math.max(0, (formData.totalBillAmount || 0) - (formData.paidAmount || 0));
    const payload = {
      ...formData,
      pendingAmount: pending,
      paymentStatus: pending === 0 ? 'Paid' : (formData.paidAmount > 0 ? 'Partially Paid' : 'Pending Payment')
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
        fetchVendors();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchVendors();
      }
    } catch (err) {
      console.warn('Vendor save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchVendors();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/vendors/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete vendor error');
    }
    setDeleteRecord(null);
    fetchVendors();
  };

  const getPerformanceBadge = (rating) => {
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
    { header: 'Vendor Registration & GST', key: 'name', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#0f766e', fontWeight: 700 }}>🆔 Code: {row.vendorCode || 'VND-2026-101'}</div>
        <div style={{ fontSize: '0.72rem', color: '#64748b' }}>GSTIN: {row.gstNumber || 'N/A'} • {row.category}</div>
      </div>
    )},
    { header: 'Purchase Order (PO)', key: 'poNumber', render: (val, row) => (
      <div>
        <strong style={{ color: '#2563eb', fontSize: '0.8rem' }}>📦 {val || 'PO-2026-501'}</strong>
        <div style={{ fontSize: '0.72rem', color: '#0f172a', fontWeight: 600 }}>Amount: ₹{(row.poAmount || 0).toLocaleString('en-IN')}</div>
        <div style={{ fontSize: '0.7rem', color: '#64748b' }}>Status: {row.poStatus || 'Issued'}</div>
      </div>
    )},
    { header: 'Bills & Payment Audit', key: 'totalBillAmount', render: (val, row) => (
      <div>
        <div style={{ fontWeight: 700, color: '#059669', fontSize: '0.82rem' }}>
          Bill: ₹{(val || 0).toLocaleString('en-IN')}
        </div>
        <div style={{ fontSize: '0.72rem', color: '#2563eb' }}>Paid: ₹{(row.paidAmount || 0).toLocaleString('en-IN')}</div>
        <div style={{ fontSize: '0.7rem', color: (row.pendingAmount || 0) > 0 ? '#dc2626' : '#059669', fontWeight: 700 }}>
          Pending: ₹{(row.pendingAmount || 0).toLocaleString('en-IN')}
        </div>
      </div>
    )},
    { header: 'Performance Rating', key: 'performanceRating', render: (val, row) => (
      <div>
        {getPerformanceBadge(val || 'Good')}
        <div style={{ fontSize: '0.7rem', color: '#64748b', marginTop: '2px' }}>{row.deliveryTimeliness || 'On-Time Verified'}</div>
      </div>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  // Metrics
  const totalVendors = vendors.length;
  const activeCount = vendors.filter(v => v.status === 'Active' || v.status === 'Preferred').length;
  const totalPoValue = vendors.reduce((acc, v) => acc + (v.poAmount || 0), 0);
  const totalPaid = vendors.reduce((acc, v) => acc + (v.paidAmount || 0), 0);
  const totalPending = vendors.reduce((acc, v) => acc + (v.pendingAmount || 0), 0);

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #0284c7 0%, #0369a1 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <Truck size={28} color="#bae6fd" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Vendor Management & Procurement Portal</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Vendor registration, GST compliance, purchase orders (POs), bills & payment accounting, and vendor performance ratings
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #0284c7', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Registered Vendors</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0369a1', marginTop: '0.25rem' }}>{totalVendors}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>{activeCount} Active & Preferred</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Purchase Orders Value</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#1d4ed8', marginTop: '0.25rem' }}>₹{totalPoValue.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Total PO Procurement</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #059669', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Bills Paid to Vendors</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>₹{totalPaid.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#059669', fontWeight: 600 }}>Settled Invoices</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #dc2626', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Pending Vendor Bills</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#dc2626', marginTop: '0.25rem' }}>₹{totalPending.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#dc2626', fontWeight: 600 }}>Outstanding Balance</span>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="Vendor Master Directory & Accounting Ledger"
        subtitle="Manage vendor registration codes, purchase orders, tax invoices, payment statuses & performance ratings"
        columns={columns}
        data={vendors}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Active', 'Preferred', 'Suspended']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchVendors}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT VENDOR MASTER MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '720px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0284c7', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#bae6fd" />
                {editRecord ? 'Edit Vendor Management Record' : 'Register New Vendor'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                
                {/* 1. VENDOR REGISTRATION */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0284c7', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Building size={16} color="#0369a1" /> 1. Vendor Registration & GST Details
                  </h4>
                </div>

                <div className="form-group">
                  <label>Vendor Business Name</label>
                  <input className="form-control" value={formData.name || ''} onChange={(e) => setFormData({...formData, name: e.target.value})} placeholder="e.g. Lenovo India Pvt Ltd" required />
                </div>

                <div className="form-group">
                  <label>Vendor Registration Code</label>
                  <input className="form-control" value={formData.vendorCode || ''} onChange={(e) => setFormData({...formData, vendorCode: e.target.value})} placeholder="VND-2026-101" required />
                </div>

                <div className="form-group">
                  <label>Category / Specialization</label>
                  <select className="form-control" value={formData.category || 'IT Hardware & Laptops'} onChange={(e) => setFormData({...formData, category: e.target.value})}>
                    <option>IT Hardware & Laptops</option>
                    <option>Medical Supplies & Kits</option>
                    <option>Printing & Media</option>
                    <option>Catering & Food Supplies</option>
                    <option>Transport & Logistics</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>GSTIN Number</label>
                  <input className="form-control" value={formData.gstNumber || ''} onChange={(e) => setFormData({...formData, gstNumber: e.target.value})} placeholder="07AAAAA0000A1Z5" required />
                </div>

                <div className="form-group">
                  <label>Contact Person Name</label>
                  <input className="form-control" value={formData.contactPerson || ''} onChange={(e) => setFormData({...formData, contactPerson: e.target.value})} placeholder="e.g. Rajesh Sharma" required />
                </div>

                <div className="form-group">
                  <label>Phone Number</label>
                  <input className="form-control" value={formData.phone || ''} onChange={(e) => setFormData({...formData, phone: e.target.value})} placeholder="+91 9811223344" required />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Email Address</label>
                  <input type="email" className="form-control" value={formData.email || ''} onChange={(e) => setFormData({...formData, email: e.target.value})} placeholder="vendor@company.com" required />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Registered Address</label>
                  <input className="form-control" value={formData.address || ''} onChange={(e) => setFormData({...formData, address: e.target.value})} placeholder="Full registered business address" />
                </div>

                {/* 2. PURCHASE ORDERS (POs) */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0284c7', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <ShoppingBag size={16} color="#2563eb" /> 2. Purchase Orders (POs)
                  </h4>
                </div>

                <div className="form-group">
                  <label>Purchase Order Number</label>
                  <input className="form-control" value={formData.poNumber || ''} onChange={(e) => setFormData({...formData, poNumber: e.target.value})} placeholder="PO-2026-501" />
                </div>

                <div className="form-group">
                  <label>PO Issuance Date</label>
                  <input type="date" className="form-control" value={formData.poDate || ''} onChange={(e) => setFormData({...formData, poDate: e.target.value})} />
                </div>

                <div className="form-group">
                  <label>Total PO Amount (₹)</label>
                  <input type="number" className="form-control" value={formData.poAmount || ''} onChange={(e) => setFormData({...formData, poAmount: parseFloat(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>PO Fulfillment Status</label>
                  <select className="form-control" value={formData.poStatus || 'Issued'} onChange={(e) => setFormData({...formData, poStatus: e.target.value})}>
                    <option>Issued</option>
                    <option>Fulfilled</option>
                    <option>Pending</option>
                    <option>Cancelled</option>
                  </select>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>PO Order Details & Line Items</label>
                  <input className="form-control" value={formData.poDetails || ''} onChange={(e) => setFormData({...formData, poDetails: e.target.value})} placeholder="Description of goods/services ordered..." />
                </div>

                {/* 3. BILLS & PAYMENTS */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0284c7', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Receipt size={16} color="#059669" /> 3. Bills & Payment Accounting
                  </h4>
                </div>

                <div className="form-group">
                  <label>Tax Invoice Number</label>
                  <input className="form-control" value={formData.invoiceNumber || ''} onChange={(e) => setFormData({...formData, invoiceNumber: e.target.value})} placeholder="INV-9912" />
                </div>

                <div className="form-group">
                  <label>Total Billed Amount (₹)</label>
                  <input type="number" className="form-control" value={formData.totalBillAmount || ''} onChange={(e) => setFormData({...formData, totalBillAmount: parseFloat(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Amount Paid to Date (₹)</label>
                  <input type="number" className="form-control" value={formData.paidAmount || ''} onChange={(e) => setFormData({...formData, paidAmount: parseFloat(e.target.value)})} />
                </div>

                <div className="form-group">
                  <label>Payment Mode</label>
                  <select className="form-control" value={formData.paymentMode || 'Bank Transfer'} onChange={(e) => setFormData({...formData, paymentMode: e.target.value})}>
                    <option>Bank Transfer</option>
                    <option>Cheque</option>
                    <option>NEFT / RTGS</option>
                    <option>UPI</option>
                  </select>
                </div>

                {/* 4. VENDOR PERFORMANCE RATING */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0284c7', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Star size={16} color="#d97706" /> 4. Vendor Performance Rating
                  </h4>
                </div>

                <div className="form-group">
                  <label>Performance Rating (Dropdown)</label>
                  <select className="form-control" value={formData.performanceRating || 'Excellent'} onChange={(e) => setFormData({...formData, performanceRating: e.target.value})}>
                    <option value="Excellent">⭐ Excellent</option>
                    <option value="Good">👍 Good</option>
                    <option value="Average">👌 Average</option>
                    <option value="Needs Improvement">⚠️ Needs Improvement</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Vendor Status</label>
                  <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Active</option>
                    <option>Preferred</option>
                    <option>Suspended</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Delivery Timeliness Metric</label>
                  <input className="form-control" value={formData.deliveryTimeliness || ''} onChange={(e) => setFormData({...formData, deliveryTimeliness: e.target.value})} placeholder="e.g. 98% On-Time Delivery Rate" />
                </div>

                <div className="form-group">
                  <label>Quality Inspection Score</label>
                  <input className="form-control" value={formData.qualityScore || ''} onChange={(e) => setFormData({...formData, qualityScore: e.target.value})} placeholder="e.g. 100% Quality Inspected" />
                </div>

              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#0284c7', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Vendor' : 'Save Vendor Profile'}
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
                <Eye size={18} color="#bae6fd" /> Vendor Profile (#{viewRecord.id})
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Vendor Profile?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete vendor <strong>"{deleteRecord.name}"</strong> (ID #{deleteRecord.id})?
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
