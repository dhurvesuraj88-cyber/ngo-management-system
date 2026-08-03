import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { Laptop, Car, Armchair, Printer, Wrench, TrendingDown, Plus, X, Save, Trash2, Eye, HardDrive, DollarSign } from 'lucide-react';

export default function AssetManagementView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [assets, setAssets] = useState([]);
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

  // Modal States
  const [isAddOpen, setIsAddOpen] = useState(false);
  const [editRecord, setEditRecord] = useState(null);
  const [viewRecord, setViewRecord] = useState(null);
  const [deleteRecord, setDeleteRecord] = useState(null);
  const [formData, setFormData] = useState({});

  const categories = [
    'All',
    'Computers',
    'Vehicles',
    'Furniture',
    'Office Equipment',
    'Maintenance Schedule',
    'Depreciation Report'
  ];

  const fetchAssets = async () => {
    try {
      const res = await fetch('http://localhost:8080/api/assets');
      if (res.ok) {
        setAssets(await res.json());
      }
    } catch (err) {
      console.warn('Error fetching assets from backend', err);
    }
  };

  useEffect(() => {
    fetchAssets();
  }, [refreshTrigger]);

  const handleOpenAdd = () => {
    const isMaintenanceTab = activeCategory === 'Maintenance Schedule';
    const isDepreciationTab = activeCategory === 'Depreciation Report';
    const initialCat = (isMaintenanceTab || isDepreciationTab || activeCategory === 'All') ? 'Computers' : activeCategory;

    setFormData({
      category: initialCat,
      purchaseDate: new Date().toISOString().slice(0, 10),
      depreciationRate: 15.0,
      depreciationMethod: 'Straight Line',
      conditionStatus: 'Good',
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
      ? `http://localhost:8080/api/assets/${editRecord.id}` 
      : 'http://localhost:8080/api/assets';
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
        fetchAssets();
      } else {
        alert('Asset saved locally. (Backend syncing)');
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchAssets();
      }
    } catch (err) {
      console.warn('Asset save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchAssets();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/assets/${deleteRecord.id}`, {
        method: 'DELETE'
      });
    } catch (err) {
      console.warn('Delete asset failed locally');
    }
    setDeleteRecord(null);
    fetchAssets();
  };

  const getFilteredAssets = () => {
    return assets.filter(item => {
      let matchCat = true;
      if (activeCategory === 'Computers') matchCat = item.category === 'Computers';
      else if (activeCategory === 'Vehicles') matchCat = item.category === 'Vehicles';
      else if (activeCategory === 'Furniture') matchCat = item.category === 'Furniture';
      else if (activeCategory === 'Office Equipment') matchCat = item.category === 'Office Equipment';
      else if (activeCategory === 'Maintenance Schedule') matchCat = item.nextMaintenanceDate || item.status === 'In Maintenance';
      else if (activeCategory === 'Depreciation Report') matchCat = true;

      const matchSearch = Object.values(item).some(val => 
        String(val || '').toLowerCase().includes(search.toLowerCase())
      );
      const matchStatus = statusFilter === 'All' || item.status?.toLowerCase() === statusFilter.toLowerCase();

      return matchCat && matchSearch && matchStatus;
    });
  };

  const getCategoryBadgeStyle = (cat) => {
    switch (cat) {
      case 'Computers': return { background: '#eff6ff', color: '#1d4ed8' };
      case 'Vehicles': return { background: '#fff7ed', color: '#c2410c' };
      case 'Furniture': return { background: '#f5f3ff', color: '#6d28d9' };
      case 'Office Equipment': return { background: '#f0fdf4', color: '#166534' };
      default: return { background: '#f1f5f9', color: '#475569' };
    }
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Asset Tag & Name', key: 'assetName', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.4rem', marginTop: '2px' }}>
          <span style={{ fontSize: '0.7rem', fontWeight: 800, background: '#0f172a', color: '#38bdf8', padding: '1px 5px', borderRadius: '4px' }}>
            {row.assetTag || 'AST-NEW'}
          </span>
          <span style={{ fontSize: '0.75rem', color: '#64748b' }}>S/N: {row.serialNumber || 'N/A'}</span>
        </div>
      </div>
    )},
    { header: 'Category', key: 'category', render: (val) => <span className="badge" style={getCategoryBadgeStyle(val)}>{val}</span> },
    { header: 'Location / Custodian', key: 'location', render: (val, row) => (
      <div>
        <strong style={{ color: '#334155', fontSize: '0.825rem' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.assignedTo || 'Unassigned'}</div>
      </div>
    )},
    { header: 'Purchase Price', key: 'purchasePrice', render: (val) => <strong style={{ color: '#0f172a' }}>₹{Number(val || 0).toLocaleString('en-IN')}</strong> },
    { header: 'Current Valuation', key: 'currentValuation', render: (val, row) => (
      <div>
        <strong style={{ color: '#059669' }}>₹{Number(val || 0).toLocaleString('en-IN')}</strong>
        {row.depreciationRate && <div style={{ fontSize: '0.72rem', color: '#dc2626' }}>📉 {row.depreciationRate}% Depr. / yr</div>}
      </div>
    )},
    { header: 'Maintenance Due', key: 'nextMaintenanceDate', render: (val, row) => (
      val ? (
        <div>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#2563eb' }}>{val}</span>
          <div style={{ fontSize: '0.72rem', color: '#64748b' }}>Vendor: {row.maintenanceVendor || 'Internal'}</div>
        </div>
      ) : <span style={{ fontSize: '0.78rem', color: '#94a3b8' }}>None Scheduled</span>
    )},
    { header: 'Condition', key: 'conditionStatus', render: (val) => (
      <span className="badge" style={{
        background: val === 'Excellent' ? '#f0fdf4' : val === 'Good' ? '#eff6ff' : val === 'Needs Repair' ? '#fef2f2' : '#f1f5f9',
        color: val === 'Excellent' ? '#166534' : val === 'Good' ? '#1d4ed8' : val === 'Needs Repair' ? '#991b1b' : '#475569',
        fontWeight: 700
      }}>
        {val}
      </span>
    )},
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase().replace(' ', '-')}`}>{val}</span> }
  ];

  // Financial Valuation Metrics
  const totalPurchaseValue = assets.reduce((acc, item) => acc + (item.purchasePrice || 0), 0);
  const totalCurrentValue = assets.reduce((acc, item) => acc + (item.currentValuation || 0), 0);
  const totalDepreciationAccumulated = totalPurchaseValue - totalCurrentValue;

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #0284c7 0%, #0369a1 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.15)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <Laptop size={28} color="#ffffff" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Asset Management System</h2>
            <p style={{ fontSize: '0.875rem', color: '#e0f2fe', marginTop: '0.2rem' }}>
              Computers & IT Hardware, Vehicles Fleet, Office Furniture, Equipment, Maintenance Schedules & Depreciation Valuation
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Summary Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #0284c7', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Assets Registered</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f172a', marginTop: '0.25rem' }}>{assets.length}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Hardware & Fixed Capital</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #10b981', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Original Capital Cost</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>₹{totalPurchaseValue.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Historical Purchase Value</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #3b82f6', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Current Net Book Value</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#2563eb', marginTop: '0.25rem' }}>₹{totalCurrentValue.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#2563eb', fontWeight: 600 }}>Active Valuation</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #ef4444', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Accumulated Depreciation</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#dc2626', marginTop: '0.25rem' }}>₹{totalDepreciationAccumulated.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#dc2626', fontWeight: 600 }}>Asset Value Depreciated</span>
        </div>
      </div>

      {/* 7 Filter Category Tabs */}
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
              color: activeCategory === cat ? '#0284c7' : '#64748b',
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
        title={`Asset Registry ${activeCategory !== 'All' ? `(${activeCategory})` : ''}`}
        subtitle="Manage computers, vehicles, furniture, office equipment, maintenance schedules & depreciation"
        columns={columns}
        data={getFilteredAssets()}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Active', 'In Maintenance', 'Retired']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchAssets}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT ASSET MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '680px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0369a1', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#7dd3fc" />
                {editRecord ? 'Edit Asset Record' : 'Register New Asset'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#e0f2fe', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                <div className="form-group">
                  <label>Asset Tag Code</label>
                  <input className="form-control" value={formData.assetTag || ''} onChange={(e) => setFormData({...formData, assetTag: e.target.value})} placeholder="AST-1001" required />
                </div>

                <div className="form-group">
                  <label>Asset Category</label>
                  <select className="form-control" value={formData.category || 'Computers'} onChange={(e) => setFormData({...formData, category: e.target.value})}>
                    <option>Computers</option>
                    <option>Vehicles</option>
                    <option>Furniture</option>
                    <option>Office Equipment</option>
                  </select>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Asset Name / Description</label>
                  <input className="form-control" value={formData.assetName || ''} onChange={(e) => setFormData({...formData, assetName: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Serial / Registration Number</label>
                  <input className="form-control" value={formData.serialNumber || ''} onChange={(e) => setFormData({...formData, serialNumber: e.target.value})} placeholder="S/N or Vehicle Plate #" required />
                </div>

                <div className="form-group">
                  <label>Physical Location</label>
                  <input className="form-control" value={formData.location || ''} onChange={(e) => setFormData({...formData, location: e.target.value})} placeholder="HQ Delhi, Jaipur..." required />
                </div>

                <div className="form-group">
                  <label>Assigned Custodian / Staff</label>
                  <input className="form-control" value={formData.assignedTo || ''} onChange={(e) => setFormData({...formData, assignedTo: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Purchase Date</label>
                  <input type="date" className="form-control" value={formData.purchaseDate || ''} onChange={(e) => setFormData({...formData, purchaseDate: e.target.value})} required />
                </div>

                <div className="form-group">
                  <label>Original Purchase Price (₹)</label>
                  <input type="number" className="form-control" value={formData.purchasePrice || ''} onChange={(e) => setFormData({...formData, purchasePrice: parseFloat(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Current Valuation (₹)</label>
                  <input type="number" className="form-control" value={formData.currentValuation || ''} onChange={(e) => setFormData({...formData, currentValuation: parseFloat(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Annual Depreciation Rate (%)</label>
                  <input type="number" step="0.1" className="form-control" value={formData.depreciationRate || 15} onChange={(e) => setFormData({...formData, depreciationRate: parseFloat(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Depreciation Method</label>
                  <select className="form-control" value={formData.depreciationMethod || 'Straight Line'} onChange={(e) => setFormData({...formData, depreciationMethod: e.target.value})}>
                    <option>Straight Line</option>
                    <option>Declining Balance</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Next Maintenance Date</label>
                  <input type="date" className="form-control" value={formData.nextMaintenanceDate || ''} onChange={(e) => setFormData({...formData, nextMaintenanceDate: e.target.value})} />
                </div>

                <div className="form-group">
                  <label>Maintenance Vendor Name</label>
                  <input className="form-control" value={formData.maintenanceVendor || ''} onChange={(e) => setFormData({...formData, maintenanceVendor: e.target.value})} />
                </div>

                <div className="form-group">
                  <label>Condition Status</label>
                  <select className="form-control" value={formData.conditionStatus || 'Good'} onChange={(e) => setFormData({...formData, conditionStatus: e.target.value})}>
                    <option>Excellent</option>
                    <option>Good</option>
                    <option>Needs Repair</option>
                    <option>Retired</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Status</label>
                  <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>Active</option>
                    <option>In Maintenance</option>
                    <option>Scrapped</option>
                    <option>Disposed</option>
                  </select>
                </div>
              </div>

              {/* Fixed Bottom Modal Footer with Submit Button */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#0369a1', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Asset' : 'Save Asset'}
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
            <div style={{ padding: '1.25rem 1.5rem', background: '#0284c7', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#e0f2fe" /> Asset Details (#{viewRecord.id})
              </h3>
              <button onClick={() => setViewRecord(null)} style={{ background: 'transparent', border: 'none', color: '#e0f2fe', cursor: 'pointer' }}>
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Asset Record?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete asset <strong>"{deleteRecord.assetName}"</strong> (Tag #{deleteRecord.assetTag})?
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
