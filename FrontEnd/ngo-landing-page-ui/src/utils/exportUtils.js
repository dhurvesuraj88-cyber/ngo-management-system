/**
 * Export Utilities for SANWAAD REHABILITATION CENTRE Management Portal
 * Supports CSV, Excel-compatible CSV, and PDF printing/exporting.
 */

// Export data to CSV
export const exportToCSV = (filename, data) => {
  if (!data || !data.length) {
    alert("No data available to export.");
    return;
  }

  const headers = Object.keys(data[0]);
  const csvRows = [];

  // Add header row
  csvRows.push(headers.join(","));

  // Add data rows
  for (const row of data) {
    const values = headers.map((header) => {
      const val = row[header] !== undefined && row[header] !== null ? row[header] : "";
      const escaped = ("" + val).replace(/"/g, '""');
      return `"${escaped}"`;
    });
    csvRows.push(values.join(","));
  }

  const csvContent = csvRows.join("\n");
  const blob = new Blob([csvContent], { type: "text/csv;charset=utf-8;" });
  const url = URL.createObjectURL(blob);
  const link = document.createElement("a");
  link.setAttribute("href", url);
  link.setAttribute("download", `${filename}_${new Date().toISOString().slice(0, 10)}.csv`);
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
};

// Export data to Excel (.csv format with BOM for full Excel compatibility)
export const exportToExcel = (filename, data) => {
  if (!data || !data.length) {
    alert("No data available to export.");
    return;
  }

  const headers = Object.keys(data[0]);
  const csvRows = [];

  csvRows.push(headers.join("\t"));

  for (const row of data) {
    const values = headers.map((header) => {
      const val = row[header] !== undefined && row[header] !== null ? row[header] : "";
      return ("" + val).replace(/\t/g, " ");
    });
    csvRows.push(values.join("\t"));
  }

  const excelContent = "\uFEFF" + csvRows.join("\n");
  const blob = new Blob([excelContent], { type: "application/vnd.ms-excel;charset=utf-8;" });
  const url = URL.createObjectURL(blob);
  const link = document.createElement("a");
  link.setAttribute("href", url);
  link.setAttribute("download", `${filename}_${new Date().toISOString().slice(0, 10)}.xls`);
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
};

// Export data to Printable PDF View
export const exportToPDF = (title, data) => {
  if (!data || !data.length) {
    alert("No data available to export.");
    return;
  }

  const headers = Object.keys(data[0]);

  const printWindow = window.open("", "_blank", "width=900,height=650");
  const dateStr = new Date().toLocaleDateString("en-IN", {
    year: "numeric",
    month: "long",
    day: "numeric",
  });

  const htmlContent = `
    <!DOCTYPE html>
    <html>
      <head>
        <title>SANWAAD REHABILITATION CENTRE - ${title} Report</title>
        <style>
          body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; padding: 25px; color: #1e293b; }
          .header { text-align: center; border-bottom: 3px solid #1e3a8a; padding-bottom: 15px; margin-bottom: 25px; }
          .header h1 { margin: 0; color: #1e3a8a; font-size: 24px; text-transform: uppercase; letter-spacing: 1px; }
          .header h3 { margin: 5px 0 0 0; color: #475569; font-size: 16px; font-weight: 500; }
          .header p { margin: 5px 0 0 0; color: #64748b; font-size: 13px; }
          .meta-info { display: flex; justify-content: space-between; margin-bottom: 15px; font-size: 13px; color: #475569; font-weight: 600; }
          table { width: 100%; border-collapse: collapse; margin-top: 10px; font-size: 12px; }
          th { background-color: #1e3a8a; color: #ffffff; text-align: left; padding: 10px; font-weight: 600; text-transform: uppercase; font-size: 11px; }
          td { padding: 9px 10px; border-bottom: 1px solid #e2e8f0; color: #334155; }
          tr:nth-child(even) { background-color: #f8fafc; }
          .footer { margin-top: 30px; border-top: 1px solid #e2e8f0; padding-top: 12px; display: flex; justify-content: space-between; font-size: 11px; color: #94a3b8; }
          @media print {
            body { padding: 0; }
            button { display: none; }
          }
        </style>
      </head>
      <body>
        <div class="header">
          <h1>SANWAAD REHABILITATION CENTRE</h1>
          <h3>${title} Official Report</h3>
          <p>NGO Registration: REG-SANWAAD-2024/MH | 12A & 80G Certified</p>
        </div>
        <div class="meta-info">
          <span>Report Generated On: ${dateStr}</span>
          <span>Total Records: ${data.length}</span>
        </div>
        <table>
          <thead>
            <tr>
              ${headers.map((h) => `<th>${h.replace(/([A-Z])/g, " $1").toUpperCase()}</th>`).join("")}
            </tr>
          </thead>
          <tbody>
            ${data
              .map(
                (row) => `
              <tr>
                ${headers.map((h) => `<td>${row[h] !== undefined && row[h] !== null ? row[h] : "-"}</td>`).join("")}
              </tr>
            `
              )
              .join("")}
          </tbody>
        </table>
        <div class="footer">
          <span>Confidential - Internal Use Only</span>
          <span>SANWAAD REHABILITATION CENTRE Management System</span>
        </div>
        <script>
          window.onload = function() {
            window.print();
          };
        </script>
      </body>
    </html>
  `;

  printWindow.document.write(htmlContent);
  printWindow.document.close();
};
