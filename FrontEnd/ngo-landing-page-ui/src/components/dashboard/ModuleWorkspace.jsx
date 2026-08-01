import React, { useState, useEffect } from 'react';
import {
  FaSearch,
  FaFilter,
  FaFileCsv,
  FaFileExcel,
  FaFilePdf,
  FaPlus,
  FaEye,
  FaEdit,
  FaTrash,
  FaTimes,
  FaSave,
  FaExclamationTriangle,
  FaLayerGroup,
  FaCheckCircle,
  FaSync
} from 'react-icons/fa';
import { exportToCSV, exportToExcel, exportToPDF } from '../../utils/exportUtils';
import { fetchModuleData, createModuleRecord, updateModuleRecord, deleteModuleRecord } from '../../services/apiService';
import { getInitialDataForModule, getColumnsForModule, getFormFieldsForModule } from './moduleConfig';
import './ModuleWorkspace.css';

const ModuleWorkspace = ({ activeModuleId }) => {
  const [records, setRecords] = useState([]);
  const [loading, setLoading] = useState(false);
  const [searchTerm, setSearchTerm] = useState('');
  const [statusFilter, setStatusFilter] = useState('ALL');
  const [categoryFilter, setCategoryFilter] = useState('ALL');

  // Modals state
  const [viewModalData, setViewModalData] = useState(null);
  const [editModalData, setEditModalData] = useState(null);
  const [isCreateModalOpen, setIsCreateModalOpen] = useState(false);
  const [deleteConfirmId, setDeleteConfirmId] = useState(null);

  // Form State for Create / Edit
  const [formData, setFormData] = useState({});

  const columns = getColumnsForModule(activeModuleId);
  const formFields = getFormFieldsForModule(activeModuleId);

  // Load dataset on module change
  useEffect(() => {
    loadData();
    setSearchTerm('');
    setStatusFilter('ALL');
    setCategoryFilter('ALL');
  }, [activeModuleId]);

  const loadData = async () => {
    setLoading(true);
    const initialFallback = getInitialDataForModule(activeModuleId);
    const endpoint = `/${activeModuleId}`;
    const data = await fetchModuleData(endpoint, initialFallback);
    setRecords(data);
    setLoading(false);
  };

  // Filter logic
  const filteredRecords = records.filter((rec) => {
    // Text search
    const matchesSearch = Object.values(rec).some((val) =>
      ("" + val).toLowerCase().includes(searchTerm.toLowerCase())
    );

    // Status filter
    const matchesStatus =
      statusFilter === 'ALL' ||
      (rec.status && rec.status.toUpperCase() === statusFilter.toUpperCase());

    // Category filter
    const matchesCategory =
      categoryFilter === 'ALL' ||
      (rec.category && rec.category.toUpperCase() === categoryFilter.toUpperCase()) ||
      (rec.role && rec.role.toUpperCase() === categoryFilter.toUpperCase());

    return matchesSearch && matchesStatus && matchesCategory;
  });

  const getRecordKey = (r) => {
    if (!r) return null;
    return r.id || r.vendorId || r.csrId || r.docId || r.ticketId || r.donorId || r.beneficiaryId || r.volunteerId || r.empId || r.projId || r.eventId || r.itemCode || r.voucherId || r.txnId;
  };

  const isSameRecord = (r1, r2) => {
    if (!r1 || !r2) return false;
    if (r1.id !== undefined && r2.id !== undefined && String(r1.id) === String(r2.id)) return true;
    const k1 = getRecordKey(r1);
    const k2 = getRecordKey(r2);
    return k1 && k2 && String(k1) === String(k2);
  };

  // Action handlers
  const handleOpenView = (record) => {
    setViewModalData(record);
  };

  const handleOpenEdit = (record) => {
    setEditModalData(record);
    setFormData({ ...record });
  };

  const handleOpenCreate = () => {
    const initialForm = {};
    formFields.forEach((field) => {
      initialForm[field.name] = field.defaultValue || '';
    });
    setFormData(initialForm);
    setIsCreateModalOpen(true);
  };

  const handleFormChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
  };

  const handleSaveCreate = async (e) => {
    e.preventDefault();
    const endpoint = `/${activeModuleId}`;
    const preparedData = { ...formData };
    if (!preparedData.id) preparedData.id = Date.now();

    if (activeModuleId === 'vendors' && !preparedData.vendorId) preparedData.vendorId = 'VND-' + Math.floor(100 + Math.random() * 900);
    if (activeModuleId === 'csr' && !preparedData.csrId) preparedData.csrId = 'CSR-' + Math.floor(100 + Math.random() * 900);
    if (activeModuleId === 'documents' && !preparedData.docId) preparedData.docId = 'DOC-' + Math.floor(100 + Math.random() * 900);
    if (activeModuleId === 'complaints' && !preparedData.ticketId) preparedData.ticketId = 'TCK-' + Math.floor(100 + Math.random() * 900);
    if (activeModuleId === 'profile' && !preparedData.registrationNo) preparedData.registrationNo = 'REG-SANWAAD-2026/BR' + Math.floor(10 + Math.random() * 90);
    if (activeModuleId === 'dashboard' && !preparedData.id) preparedData.id = 'ACT-' + Math.floor(100 + Math.random() * 900);

    const newRecord = await createModuleRecord(endpoint, preparedData, records);
    const finalRecord = { ...preparedData, ...newRecord };
    setRecords([finalRecord, ...records]);
    setIsCreateModalOpen(false);
  };

  const handleSaveEdit = async (e) => {
    e.preventDefault();
    const endpoint = `/${activeModuleId}`;
    const recKey = getRecordKey(editModalData);
    const updated = await updateModuleRecord(endpoint, recKey, formData);
    const mergedRecord = { ...editModalData, ...formData, ...updated };

    setRecords((prevRecords) =>
      prevRecords.map((r) => (isSameRecord(r, editModalData) ? mergedRecord : r))
    );
    setEditModalData(null);
  };

  const handleDeleteConfirm = async () => {
    if (!deleteConfirmId) return;
    const endpoint = `/${activeModuleId}`;
    const targetObj = typeof deleteConfirmId === 'object' ? deleteConfirmId : { id: deleteConfirmId };
    const recKey = getRecordKey(targetObj);
    await deleteModuleRecord(endpoint, recKey);
    setRecords((prevRecords) => prevRecords.filter((r) => !isSameRecord(r, targetObj)));
    setDeleteConfirmId(null);
  };

  // Export handlers
  const handleExportCSV = () => {
    exportToCSV(`SANWAAD_${activeModuleId.toUpperCase()}`, filteredRecords);
  };

  const handleExportExcel = () => {
    exportToExcel(`SANWAAD_${activeModuleId.toUpperCase()}`, filteredRecords);
  };

  const handleExportPDF = () => {
    const title = activeModuleId.toUpperCase().replace('_', ' ');
    exportToPDF(title, filteredRecords);
  };

  return (
    <div className="module-workspace-container">
      {/* Top Filter & Toolbar Bar */}
      <div className="workspace-action-bar">
        {/* Search Input */}
        <div className="search-box-wrapper">
          <FaSearch className="search-icon" />
          <input
            type="text"
            className="search-input"
            placeholder={`Search ${activeModuleId} records...`}
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
          {searchTerm && (
            <button className="clear-search" onClick={() => setSearchTerm('')}>
              <FaTimes />
            </button>
          )}
        </div>

        {/* Filters & Actions */}
        <div className="toolbar-controls-right">
          {/* Status Filter */}
          <div className="filter-dropdown">
            <FaFilter className="filter-icon" />
            <select value={statusFilter} onChange={(e) => setStatusFilter(e.target.value)}>
              <option value="ALL">All Status</option>
              <option value="ACTIVE">Active</option>
              <option value="PENDING">Pending</option>
              <option value="COMPLETED">Completed</option>
              <option value="INACTIVE">Inactive</option>
            </select>
          </div>

          {/* Export Buttons */}
          <div className="export-button-group">
            <button className="export-btn csv-btn" onClick={handleExportCSV} title="Export to CSV">
              <FaFileCsv /> CSV
            </button>
            <button className="export-btn excel-btn" onClick={handleExportExcel} title="Export to Excel">
              <FaFileExcel /> EXCEL
            </button>
            <button className="export-btn pdf-btn" onClick={handleExportPDF} title="Export to PDF">
              <FaFilePdf /> PDF
            </button>
          </div>

          {/* Add Record Button */}
          <button className="add-record-btn" onClick={handleOpenCreate}>
            <FaPlus /> Add New
          </button>
        </div>
      </div>

      {/* Main Table Section */}
      <div className="table-responsive-card">
        {loading ? (
          <div className="loading-state-box">
            <FaSync className="spin-loader" />
            <p>Loading module records...</p>
          </div>
        ) : filteredRecords.length === 0 ? (
          <div className="empty-state-box">
            <FaLayerGroup className="empty-icon" />
            <h3>No Records Found</h3>
            <p>Try adjusting search keywords or filters, or add a new record.</p>
          </div>
        ) : (
          <table className="sanwaad-data-table">
            <thead>
              <tr>
                <th>#</th>
                {columns.map((col) => (
                  <th key={col.key}>{col.label}</th>
                ))}
                <th className="text-center">Actions</th>
              </tr>
            </thead>
            <tbody>
              {filteredRecords.map((row, idx) => (
                <tr key={row.id || idx}>
                  <td>{idx + 1}</td>
                  {columns.map((col) => {
                    const value = row[col.key];
                    if (col.key === 'status') {
                      const statusUpper = ("" + value).toUpperCase();
                      let statusClass = 'badge-secondary';
                      if (statusUpper === 'ACTIVE' || statusUpper === 'COMPLETED' || statusUpper === 'APPROVED') statusClass = 'badge-success';
                      if (statusUpper === 'PENDING' || statusUpper === 'IN PROGRESS') statusClass = 'badge-warning';
                      if (statusUpper === 'INACTIVE' || statusUpper === 'CANCELLED') statusClass = 'badge-danger';
                      return (
                        <td key={col.key}>
                          <span className={`status-badge ${statusClass}`}>{value || 'ACTIVE'}</span>
                        </td>
                      );
                    }
                    return <td key={col.key}>{value !== undefined && value !== null ? "" + value : '-'}</td>;
                  })}
                  {/* Action Buttons in Every Module (View, Edit, Delete) */}
                  <td className="actions-cell">
                    <div className="action-buttons-wrapper">
                      <button
                        className="action-btn view-action-btn"
                        onClick={() => handleOpenView(row)}
                        title="View Details"
                      >
                        <FaEye />
                      </button>
                      <button
                        className="action-btn edit-action-btn"
                        onClick={() => handleOpenEdit(row)}
                        title="Edit Record"
                      >
                        <FaEdit />
                      </button>
                      <button
                        className="action-btn delete-action-btn"
                        onClick={() => setDeleteConfirmId(row)}
                        title="Delete Record"
                      >
                        <FaTrash />
                      </button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>

      {/* 1. View Record Modal */}
      {viewModalData && (
        <div className="modal-backdrop-custom" onClick={() => setViewModalData(null)}>
          <div className="modal-content-box" onClick={(e) => e.stopPropagation()}>
            <div className="modal-header-blue">
              <h3>
                <FaEye /> View Record Details
              </h3>
              <button className="modal-close-btn" onClick={() => setViewModalData(null)}>
                <FaTimes />
              </button>
            </div>
            <div className="modal-body-content">
              <div className="record-details-grid">
                {Object.entries(viewModalData).map(([k, v]) => (
                  <div key={k} className="detail-item-card">
                    <span className="detail-label">{k.replace(/([A-Z])/g, ' $1').toUpperCase()}</span>
                    <span className="detail-value">{v !== null && v !== undefined ? "" + v : '-'}</span>
                  </div>
                ))}
              </div>
            </div>
            <div className="modal-footer-bar">
              <button className="btn btn-secondary" onClick={() => setViewModalData(null)}>
                Close
              </button>
            </div>
          </div>
        </div>
      )}

      {/* 2. Create / Edit Form Modal */}
      {(isCreateModalOpen || editModalData) && (
        <div
          className="modal-backdrop-custom"
          onClick={() => {
            setIsCreateModalOpen(false);
            setEditModalData(null);
          }}
        >
          <div className="modal-content-box" onClick={(e) => e.stopPropagation()}>
            <div className="modal-header-blue">
              <h3>
                {editModalData ? <FaEdit /> : <FaPlus />}
                {editModalData ? ' Edit Record' : ' Create New Record'}
              </h3>
              <button
                className="modal-close-btn"
                onClick={() => {
                  setIsCreateModalOpen(false);
                  setEditModalData(null);
                }}
              >
                <FaTimes />
              </button>
            </div>
            <form onSubmit={editModalData ? handleSaveEdit : handleSaveCreate}>
              <div className="modal-body-content">
                <div className="form-fields-grid">
                  {formFields.map((field) => (
                    <div key={field.name} className="form-group">
                      <label>{field.label}</label>
                      {field.type === 'select' ? (
                        <select
                          name={field.name}
                          className="form-control"
                          value={formData[field.name] || ''}
                          onChange={handleFormChange}
                          required={field.required}
                        >
                          {field.options.map((opt) => (
                            <option key={opt} value={opt}>
                              {opt}
                            </option>
                          ))}
                        </select>
                      ) : field.type === 'textarea' ? (
                        <textarea
                          name={field.name}
                          className="form-control"
                          rows="3"
                          value={formData[field.name] || ''}
                          onChange={handleFormChange}
                          required={field.required}
                        />
                      ) : (
                        <input
                          type={field.type || 'text'}
                          name={field.name}
                          className="form-control"
                          value={formData[field.name] || ''}
                          onChange={handleFormChange}
                          required={field.required}
                        />
                      )}
                    </div>
                  ))}
                </div>
              </div>
              <div className="modal-footer-bar">
                <button
                  type="button"
                  className="btn btn-secondary"
                  onClick={() => {
                    setIsCreateModalOpen(false);
                    setEditModalData(null);
                  }}
                >
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary">
                  <FaSave /> Save Record
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* 3. Delete Confirmation Modal */}
      {deleteConfirmId && (
        <div className="modal-backdrop-custom" onClick={() => setDeleteConfirmId(null)}>
          <div className="modal-content-box delete-dialog" onClick={(e) => e.stopPropagation()}>
            <div className="delete-header">
              <FaExclamationTriangle className="warn-icon" />
              <h3>Confirm Record Deletion</h3>
            </div>
            <div className="delete-body">
              <p>Are you sure you want to delete this record? This operation cannot be undone.</p>
            </div>
            <div className="modal-footer-bar">
              <button className="btn btn-secondary" onClick={() => setDeleteConfirmId(null)}>
                Cancel
              </button>
              <button className="btn btn-danger" onClick={handleDeleteConfirm}>
                <FaTrash /> Yes, Delete
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default ModuleWorkspace;
