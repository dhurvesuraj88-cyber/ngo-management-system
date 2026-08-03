import React, { useState, useEffect } from 'react';
import DataTable from '../DataTable';

export default function EmployeeView({ globalSearch, setGlobalSearch, onView, onEdit, onDelete, onAdd, refreshTrigger }) {
  const [employees, setEmployees] = useState([]);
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

  const fetchEmployees = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/employees?search=${search}&status=${statusFilter}`);
      if (res.ok) {
        const data = await res.json();
        setEmployees(data);
      }
    } catch (err) {
      setEmployees([
        { id: 1, empCode: "EMP-101", name: "Dr. Ramesh Nair", email: "ramesh@ngo.org", department: "Operations", designation: "Director of Operations", salary: 85000.0, status: "Active" },
        { id: 2, empCode: "EMP-102", name: "Meenakshi Das", email: "meenakshi@ngo.org", department: "Finance", designation: "Senior Accountant", salary: 65000.0, status: "Active" },
        { id: 3, empCode: "EMP-103", name: "Karan Malhotra", email: "karan@ngo.org", department: "Field Work", designation: "Field Program Lead", salary: 55000.0, status: "Active" }
      ]);
    }
  };

  useEffect(() => {
    fetchEmployees();
  }, [search, statusFilter, refreshTrigger]);

  const columns = [
    { header: 'ID', key: 'id', width: '70px', render: (val) => <span className="badge" style={{ background: '#f1f5f9', color: '#475569', fontWeight: 700 }}>#{val}</span> },
    { header: 'Emp Code', key: 'empCode', render: (val) => <strong style={{ color: '#2563eb' }}>{val}</strong> },
    { header: 'Employee Name', key: 'name', render: (val, row) => (
      <div>
        <strong style={{ color: '#0f172a' }}>{val}</strong>
        <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{row.email}</div>
      </div>
    )},
    { header: 'Department', key: 'department' },
    { header: 'Designation', key: 'designation' },
    { header: 'Monthly Salary', key: 'salary', render: (val) => `₹${(val || 0).toLocaleString('en-IN')}` },
    { header: 'Status', key: 'status', render: (val) => <span className={`badge badge-${(val || 'active').toLowerCase()}`}>{val}</span> }
  ];

  return (
    <div style={{ padding: '2rem' }}>
      <DataTable
        title="Employee Staff Records & Payroll"
        subtitle="Manage permanent staff, designations, department rosters, and salaries"
        columns={columns}
        data={employees}
        onView={onView}
        onEdit={onEdit}
        onDelete={onDelete}
        onAdd={onAdd}
        searchQuery={search}
        setSearchQuery={handleSearchChange}
        filterOptions={['All', 'Active', 'On Leave', 'Resigned']}
        selectedFilter={statusFilter}
        setSelectedFilter={setStatusFilter}
        onRefresh={fetchEmployees}
      />
    </div>
  );
}
