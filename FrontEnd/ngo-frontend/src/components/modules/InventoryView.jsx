import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { Package, ArrowUpRight, ArrowDownLeft, Shirt, Wrench, Plus, X, Save, Eye, Trash2, ShieldCheck, Warehouse } from 'lucide-react';

export default function InventoryView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [items, setItems] = useState([]);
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

  const fetchInventory = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/inventory?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        setItems(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for inventory", err);
    }
  };

  useEffect(() => {
    fetchInventory();
  }, [search, statusFilter, refreshTrigger]);

  const handleOpenAdd = () => {
    setFormData({
      category: 'Clothes & Apparels', // Default selector includes Clothes
      unit: 'Sets',
      quantity: 100,
      estimatedValue: 50000.0,
      warehouse: 'Central Warehouse - Delhi',
      status: 'In Stock',
      issuedQuantity: 0,
      returnedQuantity: 0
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
      ? `http://localhost:8080/api/inventory/${editRecord.id}` 
      : 'http://localhost:8080/api/inventory';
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
        fetchInventory();
      } else {
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        fetchInventory();
      }
    } catch (err) {
      console.warn('Inventory save API error', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      fetchInventory();
    }
  };

  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    try {
      await fetch(`http://localhost:8080/api/inventory/${deleteRecord.id}`, { method: 'DELETE' });
    } catch (err) {
      console.warn('Delete inventory error');
    }
    setDeleteRecord(null);
    fetchInventory();
  };

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Item Name & Category', key: 'itemName', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div>
          <span className="badge" style={{ background: '#f1f5f9', color: '#0f766e', fontWeight: 700, fontSize: '0.72rem', marginTop: '2px' }}>
            {row.category}
          </span>
        </div>
      </div>
    )},
    { header: 'Quantity On Hand', key: 'quantity', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a', fontSize: '0.9rem' }}>{val} {row.unit || 'Units'}</strong>
        <div style={{ fontSize: '0.72rem', color: '#64748b' }}> Depot: {row.warehouse}</div>
      </div>
    )},
    { header: 'Stock Issue Log', key: 'issuedQuantity', render: (val, row) => (
      <div>
        <div style={{ fontSize: '0.78rem', color: '#2563eb', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.2rem' }}>
          <ArrowUpRight size={13} /> Issued: {val || 0} {row.unit || 'Units'}
        </div>
        {row.issuedTo && <div style={{ fontSize: '0.72rem', color: '#64748b' }}>Target: {row.issuedTo}</div>}
      </div>
    )},
    { header: 'Stock Return Log', key: 'returnedQuantity', render: (val, row) => (
      <div>
        <div style={{ fontSize: '0.78rem', color: '#059669', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.2rem' }}>
          <ArrowDownLeft size={13} /> Returned: {val || 0} {row.unit || 'Units'}
        </div>
        {row.returnCondition && <div style={{ fontSize: '0.72rem', color: '#64748b' }}>Cond: {row.returnCondition}</div>}
      </div>
    )},
    { header: 'Est. Total Value', key: 'estimatedValue', render: (val) => <strong style={{ color: '#059669' }}>₹{(val || 0).toLocaleString('en-IN')}</strong> },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'in-stock').toLowerCase().replace(' ', '-')}`}>{val}</span> }
  ];

  // Metrics
  const totalItems = items.length;
  const totalQuantity = items.reduce((acc, i) => acc + (i.quantity || 0), 0);
  const totalIssued = items.reduce((acc, i) => acc + (i.issuedQuantity || 0), 0);
  const totalReturned = items.reduce((acc, i) => acc + (i.returnedQuantity || 0), 0);
  const totalValue = items.reduce((acc, i) => acc + (i.estimatedValue || 0), 0);

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #0f766e 0%, #115e59 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <Package size={28} color="#99f6e4" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Inventory & Stock Management Portal</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Clothes & Apparels, Equipments, Laptops, Medical Kits & complete Stock Issue & Return tracking
            </p>
          </div>
        </div>
      </div>

      {/* Metrics Cards */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        <div className="card" style={{ borderLeft: '4px solid #0f766e', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Stock Items</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0f766e', marginTop: '0.25rem' }}>{totalItems}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>{totalQuantity.toLocaleString('en-IN')} Total Units</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #2563eb', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Stock Issued</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#1d4ed8', marginTop: '0.25rem' }}>{totalIssued.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#1d4ed8', fontWeight: 600 }}>Dispatched to Campaigns</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #059669', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Stock Returned</span>
          <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>{totalReturned.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#059669', fontWeight: 600 }}>Returned to Warehouses</span>
        </div>

        <div className="card" style={{ borderLeft: '4px solid #d97706', padding: '1.25rem' }}>
          <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Est. Total Inventory Value</span>
          <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#d97706', marginTop: '0.25rem' }}>₹{totalValue.toLocaleString('en-IN')}</h3>
          <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>Asset Inventory Valuation</span>
        </div>
      </div>

      {/* Main Data Table */}
      <DataTable
        title="Inventory & Stock Master Registry"
        subtitle="Manage clothes, equipments, laptops, medical kits, stock issue dispatching & return tracking"
        columns={columns}
        data={items}
        onView={setViewRecord}
        onEdit={isReadOnly ? null : handleOpenEdit}
        onDelete={isReadOnly ? null : setDeleteRecord}
        onAdd={isReadOnly ? null : handleOpenAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'In Stock', 'Low Stock', 'Distributed']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchInventory}
        isReadOnly={isReadOnly}
      />

      {/* 1. ADD / EDIT STOCK ITEM MODAL */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '720px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0f766e', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#99f6e4" />
                {editRecord ? 'Edit Stock Item Record' : 'Add New Inventory & Stock Item'}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                
                {/* 1. BASIC ITEM DETAILS */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#0f766e', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Package size={16} color="#0f766e" /> 1. Basic Stock Item Details
                  </h4>
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Item Name</label>
                  <input className="form-control" value={formData.itemName || ''} onChange={(e) => setFormData({...formData, itemName: e.target.value})} placeholder="e.g. Winter Blankets & Clothes Batch" required />
                </div>

                {/* CATEGORY DROPDOWN WITH CLOTHES & EQUIPMENTS */}
                <div className="form-group">
                  <label>Category (Includes Clothes & Equipments)</label>
                  <select className="form-control" value={formData.category || 'Clothes & Apparels'} onChange={(e) => setFormData({...formData, category: e.target.value})} required>
                    <option value="Clothes & Apparels">👕 Clothes & Apparels</option>
                    <option value="Equipments">⚙️ Equipments</option>
                    <option value="Laptops & IT">💻 Laptops & IT</option>
                    <option value="Medical Kits">🩺 Medical Kits</option>
                    <option value="Educational Kits">📚 Educational Kits</option>
                    <option value="Food & Ration Packs">🌾 Food & Ration Packs</option>
                    <option value="Furniture">🪑 Furniture</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Quantity On Hand</label>
                  <input type="number" className="form-control" value={formData.quantity || ''} onChange={(e) => setFormData({...formData, quantity: parseInt(e.target.value)})} required />
                </div>

                <div className="form-group">
                  <label>Unit of Measure</label>
                  <select className="form-control" value={formData.unit || 'Units'} onChange={(e) => setFormData({...formData, unit: e.target.value})}>
                    <option>Units</option>
                    <option>Sets</option>
                    <option>Boxes</option>
                    <option>Packs</option>
                    <option>Kgs</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Estimated Total Valuation (₹)</label>
                  <input type="number" className="form-control" value={formData.estimatedValue || ''} onChange={(e) => setFormData({...formData, estimatedValue: parseFloat(e.target.value)})} required />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Warehouse / Storage Depot</label>
                  <input className="form-control" value={formData.warehouse || ''} onChange={(e) => setFormData({...formData, warehouse: e.target.value})} placeholder="e.g. Central Warehouse - Delhi" required />
                </div>

                {/* 2. STOCK ISSUE FIELDS */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#2563eb', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <ArrowUpRight size={16} color="#2563eb" /> 2. Stock Issue & Dispatch Tracking
                  </h4>
                </div>

                <div className="form-group">
                  <label>Issued Quantity</label>
                  <input type="number" className="form-control" value={formData.issuedQuantity || 0} onChange={(e) => setFormData({...formData, issuedQuantity: parseInt(e.target.value)})} placeholder="0" />
                </div>

                <div className="form-group">
                  <label>Issued To (Campaign / Project / Team)</label>
                  <input className="form-control" value={formData.issuedTo || ''} onChange={(e) => setFormData({...formData, issuedTo: e.target.value})} placeholder="e.g. Flood Relief Campaign Bihar" />
                </div>

                <div className="form-group" style={{ gridColumn: 'span 2' }}>
                  <label>Stock Issue Date</label>
                  <input type="date" className="form-control" value={formData.issueDate || ''} onChange={(e) => setFormData({...formData, issueDate: e.target.value})} />
                </div>

                {/* 3. STOCK RETURN FIELDS */}
                <div style={{ gridColumn: 'span 2', borderBottom: '1px solid #e2e8f0', paddingBottom: '0.4rem', marginTop: '0.5rem' }}>
                  <h4 style={{ fontSize: '0.95rem', fontWeight: 700, color: '#059669', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <ArrowDownLeft size={16} color="#059669" /> 3. Stock Return & Condition Tracking
                  </h4>
                </div>

                <div className="form-group">
                  <label>Returned Quantity</label>
                  <input type="number" className="form-control" value={formData.returnedQuantity || 0} onChange={(e) => setFormData({...formData, returnedQuantity: parseInt(e.target.value)})} placeholder="0" />
                </div>

                <div className="form-group">
                  <label>Stock Return Date</label>
                  <input type="date" className="form-control" value={formData.returnDate || ''} onChange={(e) => setFormData({...formData, returnDate: e.target.value})} />
                </div>

                <div className="form-group">
                  <label>Returned Stock Condition</label>
                  <select className="form-control" value={formData.returnCondition || 'Good Condition'} onChange={(e) => setFormData({...formData, returnCondition: e.target.value})}>
                    <option>Good Condition</option>
                    <option>Minor Wear & Tear</option>
                    <option>Damaged / Repair Needed</option>
                    <option>Unusable / Written Off</option>
                  </select>
                </div>

                <div className="form-group">
                  <label>Stock Status</label>
                  <select className="form-control" value={formData.status || 'In Stock'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                    <option>In Stock</option>
                    <option>Low Stock</option>
                    <option>Distributed</option>
                  </select>
                </div>

              </div>

              {/* Fixed Bottom Modal Footer */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#0f766e', display: 'inline-flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <Save size={16} /> {editRecord ? 'Update Stock Item' : 'Save Stock Item'}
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
            <div style={{ padding: '1.25rem 1.5rem', background: '#0f766e', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#99f6e4" /> Stock Profile (#{viewRecord.id})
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete Stock Item Record?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete stock item <strong>"{deleteRecord.itemName}"</strong> (ID #{deleteRecord.id})?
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
