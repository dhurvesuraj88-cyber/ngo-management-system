import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';

export default function ComplianceView({ globalSearch, setGlobalSearch, onView, onEdit, onDelete, onAdd, refreshTrigger }) {
  const [docs, setDocs] = useState([]);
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

  const fetchDocs = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/compliance?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        const data = await res.json();
        setDocs(data);
      }
    } catch (err) {
      setDocs([
        { id: 1, docName: "12A Registration Certificate", docType: "12A Certificate", registrationNo: "12A/2021/DEL/981", issueDate: "2021-04-01", expiryDate: "2026-03-31", issuingAuthority: "Income Tax Dept", status: "Valid" },
        { id: 2, docName: "80G Tax Exemption Certificate", docType: "80G Approval", registrationNo: "80G/2021/DEL/442", issueDate: "2021-04-01", expiryDate: "2026-03-31", issuingAuthority: "Income Tax Dept", status: "Valid" },
        { id: 3, docName: "FCRA Foreign Contribution Registration", docType: "FCRA Registration", registrationNo: "03000214452022", issueDate: "2022-01-10", expiryDate: "2027-01-09", issuingAuthority: "Ministry of Home Affairs", status: "Valid" }
      ]);
    }
  };

  useEffect(() => {
    fetchDocs();
  }, [search, statusFilter, refreshTrigger]);

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Document Title', key: 'docName', render: (val) => <strong style={{ color: '#0f172a' }}>{val}</strong> },
    { header: 'Compliance Type', key: 'docType', render: (val) => <span className="badge" style={{ background: '#eff6ff', color: '#1d4ed8' }}>{val}</span> },
    { header: 'Reg / Order No.', key: 'registrationNo', render: (val) => <span style={{ fontFamily: 'monospace', fontWeight: 600 }}>{val}</span> },
    { header: 'Issuing Authority', key: 'issuingAuthority' },
    { header: 'Valid Till', key: 'expiryDate' },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'valid').toLowerCase().replace(' ', '-')}`}>{val}</span> }
  ];

  return (
    <div style={{ padding: '2rem' }}>
      <DataTable
        title="NGO Compliance & Statutory Governance"
        subtitle="Track 12A, 80G tax exemptions, FCRA licenses, CSR-1 approvals, and audit filings"
        columns={columns}
        data={docs}
        onView={onView}
        onEdit={onEdit}
        onDelete={onDelete}
        onAdd={onAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Valid', 'Renewal Pending', 'Expired']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchDocs}
      />
    </div>
  );
}
