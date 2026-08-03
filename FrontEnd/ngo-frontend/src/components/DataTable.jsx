import React, { useState } from 'react';
import {
  Search,
  Filter,
  Plus,
  Eye,
  Edit3,
  Trash2,
  RefreshCw,
  CheckCircle2,
  FileText,
  FileSpreadsheet,
  FileDown,
  Download
} from 'lucide-react';

export default function DataTable({
  title,
  subtitle,
  columns,
  data,
  onView,
  onEdit,
  onDelete,
  onAdd,
  searchQuery = '',
  setSearchQuery,
  filterOptions = [],
  selectedFilter,
  setSelectedFilter,
  onRefresh,
  isReadOnly = false
}) {
  const [showFilterDropdown, setShowFilterDropdown] = useState(false);
  const [showExportDropdown, setShowExportDropdown] = useState(false);

  // Instant Real-Time Search Filter
  const displayData = React.useMemo(() => {
    if (!data) return [];
    if (!searchQuery || !searchQuery.trim()) return data;
    const q = searchQuery.toLowerCase().trim();
    return data.filter(row =>
      Object.values(row).some(val => {
        if (val === null || val === undefined) return false;
        if (typeof val === 'object') return JSON.stringify(val).toLowerCase().includes(q);
        return String(val).toLowerCase().includes(q);
      })
    );
  }, [data, searchQuery]);

  // Helper: Extract clean string value for exports
  const getCleanValue = (row, col) => {
    const raw = row[col.key];
    if (raw === null || raw === undefined) return '';
    if (typeof raw === 'object') return JSON.stringify(raw);
    return String(raw).replace(/[\r\n]+/g, ' ');
  };

  // 1. Export CSV Functionality
  const handleExportCSV = () => {
    if (!displayData || displayData.length === 0) {
      alert('No records available to export as CSV.');
      return;
    }

    const headers = columns.map(c => `"${c.header.replace(/"/g, '""')}"`).join(',');
    const rows = displayData.map(row =>
      columns.map(col => `"${getCleanValue(row, col).replace(/"/g, '""')}"`).join(',')
    );

    const csvContent = [headers, ...rows].join('\n');
    const blob = new Blob(['\uFEFF' + csvContent], { type: 'text/csv;charset=utf-8;' });
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    const fileName = `SANWAAD_${title.replace(/\s+/g, '_')}_${new Date().toISOString().slice(0, 10)}.csv`;

    link.href = url;
    link.setAttribute('download', fileName);
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    setShowExportDropdown(false);
  };

  // 2. Export Excel (.xls) Functionality
  const handleExportExcel = () => {
    if (!displayData || displayData.length === 0) {
      alert('No records available to export as Excel.');
      return;
    }

    const headers = columns.map(c => `<th>${c.header}</th>`).join('');
    const rows = displayData.map(row =>
      `<tr>${columns.map(col => `<td>${getCleanValue(row, col)}</td>`).join('')}</tr>`
    ).join('');

    const excelTemplate = `
      <html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:x="urn:schemas-microsoft-com:office:excel" xmlns="http://www.w3.org/TR/REC-html40">
      <head>
        <meta charset="UTF-8">
        <!--[if gte mso 9]><xml><x:ExcelWorkbook><x:ExcelWorksheets><x:ExcelWorksheet>
        <x:Name>${title}</x:Name>
        <x:WorksheetOptions><x:DisplayGridlines/></x:WorksheetOptions>
        </x:ExcelWorksheet></x:ExcelWorksheets></x:ExcelWorkbook></xml><![endif]-->
        <style>
          body { font-family: Arial, sans-serif; }
          table { border-collapse: collapse; width: 100%; }
          th { background-color: #1e3a8a; color: #ffffff; border: 1px solid #cbd5e1; padding: 8px; text-align: left; }
          td { border: 1px solid #cbd5e1; padding: 8px; text-align: left; }
        </style>
      </head>
      <body>
        <h2>SANWAAD REHABILITATION CENTRE - ${title}</h2>
        <p>Export Date: ${new Date().toLocaleDateString('en-IN')} | Total Records: ${displayData.length}</p>
        <table>
          <thead><tr>${headers}</tr></thead>
          <tbody>${rows}</tbody>
        </table>
      </body>
      </html>
    `;

    const blob = new Blob(['\uFEFF' + excelTemplate], { type: 'application/vnd.ms-excel;charset=utf-8;' });
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    const fileName = `SANWAAD_${title.replace(/\s+/g, '_')}_${new Date().toISOString().slice(0, 10)}.xls`;

    link.href = url;
    link.setAttribute('download', fileName);
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    setShowExportDropdown(false);
  };

  // 3. Export PDF Functionality (Printable Document / Save as PDF)
  const handleExportPDF = () => {
    if (!displayData || displayData.length === 0) {
      alert('No records available to export as PDF.');
      return;
    }

    const headers = columns.map(c => `<th style="padding: 10px; border: 1px solid #cbd5e1; background: #1e3a8a; color: #ffffff; text-align: left; font-size: 12px;">${c.header}</th>`).join('');
    const rows = displayData.map((row, idx) =>
      `<tr style="background: ${idx % 2 === 0 ? '#ffffff' : '#f8fafc'};">
        ${columns.map(col => `<td style="padding: 8px 10px; border: 1px solid #e2e8f0; font-size: 11px; color: #0f172a;">${getCleanValue(row, col)}</td>`).join('')}
      </tr>`
    ).join('');

    const printWindow = window.open('', '_blank');
    printWindow.document.write(`
      <html>
        <head>
          <title>SANWAAD REHABILITATION CENTRE - ${title}</title>
          <style>
            body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 20px; color: #0f172a; }
            .header { display: flex; justify-content: space-between; align-items: center; border-bottom: 2px solid #2563eb; padding-bottom: 12px; margin-bottom: 20px; }
            .title { font-size: 18px; font-weight: bold; color: #0f172a; }
            .subtitle { font-size: 11px; color: #64748b; margin-top: 4px; }
            .meta { font-size: 11px; color: #475569; text-align: right; }
            table { width: 100%; border-collapse: collapse; margin-top: 15px; }
            .footer { margin-top: 30px; font-size: 10px; color: #94a3b8; text-align: center; border-top: 1px solid #e2e8f0; padding-top: 10px; }
            @media print {
              body { margin: 0; }
              @page { size: A4 landscape; margin: 15mm; }
            }
          </style>
        </head>
        <body>
          <div class="header">
            <div>
              <div class="title">SANWAAD REHABILITATION CENTRE</div>
              <div class="subtitle">Official Export Document • ${title}</div>
            </div>
            <div class="meta">
              Generated On: ${new Date().toLocaleString('en-IN')}<br/>
              Total Records: ${displayData.length}
            </div>
          </div>

          <table>
            <thead><tr>${headers}</tr></thead>
            <tbody>${rows}</tbody>
          </table>

          <div class="footer">
            SANWAAD REHABILITATION CENTRE • Registered Non-Profit Organization • 12A & 80G Certified
          </div>

          <script>
            window.onload = function() {
              window.print();
            };
          </script>
        </body>
      </html>
    `);
    printWindow.document.close();
    setShowExportDropdown(false);
  };

  return (
    <div className="table-card">
      {/* Table Toolbar Header */}
      <div className="table-header-toolbar">
        <div className="table-title-group">
          <h3>{title}</h3>
          {subtitle && <p>{subtitle}</p>}
        </div>

        <div className="table-actions-group">
          {/* Search Input */}
          <div className="search-wrapper">
            <Search className="search-icon" size={16} />
            <input
              type="text"
              className="search-input"
              style={{ width: '220px' }}
              placeholder={`Search ${title}...`}
              value={searchQuery}
              onChange={(e) => setSearchQuery && setSearchQuery(e.target.value)}
            />
          </div>

          {/* Filter Button */}
          {filterOptions.length > 0 && (
            <div style={{ position: 'relative' }}>
              <button
                className="btn btn-filter"
                onClick={() => setShowFilterDropdown(!showFilterDropdown)}
              >
                <Filter size={16} />
                Filter {selectedFilter && selectedFilter !== 'All' ? `(${selectedFilter})` : ''}
              </button>

              {showFilterDropdown && (
                <div
                  style={{
                    position: 'absolute',
                    top: '110%',
                    right: 0,
                    background: '#ffffff',
                    border: '1px solid #cbd5e1',
                    borderRadius: '8px',
                    boxShadow: '0 10px 15px -3px rgba(0, 0, 0, 0.1)',
                    zIndex: 50,
                    width: '180px',
                    padding: '0.5rem 0'
                  }}
                >
                  <div style={{ padding: '0.35rem 0.85rem', fontSize: '0.75rem', fontWeight: 700, color: '#94a3b8', textTransform: 'uppercase' }}>
                    Filter By Status
                  </div>
                  {filterOptions.map((opt) => (
                    <div
                      key={opt}
                      onClick={() => {
                        setSelectedFilter(opt);
                        setShowFilterDropdown(false);
                      }}
                      style={{
                        padding: '0.5rem 0.85rem',
                        fontSize: '0.85rem',
                        color: selectedFilter === opt ? '#2563eb' : '#334155',
                        fontWeight: selectedFilter === opt ? '600' : '400',
                        cursor: 'pointer',
                        display: 'flex',
                        alignItems: 'center',
                        justifyContent: 'space-between',
                        background: selectedFilter === opt ? '#eff6ff' : 'transparent'
                      }}
                    >
                      <span>{opt}</span>
                      {selectedFilter === opt && <CheckCircle2 size={14} color="#2563eb" />}
                    </div>
                  ))}
                </div>
              )}
            </div>
          )}

          {/* DOWNLOAD EXPORT DROPDOWN (PDF, CSV, EXCEL) */}
          <div style={{ position: 'relative' }}>
            <button
              className="btn btn-secondary"
              onClick={() => setShowExportDropdown(!showExportDropdown)}
              style={{
                background: '#eff6ff',
                color: '#2563eb',
                border: '1px solid #bfdbfe',
                fontWeight: 600
              }}
              title="Download PDF, CSV, Excel"
            >
              <Download size={15} /> Export
            </button>

            {showExportDropdown && (
              <div
                style={{
                  position: 'absolute',
                  top: '110%',
                  right: 0,
                  background: '#ffffff',
                  border: '1px solid #cbd5e1',
                  borderRadius: '10px',
                  boxShadow: '0 10px 25px -5px rgba(0, 0, 0, 0.15)',
                  zIndex: 60,
                  width: '200px',
                  padding: '0.5rem 0'
                }}
              >
                <div style={{ padding: '0.35rem 0.85rem', fontSize: '0.75rem', fontWeight: 700, color: '#94a3b8', textTransform: 'uppercase' }}>
                  Download Options
                </div>

                {/* CSV Download Button */}
                <div
                  onClick={handleExportCSV}
                  style={{
                    padding: '0.6rem 0.85rem',
                    fontSize: '0.85rem',
                    color: '#1e293b',
                    fontWeight: 600,
                    cursor: 'pointer',
                    display: 'flex',
                    alignItems: 'center',
                    gap: '0.6rem'
                  }}
                  onMouseOver={(e) => e.currentTarget.style.background = '#f1f5f9'}
                  onMouseOut={(e) => e.currentTarget.style.background = 'transparent'}
                >
                  <FileText size={16} color="#059669" /> Download CSV (.csv)
                </div>

                {/* Excel Download Button */}
                <div
                  onClick={handleExportExcel}
                  style={{
                    padding: '0.6rem 0.85rem',
                    fontSize: '0.85rem',
                    color: '#1e293b',
                    fontWeight: 600,
                    cursor: 'pointer',
                    display: 'flex',
                    alignItems: 'center',
                    gap: '0.6rem'
                  }}
                  onMouseOver={(e) => e.currentTarget.style.background = '#f1f5f9'}
                  onMouseOut={(e) => e.currentTarget.style.background = 'transparent'}
                >
                  <FileSpreadsheet size={16} color="#16a34a" /> Download Excel (.xls)
                </div>

                {/* PDF Download Button */}
                <div
                  onClick={handleExportPDF}
                  style={{
                    padding: '0.6rem 0.85rem',
                    fontSize: '0.85rem',
                    color: '#1e293b',
                    fontWeight: 600,
                    cursor: 'pointer',
                    display: 'flex',
                    alignItems: 'center',
                    gap: '0.6rem'
                  }}
                  onMouseOver={(e) => e.currentTarget.style.background = '#f1f5f9'}
                  onMouseOut={(e) => e.currentTarget.style.background = 'transparent'}
                >
                  <FileDown size={16} color="#dc2626" /> Download PDF (.pdf)
                </div>
              </div>
            )}
          </div>

          {/* Refresh Button */}
          {onRefresh && (
            <button className="btn btn-secondary" onClick={onRefresh} title="Refresh Data">
              <RefreshCw size={15} />
            </button>
          )}

          {/* Add New Record Button (Hidden for Read-Only Users) */}
          {onAdd && !isReadOnly && (
            <button className="btn btn-primary" onClick={onAdd}>
              <Plus size={16} /> Add New
            </button>
          )}

          {isReadOnly && (
            <span style={{ fontSize: '0.78rem', color: '#059669', background: '#d1fae5', padding: '0.45rem 0.85rem', borderRadius: '6px', fontWeight: 700, border: '1px solid #6ee7b7', display: 'inline-flex', alignItems: 'center', gap: '0.35rem' }}>
              <Eye size={14} /> Read-Only Mode
            </span>
          )}
        </div>
      </div>

      {/* Data Table */}
      <div style={{ overflowX: 'auto' }}>
        <table className="data-table">
          <thead>
            <tr>
              {columns.map((col) => (
                <th key={col.key || col.header} style={{ width: col.width }}>
                  {col.header}
                </th>
              ))}
              <th style={{ width: '120px', textAlign: 'center' }}>Actions</th>
            </tr>
          </thead>
          <tbody>
            {displayData && displayData.length > 0 ? (
              displayData.map((row, idx) => (
                <tr key={row.id || idx}>
                  {columns.map((col) => (
                    <td key={col.key || col.header}>
                      {col.render ? col.render(row[col.key], row) : row[col.key] ?? 'N/A'}
                    </td>
                  ))}

                  {/* ACTION BUTTONS (View, Update/Edit, Delete) - View is ALWAYS enabled for Read-Only Users */}
                  <td>
                    <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'center', gap: '0.35rem' }}>
                      {onView && (
                        <button
                          className="btn-action-icon view"
                          title="View & Inspect Details"
                          onClick={() => onView(row)}
                        >
                          <Eye size={15} />
                        </button>
                      )}
                      {onEdit && !isReadOnly && (
                        <button
                          className="btn-action-icon edit"
                          title="Update / Edit"
                          onClick={() => onEdit(row)}
                        >
                          <Edit3 size={15} />
                        </button>
                      )}
                      {onDelete && !isReadOnly && (
                        <button
                          className="btn-action-icon delete"
                          title="Delete Record"
                          onClick={() => onDelete(row)}
                        >
                          <Trash2 size={15} />
                        </button>
                      )}
                    </div>
                  </td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan={columns.length + 1} style={{ textAlign: 'center', padding: '3rem', color: '#94a3b8' }}>
                  No records found. Try adjusting your search or filter parameters.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}
