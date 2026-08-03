import React, { useState, useEffect } from 'react';
import { 
  BarChart3, 
  Download, 
  FileSpreadsheet, 
  HeartHandshake, 
  Users, 
  UserCheck, 
  Award, 
  DollarSign, 
  Target, 
  FolderGit2, 
  Building2, 
  Globe, 
  Filter,
  Plus,
  X,
  Save,
  CheckCircle2,
  FileText
} from 'lucide-react';

export default function ReportsView() {
  const [activeTab, setActiveTab] = useState('mis');
  const [dateRange, setDateRange] = useState('FY 2025-26');
  const [reports, setReports] = useState([]);
  const [search, setSearch] = useState('');

  // Modal State
  const [isAddOpen, setIsAddOpen] = useState(false);
  const [formData, setFormData] = useState({});

  const fetchReports = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/reports`);
      if (res.ok) {
        setReports(await res.json());
      }
    } catch (err) {
      console.warn("Backend fetch error for reports", err);
    }
  };

  useEffect(() => {
    fetchReports();
  }, []);

  const handleExport = (reportName, format) => {
    alert(`[EXPORTING REPORT] ${reportName} in ${format} format.\nDownloading file to your system...`);
  };

  const handleCreateReport = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch('http://localhost:8080/api/reports', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData)
      });
      if (res.ok) {
        setIsAddOpen(false);
        setFormData({});
        fetchReports();
      }
    } catch (err) {
      console.warn("Error creating report", err);
      setIsAddOpen(false);
      fetchReports();
    }
  };

  const tabs = [
    { id: 'mis', label: '📊 MIS Dashboard', icon: BarChart3, type: 'MIS Dashboard' },
    { id: 'donations', label: '💰 Donation Reports', icon: HeartHandshake, type: 'Donation Reports' },
    { id: 'donors', label: '👥 Donor Reports', icon: Users, type: 'Donor Reports' },
    { id: 'beneficiaries', label: '👨‍👩‍👧‍👦 Beneficiary Reports', icon: UserCheck, type: 'Beneficiary Reports' },
    { id: 'volunteers', label: '🤝 Volunteer Reports', icon: Award, type: 'Volunteer Reports' },
    { id: 'financial', label: '💵 Financial Reports', icon: DollarSign, type: 'Financial Reports' },
    { id: 'campaigns', label: '🎯 Campaign Reports', icon: Target, type: 'Campaign Reports' },
    { id: 'projects', label: '🚀 Project Reports', icon: FolderGit2, type: 'Project Reports' },
    { id: 'csr', label: '🏛️ CSR Reports', icon: Building2, type: 'CSR Reports' },
    { id: 'fcra', label: '🌐 FCRA Reports', icon: Globe, type: 'FCRA Reports' }
  ];

  const filteredReports = reports.filter(r => {
    const currentTabObj = tabs.find(t => t.id === activeTab);
    const matchesTab = !currentTabObj || r.reportType === currentTabObj.type;
    const matchesSearch = !search || r.reportTitle.toLowerCase().includes(search.toLowerCase());
    return matchesTab && matchesSearch;
  });

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
      
      {/* 1. Header Banner */}
      <div className="card" style={{ background: 'linear-gradient(135deg, #1e293b 0%, #0f172a 100%)', color: 'white', padding: '1.75rem 2rem', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          <div style={{ width: '54px', height: '54px', background: 'rgba(255, 255, 255, 0.1)', borderRadius: '12px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <BarChart3 size={28} color="#38bdf8" />
          </div>
          <div>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 800 }}>Reports & Executive Analytics Portal</h2>
            <p style={{ fontSize: '0.875rem', color: '#94a3b8', marginTop: '0.2rem' }}>
              Database-backed MIS dashboard, donation ledgers, FCRA compliance filings, CSR impact audits & financial reports
            </p>
          </div>
        </div>

        <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
          <button 
            className="btn btn-primary" 
            style={{ background: '#0284c7', padding: '0.6rem 1.25rem', fontWeight: 700, display: 'inline-flex', alignItems: 'center', gap: '0.4rem' }}
            onClick={() => {
              setFormData({
                reportTitle: 'New Statutory Compliance Audit Report',
                reportType: 'MIS Dashboard',
                fiscalYear: 'FY 2025-26',
                generatedBy: 'Statutory Auditor',
                fileFormat: 'PDF',
                fileSize: '2.5 MB',
                summaryNotes: 'Audited statutory compliance documentation'
              });
              setIsAddOpen(true);
            }}
          >
            <Plus size={16} /> Generate New Report
          </button>
        </div>
      </div>

      {/* 2. Top Sub-Nav Tabs Bar */}
      <div style={{ display: 'flex', gap: '0.5rem', overflowX: 'auto', paddingBottom: '0.5rem', borderBottom: '2px solid #e2e8f0' }}>
        {tabs.map((tab) => {
          const Icon = tab.icon;
          const isActive = activeTab === tab.id;
          return (
            <button
              key={tab.id}
              onClick={() => setActiveTab(tab.id)}
              className="btn"
              style={{
                background: isActive ? '#0284c7' : '#ffffff',
                color: isActive ? '#ffffff' : '#475569',
                border: isActive ? '1px solid #0284c7' : '1px solid #cbd5e1',
                padding: '0.65rem 1.1rem',
                fontSize: '0.85rem',
                fontWeight: 700,
                borderRadius: '8px',
                whiteSpace: 'nowrap',
                display: 'inline-flex',
                alignItems: 'center',
                gap: '0.4rem',
                cursor: 'pointer',
                transition: 'all 0.15s ease'
              }}
            >
              <Icon size={16} />
              {tab.label}
            </button>
          );
        })}
      </div>

      {/* 3. TAB CONTENTS */}
      
      {/* 1. MIS DASHBOARD SUMMARY CARDS */}
      {activeTab === 'mis' && (
        <div style={{ display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
            <div className="card" style={{ borderLeft: '4px solid #0284c7', padding: '1.25rem' }}>
              <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Total Funds Raised (MIS)</span>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#0369a1', marginTop: '0.25rem' }}>₹1,13,00,000</h3>
              <span style={{ fontSize: '0.75rem', color: '#059669', fontWeight: 600 }}>↑ +24% vs Last FY</span>
            </div>

            <div className="card" style={{ borderLeft: '4px solid #059669', padding: '1.25rem' }}>
              <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Beneficiaries Impacted</span>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#059669', marginTop: '0.25rem' }}>8,450</h3>
              <span style={{ fontSize: '0.75rem', color: '#94a3b8' }}>100% Aadhaar Verified</span>
            </div>

            <div className="card" style={{ borderLeft: '4px solid #7e22ce', padding: '1.25rem' }}>
              <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Active Projects & Missions</span>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#7e22ce', marginTop: '0.25rem' }}>12</h3>
              <span style={{ fontSize: '0.75rem', color: '#7e22ce', fontWeight: 600 }}>Across 6 States</span>
            </div>

            <div className="card" style={{ borderLeft: '4px solid #d97706', padding: '1.25rem' }}>
              <span style={{ fontSize: '0.8rem', fontWeight: 700, color: '#64748b' }}>Statutory Audit Score</span>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#d97706', marginTop: '0.25rem' }}>99.8%</h3>
              <span style={{ fontSize: '0.75rem', color: '#059669', fontWeight: 600 }}>12A / 80G / FCRA Compliant</span>
            </div>
          </div>
        </div>
      )}

      {/* DATABASE-BACKED REPORT DOCUMENTS LIST */}
      <div className="card" style={{ padding: '1.5rem' }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.25rem' }}>
          <div>
            <h3 style={{ fontSize: '1.15rem', fontWeight: 800, color: '#0f172a' }}>
              Database Master Audit Reports ({tabs.find(t => t.id === activeTab)?.label})
            </h3>
            <p style={{ fontSize: '0.825rem', color: '#64748b' }}>
              Stored in MySQL database table `reports_analytics_master`
            </p>
          </div>
          <div style={{ display: 'flex', gap: '0.5rem' }}>
            <button className="btn btn-secondary" onClick={() => handleExport(activeTab, 'CSV')}>
              <FileSpreadsheet size={15} /> Export All CSV
            </button>
          </div>
        </div>

        {filteredReports.length === 0 ? (
          <div style={{ padding: '2rem', textAlign: 'center', color: '#64748b', background: '#f8fafc', borderRadius: '8px' }}>
            <FileText size={36} color="#94a3b8" style={{ margin: '0 auto 0.5rem auto' }} />
            <p style={{ fontSize: '0.9rem', fontWeight: 600 }}>No reports created yet under this category.</p>
            <p style={{ fontSize: '0.78rem', color: '#94a3b8' }}>Click <strong>"Generate New Report"</strong> to publish a new audit document.</p>
          </div>
        ) : (
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '1.25rem' }}>
            {filteredReports.map((rep) => (
              <div key={rep.id} style={{ padding: '1.25rem', borderRadius: '10px', background: '#f8fafc', border: '1px solid #e2e8f0', display: 'flex', flexDirection: 'column', justifyContent: 'space-between' }}>
                <div>
                  <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '0.5rem' }}>
                    <span className="badge" style={{ background: '#e0f2fe', color: '#0369a1', fontWeight: 700 }}>
                      {rep.reportType}
                    </span>
                    <span className="badge badge-active">{rep.status || 'Published'}</span>
                  </div>

                  <h4 style={{ fontSize: '1rem', fontWeight: 700, color: '#0f172a', lineHeight: 1.3, marginBottom: '0.4rem' }}>
                    {rep.reportTitle}
                  </h4>
                  <p style={{ fontSize: '0.8rem', color: '#475569', marginBottom: '0.5rem' }}>{rep.summaryNotes}</p>
                  <div style={{ fontSize: '0.75rem', color: '#64748b' }}>
                    Period: {rep.fiscalYear} • Generated By: {rep.generatedBy} • Format: {rep.fileFormat} ({rep.fileSize})
                  </div>
                </div>

                <button
                  className="btn btn-primary"
                  onClick={() => handleExport(rep.reportTitle, rep.fileFormat || 'PDF')}
                  style={{ marginTop: '1.25rem', width: '100%', justifyContent: 'center', fontSize: '0.825rem', background: '#0284c7' }}
                >
                  <Download size={15} /> Download Document ({rep.fileFormat || 'PDF'})
                </button>
              </div>
            ))}
          </div>
        )}
      </div>

      {/* CREATE NEW REPORT MODAL */}
      {isAddOpen && (
        <div className="modal-backdrop">
          <div className="modal-content card" style={{ maxWidth: '580px', padding: 0, overflow: 'hidden' }}>
            <div style={{ padding: '1.25rem 1.5rem', background: '#0284c7', color: '#ffffff', display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                <Plus size={18} color="#bae6fd" /> Generate Statutory Report
              </h3>
              <button onClick={() => setIsAddOpen(false)} style={{ background: 'transparent', border: 'none', color: '#cbd5e1', cursor: 'pointer' }}>
                <X size={20} />
              </button>
            </div>

            <form onSubmit={handleCreateReport}>
              <div style={{ padding: '1.5rem', display: 'flex', flexDirection: 'column', gap: '1rem' }}>
                <div className="form-group">
                  <label>Report Title</label>
                  <input className="form-control" value={formData.reportTitle || ''} onChange={(e) => setFormData({...formData, reportTitle: e.target.value})} placeholder="e.g. Annual FCRA Audit Return 2026" required />
                </div>

                <div className="form-group">
                  <label>Report Category / Module</label>
                  <select className="form-control" value={formData.reportType || 'MIS Dashboard'} onChange={(e) => setFormData({...formData, reportType: e.target.value})}>
                    {tabs.map(t => <option key={t.id} value={t.type}>{t.type}</option>)}
                  </select>
                </div>

                <div className="form-group">
                  <label>Fiscal Year / Period</label>
                  <input className="form-control" value={formData.fiscalYear || 'FY 2025-26'} onChange={(e) => setFormData({...formData, fiscalYear: e.target.value})} />
                </div>

                <div className="form-group">
                  <label>Generated By / Authority</label>
                  <input className="form-control" value={formData.generatedBy || ''} onChange={(e) => setFormData({...formData, generatedBy: e.target.value})} placeholder="e.g. Statutory Auditor / Finance Lead" required />
                </div>

                <div className="form-group">
                  <label>Summary & Audit Findings</label>
                  <textarea className="form-control" rows={3} value={formData.summaryNotes || ''} onChange={(e) => setFormData({...formData, summaryNotes: e.target.value})} placeholder="Audit notes and executive summary..." required />
                </div>
              </div>

              <div style={{ padding: '1rem 1.5rem', background: '#f8fafc', borderTop: '1px solid #e2e8f0', display: 'flex', justifyContent: 'flex-end', gap: '0.75rem' }}>
                <button type="button" className="btn btn-secondary" onClick={() => setIsAddOpen(false)}>Cancel</button>
                <button type="submit" className="btn btn-primary" style={{ background: '#0284c7', fontWeight: 700 }}>
                  <Save size={16} /> Save & Publish Report
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

    </div>
  );
}
