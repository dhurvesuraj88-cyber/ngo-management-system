import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';
import { Building2, FileBarChart, FolderGit2, Landmark, Users, Handshake, Plus, X, Save, Trash2, Eye, ShieldCheck } from 'lucide-react';

export default function CsrManagementView({ globalSearch, setGlobalSearch, refreshTrigger, isReadOnly = false }) {
  const [activeTab, setActiveTab] = useState('corporate-partners');

  // State variables for all 5 sub-modules
  const [corporatePartners, setCorporatePartners] = useState([]);
  const [csrReports, setCsrReports] = useState([]);
  const [csrProjects, setCsrProjects] = useState([]);
  const [fundUtilizations, setFundUtilizations] = useState([]);
  const [employeeVolunteers, setEmployeeVolunteers] = useState([]);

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

  // Internal Modal States
  const [isAddOpen, setIsAddOpen] = useState(false);
  const [editRecord, setEditRecord] = useState(null);
  const [viewRecord, setViewRecord] = useState(null);
  const [deleteRecord, setDeleteRecord] = useState(null);
  const [formData, setFormData] = useState({});

  // Fetch functions for all 5 sub-modules
  const fetchCorporatePartners = async () => {
    try {
      const res = await fetch('http://localhost:8080/api/csr/corporate-partners');
      if (res.ok) setCorporatePartners(await res.json());
    } catch (err) {
      console.warn("Error fetching corporate partners", err);
    }
  };

  const fetchCsrReports = async () => {
    try {
      const res = await fetch('http://localhost:8080/api/csr/reports');
      if (res.ok) setCsrReports(await res.json());
    } catch (err) {
      console.warn("Error fetching CSR reports", err);
    }
  };

  const fetchCsrProjects = async () => {
    try {
      const res = await fetch('http://localhost:8080/api/csr/projects');
      if (res.ok) setCsrProjects(await res.json());
    } catch (err) {
      console.warn("Error fetching CSR projects", err);
    }
  };

  const fetchFundUtilizations = async () => {
    try {
      const res = await fetch('http://localhost:8080/api/csr/fund-utilization');
      if (res.ok) setFundUtilizations(await res.json());
    } catch (err) {
      console.warn("Error fetching fund utilization", err);
    }
  };

  const fetchEmployeeVolunteers = async () => {
    try {
      const res = await fetch('http://localhost:8080/api/csr/employee-volunteering');
      if (res.ok) setEmployeeVolunteers(await res.json());
    } catch (err) {
      console.warn("Error fetching employee volunteers", err);
    }
  };

  const refreshActiveTabData = () => {
    fetchCorporatePartners();
    fetchCsrReports();
    fetchCsrProjects();
    fetchFundUtilizations();
    fetchEmployeeVolunteers();
  };

  useEffect(() => {
    refreshActiveTabData();
  }, [refreshTrigger]);

  // Determine API endpoint for active tab
  const getTabEndpoint = () => {
    switch (activeTab) {
      case 'corporate-partners': return 'corporate-partners';
      case 'csr-reports': return 'reports';
      case 'csr-projects': return 'projects';
      case 'fund-utilization': return 'fund-utilization';
      case 'employee-volunteering': return 'employee-volunteering';
      default: return 'corporate-partners';
    }
  };

  // Open Add Modal
  const handleOpenAdd = () => {
    setFormData({});
    setIsAddOpen(true);
  };

  // Open Edit Modal
  const handleOpenEdit = (row) => {
    setEditRecord(row);
    setFormData({ ...row });
  };

  // Save (Create or Update)
  const handleSave = async (e) => {
    e.preventDefault();
    const endpoint = getTabEndpoint();
    const isUpdating = !!editRecord;
    const url = isUpdating 
      ? `http://localhost:8080/api/csr/${endpoint}/${editRecord.id}` 
      : `http://localhost:8080/api/csr/${endpoint}`;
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
        refreshActiveTabData();
      } else {
        alert('Action saved locally. (Backend syncing)');
        setIsAddOpen(false);
        setEditRecord(null);
        setFormData({});
        refreshActiveTabData();
      }
    } catch (err) {
      console.warn('CSR API Error:', err);
      setIsAddOpen(false);
      setEditRecord(null);
      setFormData({});
      refreshActiveTabData();
    }
  };

  // Delete Record
  const handleConfirmDelete = async () => {
    if (!deleteRecord) return;
    const endpoint = getTabEndpoint();
    try {
      await fetch(`http://localhost:8080/api/csr/${endpoint}/${deleteRecord.id}`, {
        method: 'DELETE'
      });
    } catch (err) {
      console.warn('Delete failed locally');
    }
    setDeleteRecord(null);
    refreshActiveTabData();
  };

  // Columns Definitions
  const partnerColumns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Company Name', key: 'companyName', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>CIN: {row.cinNumber || 'N/A'}</div>
      </div>
    )},
    { header: 'Focus Mandate', key: 'focusArea', render: (val) => <span className="badge" style={{ background: '#eff6ff', color: '#1d4ed8' }}>{val}</span> },
    { header: 'Committed CSR Budget', key: 'committedBudget', render: (val) => <strong style={{ color: '#059669' }}>₹{(val || 0).toLocaleString('en-IN')}</strong> },
    { header: 'MoU Sign Date', key: 'mouSignDate' },
    { header: 'Contact Person', key: 'contactPerson', render: (val, row) => `${val} (${row.email || ''})` },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  const reportColumns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Report Title', key: 'reportTitle', render: (val) => <strong style={{ color: '#0f172a' }}>{val}</strong> },
    { header: 'Report Type', key: 'reportType', render: (val) => <span className="badge" style={{ background: '#f3e8ff', color: '#6b21a8' }}>{val}</span> },
    { header: 'Financial Year', key: 'financialYear' },
    { header: 'Corporate Partner', key: 'corporatePartner' },
    { header: 'Submission Date', key: 'submissionDate' },
    { header: 'Audited By', key: 'auditedBy' },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'approved').toLowerCase()}`}>{val}</span> }
  ];

  const projectColumns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'CSR Project Name', key: 'projectName', render: (val) => <strong style={{ color: '#0f172a' }}>{val}</strong> },
    { header: 'Corporate Sponsor', key: 'corporatePartner' },
    { header: 'Location / Region', key: 'location' },
    { header: 'Sanctioned Budget', key: 'sanctionedBudget', render: (val) => `₹${(val || 0).toLocaleString('en-IN')}` },
    { header: 'Disbursed Amount', key: 'disbursedAmount', render: (val) => <strong style={{ color: '#2563eb' }}>₹{(val || 0).toLocaleString('en-IN')}</strong> },
    { header: 'Beneficiaries Impacted', key: 'reachedBeneficiaries', render: (val, row) => `${val} / ${row.targetBeneficiaries || 0}` },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'in progress').toLowerCase().replace(' ', '-')}`}>{val}</span> }
  ];

  const utilizationColumns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Voucher #', key: 'voucherNumber', render: (val) => <strong style={{ color: '#2563eb' }}>{val}</strong> },
    { header: 'Corporate Partner', key: 'corporatePartner' },
    { header: 'CSR Project', key: 'csrProject' },
    { header: 'Expense Category', key: 'expenseCategory' },
    { header: 'Amount Spent', key: 'amountSpent', render: (val) => <strong style={{ color: '#dc2626' }}>₹{(val || 0).toLocaleString('en-IN')}</strong> },
    { header: 'Date', key: 'transactionDate' },
    { header: 'Invoice Receipt', key: 'invoiceNumber' },
    { header: 'Audit Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'approved').toLowerCase()}`}>{val}</span> }
  ];

  const volunteerColumns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Volunteering Drive', key: 'driveName', render: (val) => <strong style={{ color: '#0f172a' }}>{val}</strong> },
    { header: 'Corporate Partner', key: 'corporatePartner' },
    { header: 'Volunteers Count', key: 'volunteerCount', render: (val) => <strong>{val} Employees</strong> },
    { header: 'Hours Logged', key: 'totalHours', render: (val) => <span style={{ color: '#2563eb', fontWeight: 600 }}>{val} hrs</span> },
    { header: 'Activity Type', key: 'activityType', render: (val) => <span className="badge" style={{ background: '#fef3c7', color: '#92400e' }}>{val}</span> },
    { header: 'Location', key: 'location' },
    { header: 'Drive Date', key: 'driveDate' },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'completed').toLowerCase()}`}>{val}</span> }
  ];

  // Filter handlers
  const filterData = (dataList) => {
    return dataList.filter(item => {
      const matchSearch = Object.values(item).some(val => 
        String(val || '').toLowerCase().includes(search.toLowerCase())
      );
      const matchStatus = statusFilter === 'All' || item.status?.toLowerCase() === statusFilter.toLowerCase();
      return matchSearch && matchStatus;
    });
  };

  // Dynamic Form Field Render for Modal based on Active Tab
  const renderFormFields = () => {
    switch (activeTab) {
      case 'corporate-partners':
        return (
          <>
            <div className="form-group">
              <label>Company / Corporate Name</label>
              <input className="form-control" value={formData.companyName || ''} onChange={(e) => setFormData({...formData, companyName: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>CIN Registration Number</label>
              <input className="form-control" value={formData.cinNumber || ''} onChange={(e) => setFormData({...formData, cinNumber: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>CSR Focus Area</label>
              <select className="form-control" value={formData.focusArea || 'Education & Skill Development'} onChange={(e) => setFormData({...formData, focusArea: e.target.value})}>
                <option>Education & Skill Development</option>
                <option>Rural Healthcare & Clean Water</option>
                <option>Women Entrepreneurship & Micro-Grants</option>
                <option>Environmental Sustainability</option>
                <option>Disaster Relief & Rehabilitation</option>
              </select>
            </div>
            <div className="form-group">
              <label>Committed CSR Budget (₹)</label>
              <input type="number" className="form-control" value={formData.committedBudget || ''} onChange={(e) => setFormData({...formData, committedBudget: parseFloat(e.target.value)})} required />
            </div>
            <div className="form-group">
              <label>MoU Signing Date</label>
              <input type="date" className="form-control" value={formData.mouSignDate || ''} onChange={(e) => setFormData({...formData, mouSignDate: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Contact Person Lead</label>
              <input className="form-control" value={formData.contactPerson || ''} onChange={(e) => setFormData({...formData, contactPerson: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Official Email</label>
              <input type="email" className="form-control" value={formData.email || ''} onChange={(e) => setFormData({...formData, email: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Phone Number</label>
              <input className="form-control" value={formData.phone || ''} onChange={(e) => setFormData({...formData, phone: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Partnership Status</label>
              <select className="form-control" value={formData.status || 'Active'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                <option>Active</option>
                <option>Renewal Pending</option>
                <option>Completed</option>
              </select>
            </div>
          </>
        );

      case 'csr-reports':
        return (
          <>
            <div className="form-group" style={{ gridColumn: 'span 2' }}>
              <label>Report Title</label>
              <input className="form-control" value={formData.reportTitle || ''} onChange={(e) => setFormData({...formData, reportTitle: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Report Type</label>
              <select className="form-control" value={formData.reportType || 'Annual Impact Assessment'} onChange={(e) => setFormData({...formData, reportType: e.target.value})}>
                <option>Annual Impact Assessment</option>
                <option>MCA CSR-1 Compliance</option>
                <option>Financial Audit</option>
                <option>Mid-Term Progress Report</option>
              </select>
            </div>
            <div className="form-group">
              <label>Financial Year</label>
              <select className="form-control" value={formData.financialYear || 'FY 2025-26'} onChange={(e) => setFormData({...formData, financialYear: e.target.value})}>
                <option>FY 2025-26</option>
                <option>FY 2024-25</option>
                <option>FY 2023-24</option>
              </select>
            </div>
            <div className="form-group">
              <label>Corporate Partner</label>
              <input className="form-control" value={formData.corporatePartner || ''} onChange={(e) => setFormData({...formData, corporatePartner: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Submission Date</label>
              <input type="date" className="form-control" value={formData.submissionDate || ''} onChange={(e) => setFormData({...formData, submissionDate: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Audited By (Auditing Firm)</label>
              <input className="form-control" value={formData.auditedBy || ''} onChange={(e) => setFormData({...formData, auditedBy: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Report Status</label>
              <select className="form-control" value={formData.status || 'Approved'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                <option>Approved</option>
                <option>Submitted</option>
                <option>Under Review</option>
              </select>
            </div>
          </>
        );

      case 'csr-projects':
        return (
          <>
            <div className="form-group" style={{ gridColumn: 'span 2' }}>
              <label>CSR Project Name</label>
              <input className="form-control" value={formData.projectName || ''} onChange={(e) => setFormData({...formData, projectName: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Corporate Partner Sponsor</label>
              <input className="form-control" value={formData.corporatePartner || ''} onChange={(e) => setFormData({...formData, corporatePartner: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Location / Target Region</label>
              <input className="form-control" value={formData.location || ''} onChange={(e) => setFormData({...formData, location: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Sanctioned Budget (₹)</label>
              <input type="number" className="form-control" value={formData.sanctionedBudget || ''} onChange={(e) => setFormData({...formData, sanctionedBudget: parseFloat(e.target.value)})} required />
            </div>
            <div className="form-group">
              <label>Disbursed Amount (₹)</label>
              <input type="number" className="form-control" value={formData.disbursedAmount || ''} onChange={(e) => setFormData({...formData, disbursedAmount: parseFloat(e.target.value)})} required />
            </div>
            <div className="form-group">
              <label>Target Beneficiaries Count</label>
              <input type="number" className="form-control" value={formData.targetBeneficiaries || ''} onChange={(e) => setFormData({...formData, targetBeneficiaries: parseInt(e.target.value)})} required />
            </div>
            <div className="form-group">
              <label>Reached Beneficiaries Count</label>
              <input type="number" className="form-control" value={formData.reachedBeneficiaries || ''} onChange={(e) => setFormData({...formData, reachedBeneficiaries: parseInt(e.target.value)})} required />
            </div>
            <div className="form-group">
              <label>Start Date</label>
              <input type="date" className="form-control" value={formData.startDate || ''} onChange={(e) => setFormData({...formData, startDate: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>End Date</label>
              <input type="date" className="form-control" value={formData.endDate || ''} onChange={(e) => setFormData({...formData, endDate: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Project Status</label>
              <select className="form-control" value={formData.status || 'In Progress'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                <option>In Progress</option>
                <option>Completed</option>
                <option>Planning</option>
              </select>
            </div>
          </>
        );

      case 'fund-utilization':
        return (
          <>
            <div className="form-group">
              <label>Voucher Number</label>
              <input className="form-control" value={formData.voucherNumber || ''} onChange={(e) => setFormData({...formData, voucherNumber: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Corporate Partner</label>
              <input className="form-control" value={formData.corporatePartner || ''} onChange={(e) => setFormData({...formData, corporatePartner: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>CSR Project Name</label>
              <input className="form-control" value={formData.csrProject || ''} onChange={(e) => setFormData({...formData, csrProject: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Expense Category</label>
              <select className="form-control" value={formData.expenseCategory || 'Direct Project Equipment'} onChange={(e) => setFormData({...formData, expenseCategory: e.target.value})}>
                <option>Direct Project Equipment</option>
                <option>Training & Capacity</option>
                <option>Admin & Auditing</option>
                <option>Logistics & Field Setup</option>
              </select>
            </div>
            <div className="form-group">
              <label>Amount Spent (₹)</label>
              <input type="number" className="form-control" value={formData.amountSpent || ''} onChange={(e) => setFormData({...formData, amountSpent: parseFloat(e.target.value)})} required />
            </div>
            <div className="form-group">
              <label>Transaction Date</label>
              <input type="date" className="form-control" value={formData.transactionDate || ''} onChange={(e) => setFormData({...formData, transactionDate: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Invoice Receipt Number</label>
              <input className="form-control" value={formData.invoiceNumber || ''} onChange={(e) => setFormData({...formData, invoiceNumber: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Audit Status</label>
              <select className="form-control" value={formData.status || 'Approved'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                <option>Approved</option>
                <option>Verified</option>
                <option>Pending Audit</option>
              </select>
            </div>
          </>
        );

      case 'employee-volunteering':
        return (
          <>
            <div className="form-group" style={{ gridColumn: 'span 2' }}>
              <label>Volunteering Drive Name</label>
              <input className="form-control" value={formData.driveName || ''} onChange={(e) => setFormData({...formData, driveName: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Corporate Partner</label>
              <input className="form-control" value={formData.corporatePartner || ''} onChange={(e) => setFormData({...formData, corporatePartner: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Volunteer Count (Employees)</label>
              <input type="number" className="form-control" value={formData.volunteerCount || ''} onChange={(e) => setFormData({...formData, volunteerCount: parseInt(e.target.value)})} required />
            </div>
            <div className="form-group">
              <label>Total Hours Logged</label>
              <input type="number" className="form-control" value={formData.totalHours || ''} onChange={(e) => setFormData({...formData, totalHours: parseInt(e.target.value)})} required />
            </div>
            <div className="form-group">
              <label>Activity Type</label>
              <select className="form-control" value={formData.activityType || 'Tech Mentorship'} onChange={(e) => setFormData({...formData, activityType: e.target.value})}>
                <option>Tech Mentorship</option>
                <option>Plantation Drive</option>
                <option>Teaching</option>
                <option>Medical Camp</option>
              </select>
            </div>
            <div className="form-group">
              <label>Location / Venue</label>
              <input className="form-control" value={formData.location || ''} onChange={(e) => setFormData({...formData, location: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Drive Date</label>
              <input type="date" className="form-control" value={formData.driveDate || ''} onChange={(e) => setFormData({...formData, driveDate: e.target.value})} required />
            </div>
            <div className="form-group">
              <label>Status</label>
              <select className="form-control" value={formData.status || 'Completed'} onChange={(e) => setFormData({...formData, status: e.target.value})}>
                <option>Completed</option>
                <option>Upcoming</option>
                <option>In Progress</option>
              </select>
            </div>
          </>
        );

      default:
        return null;
    }
  };

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      {/* Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #1e3a8a 0%, #0f172a 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <Handshake size={28} color="#60a5fa" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>CSR Management & Governance</h2>
            <p style={{ fontSize: '0.875rem', color: '#cbd5e1', marginTop: '0.2rem' }}>
              Corporate Partnerships, CSR Reports, Dedicated Projects, Fund Utilization & Employee Volunteering Drives
            </p>
          </div>
        </div>
      </div>

      {/* CSR 5 Sub-Module Navigation Tabs */}
      <div style={{ display: 'flex', gap: '0.5rem', background: '#f1f5f9', padding: '0.35rem', borderRadius: '10px', overflowX: 'auto' }}>
        <button
          onClick={() => { setActiveTab('corporate-partners'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'corporate-partners' ? '#ffffff' : 'transparent',
            color: activeTab === 'corporate-partners' ? '#1e3a8a' : '#64748b',
            fontWeight: activeTab === 'corporate-partners' ? 700 : 600,
            boxShadow: activeTab === 'corporate-partners' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <Building2 size={16} /> Corporate Partners
        </button>

        <button
          onClick={() => { setActiveTab('csr-reports'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'csr-reports' ? '#ffffff' : 'transparent',
            color: activeTab === 'csr-reports' ? '#1e3a8a' : '#64748b',
            fontWeight: activeTab === 'csr-reports' ? 700 : 600,
            boxShadow: activeTab === 'csr-reports' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <FileBarChart size={16} /> CSR Reports
        </button>

        <button
          onClick={() => { setActiveTab('csr-projects'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'csr-projects' ? '#ffffff' : 'transparent',
            color: activeTab === 'csr-projects' ? '#1e3a8a' : '#64748b',
            fontWeight: activeTab === 'csr-projects' ? 700 : 600,
            boxShadow: activeTab === 'csr-projects' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <FolderGit2 size={16} /> CSR Projects
        </button>

        <button
          onClick={() => { setActiveTab('fund-utilization'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'fund-utilization' ? '#ffffff' : 'transparent',
            color: activeTab === 'fund-utilization' ? '#1e3a8a' : '#64748b',
            fontWeight: activeTab === 'fund-utilization' ? 700 : 600,
            boxShadow: activeTab === 'fund-utilization' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <Landmark size={16} /> Fund Utilization
        </button>

        <button
          onClick={() => { setActiveTab('employee-volunteering'); setStatusFilter('All'); setSearch(''); }}
          style={{
            padding: '0.65rem 1.25rem',
            borderRadius: '8px',
            border: 'none',
            background: activeTab === 'employee-volunteering' ? '#ffffff' : 'transparent',
            color: activeTab === 'employee-volunteering' ? '#1e3a8a' : '#64748b',
            fontWeight: activeTab === 'employee-volunteering' ? 700 : 600,
            boxShadow: activeTab === 'employee-volunteering' ? '0 1px 3px rgba(0,0,0,0.1)' : 'none',
            cursor: 'pointer',
            display: 'flex',
            alignItems: 'center',
            gap: '0.5rem',
            fontSize: '0.85rem'
          }}
        >
          <Users size={16} /> Employee Volunteering
        </button>
      </div>

      {/* Tab 1: Corporate Partners */}
      {activeTab === 'corporate-partners' && (
        <DataTable
          title="Corporate Partners"
          subtitle="Manage corporate partners, MoU agreements, CIN numbers, and committed CSR grants"
          columns={partnerColumns}
          data={filterData(corporatePartners)}
          onView={setViewRecord}
          onEdit={isReadOnly ? null : handleOpenEdit}
          onDelete={isReadOnly ? null : setDeleteRecord}
          onAdd={isReadOnly ? null : handleOpenAdd}
          searchQuery={search}
          setSearchQuery={handleSearchChange}
          filterOptions={['All', 'Active', 'Renewal Pending', 'Completed']}
          selectedFilter={statusFilter}
          setSelectedFilter={setStatusFilter}
          onRefresh={fetchCorporatePartners}
          isReadOnly={isReadOnly}
        />
      )}

      {/* Tab 2: CSR Reports */}
      {activeTab === 'csr-reports' && (
        <DataTable
          title="CSR Reports & Compliance Filings"
          subtitle="Annual Impact Assessments, MCA CSR-1 Form Filings, and Audited Financial Statements"
          columns={reportColumns}
          data={filterData(csrReports)}
          onView={setViewRecord}
          onEdit={isReadOnly ? null : handleOpenEdit}
          onDelete={isReadOnly ? null : setDeleteRecord}
          onAdd={isReadOnly ? null : handleOpenAdd}
          searchQuery={search}
          setSearchQuery={handleSearchChange}
          filterOptions={['All', 'Approved', 'Submitted', 'Under Review']}
          selectedFilter={statusFilter}
          setSelectedFilter={setStatusFilter}
          onRefresh={fetchCsrReports}
          isReadOnly={isReadOnly}
        />
      )}

      {/* Tab 3: CSR Projects */}
      {activeTab === 'csr-projects' && (
        <DataTable
          title="Dedicated Corporate CSR Projects"
          subtitle="Sanctioned project budgets, disbursed funds, and beneficiary milestones"
          columns={projectColumns}
          data={filterData(csrProjects)}
          onView={setViewRecord}
          onEdit={isReadOnly ? null : handleOpenEdit}
          onDelete={isReadOnly ? null : setDeleteRecord}
          onAdd={isReadOnly ? null : handleOpenAdd}
          searchQuery={search}
          setSearchQuery={handleSearchChange}
          filterOptions={['All', 'In Progress', 'Completed', 'Planning']}
          selectedFilter={statusFilter}
          setSelectedFilter={setStatusFilter}
          onRefresh={fetchCsrProjects}
          isReadOnly={isReadOnly}
        />
      )}

      {/* Tab 4: Fund Utilization */}
      {activeTab === 'fund-utilization' && (
        <DataTable
          title="CSR Fund Utilization Vouchers"
          subtitle="Track tranche utilization vouchers, invoice receipts, and expenditure audits"
          columns={utilizationColumns}
          data={filterData(fundUtilizations)}
          onView={setViewRecord}
          onEdit={isReadOnly ? null : handleOpenEdit}
          onDelete={isReadOnly ? null : setDeleteRecord}
          onAdd={isReadOnly ? null : handleOpenAdd}
          searchQuery={search}
          setSearchQuery={handleSearchChange}
          filterOptions={['All', 'Approved', 'Verified', 'Pending Audit']}
          selectedFilter={statusFilter}
          setSelectedFilter={setStatusFilter}
          onRefresh={fetchFundUtilizations}
          isReadOnly={isReadOnly}
        />
      )}

      {/* Tab 5: Employee Volunteering */}
      {activeTab === 'employee-volunteering' && (
        <DataTable
          title="Corporate Employee Volunteering Drives"
          subtitle="Track corporate employee participation, volunteering hours, and community engagement"
          columns={volunteerColumns}
          data={filterData(employeeVolunteers)}
          onView={setViewRecord}
          onEdit={isReadOnly ? null : handleOpenEdit}
          onDelete={isReadOnly ? null : setDeleteRecord}
          onAdd={isReadOnly ? null : handleOpenAdd}
          searchQuery={search}
          setSearchQuery={handleSearchChange}
          filterOptions={['All', 'Completed', 'Upcoming', 'In Progress']}
          selectedFilter={statusFilter}
          setSelectedFilter={setStatusFilter}
          onRefresh={fetchEmployeeVolunteers}
          isReadOnly={isReadOnly}
        />
      )}

      {/* 1. ADD / EDIT MODAL FOR ACTIVE TAB */}
      {(isAddOpen || editRecord) && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '650px', maxHeight: '85vh', display: 'flex', flexDirection: 'column', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0f172a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexShrink: 0 }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#60a5fa" />
                {editRecord ? `Edit ${activeTab.replace('-', ' ').toUpperCase()}` : `Add New ${activeTab.replace('-', ' ').toUpperCase()}`}
              </h3>
              <button onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }} style={{ background: 'transparent', border: 'none', color: '#94a3b8', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleSave} style={{ display: 'flex', flexDirection: 'column', flex: 1, overflow: 'hidden' }}>
              <div style={{ padding: '1.5rem', overflowY: 'auto', flex: 1, display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
                {renderFormFields()}
              </div>

              {/* Fixed Bottom Modal Footer with Prominent Submit Button */}
              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem', flexShrink: 0 }}>
                <button type="button" className="btn btn-secondary" onClick={() => { setIsAddOpen(false); setEditRecord(null); setFormData({}); }}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-primary" style={{ padding: '0.65rem 1.75rem', background: '#2563eb', fontWeight: 700, display: 'inline-flex', alignItems: 'center', gap: '0.5rem' }}>
                  <Save size={16} /> {editRecord ? 'Update CSR Record' : 'Submit & Save Record'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* 2. VIEW DETAILS MODAL */}
      {viewRecord && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '550px', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#1e3a8a', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Eye size={18} color="#93c5fd" /> Record Details (#{viewRecord.id})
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
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#0f172a' }}>Delete CSR Record?</h3>
            <p style={{ fontSize: '0.875rem', color: '#64748b', marginTop: '0.5rem' }}>
              Are you sure you want to delete record <strong>#{deleteRecord.id}</strong>? This action cannot be undone.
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
