import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';

export default function FinanceView({ globalSearch, setGlobalSearch, onView, onEdit, onDelete, onAdd, refreshTrigger }) {
  const [records, setRecords] = useState([]);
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

  const fetchFinance = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/finance?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        const data = await res.json();
        setRecords(data);
      }
    } catch (err) {
      setRecords([
        { id: 1, voucherNo: "VOUCH-1001", type: "Income", category: "CSR Grant", amount: 500000.0, transactionDate: "2026-07-10", description: "Tata Trusts Grant 1st Tranche", paymentMethod: "Bank Transfer", status: "Approved" },
        { id: 2, voucherNo: "VOUCH-1002", type: "Expense", category: "Relief Kits", amount: 120000.0, transactionDate: "2026-07-18", description: "Purchase of 200 Emergency Ration Kits", paymentMethod: "Vendor Cheque", status: "Approved" },
        { id: 3, voucherNo: "VOUCH-1003", type: "Expense", category: "Salaries", amount: 205000.0, transactionDate: "2026-07-30", description: "Staff Salary Disbursement July 2026", paymentMethod: "Direct Credit", status: "Approved" }
      ]);
    }
  };

  useEffect(() => {
    fetchFinance();
  }, [search, statusFilter, refreshTrigger]);

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Voucher #', key: 'voucherNo', render: (val) => <strong style={{ color: '#2563eb' }}>{val}</strong> },
    { header: 'Type', key: 'type', render: (val) => (
      <span className="badge" style={{ background: val === 'Income' ? '#d1fae5' : '#fee2e2', color: val === 'Income' ? '#065f46' : '#991b1b' }}>
        {val}
      </span>
    )},
    { header: 'Category', key: 'category' },
    { header: 'Amount', key: 'amount', render: (val, row) => (
      <strong style={{ color: row.type === 'Income' ? '#059669' : '#dc2626' }}>
        {row.type === 'Income' ? '+' : '-'} ₹{(val || 0).toLocaleString('en-IN')}
      </strong>
    )},
    { header: 'Date', key: 'transactionDate' },
    { header: 'Description', key: 'description' },
    { header: 'Method', key: 'paymentMethod' },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'approved').toLowerCase()}`}>{val}</span> }
  ];

  return (
    <div style={{ padding: '2rem' }}>
      <DataTable
        title="Accounting & Finance Ledger"
        subtitle="Manage income vouchers, grant utilization expenses, bank ledgers, and audit trials"
        columns={columns}
        data={records}
        onView={onView}
        onEdit={onEdit}
        onDelete={onDelete}
        onAdd={onAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Approved', 'Pending', 'Rejected']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchFinance}
      />
    </div>
  );
}
