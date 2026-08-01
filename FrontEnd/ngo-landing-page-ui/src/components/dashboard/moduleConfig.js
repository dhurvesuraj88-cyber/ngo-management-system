/**
 * Configuration & Mock Data for all SANWAAD REHABILITATION CENTRE Spring Boot Backend Modules
 */

export const getColumnsForModule = (moduleId) => {
  switch (moduleId) {
    case 'profile':
      return [
        { key: 'ngoName', label: 'NGO Name' },
        { key: 'registrationNo', label: 'Registration No' },
        { key: 'taxStatus', label: '12A & 80G Status' },
        { key: 'fcraNo', label: 'FCRA License' },
        { key: 'branch', label: 'Primary Branch' },
        { key: 'status', label: 'Verification' },
      ];

    case 'donors':
      return [
        { key: 'donorId', label: 'Donor ID' },
        { key: 'name', label: 'Full Name' },
        { key: 'email', label: 'Email Address' },
        { key: 'totalDonated', label: 'Total Donated' },
        { key: 'receipt80G', label: '80G Receipt' },
        { key: 'status', label: 'Donor Tier' },
      ];

    case 'donations':
      return [
        { key: 'txnId', label: 'Transaction ID' },
        { key: 'donorName', label: 'Donor' },
        { key: 'amount', label: 'Amount (₹)' },
        { key: 'paymentMode', label: 'Payment Mode' },
        { key: 'cause', label: 'Cause / Project' },
        { key: 'status', label: 'Payment Status' },
      ];

    case 'beneficiaries':
      return [
        { key: 'beneficiaryId', label: 'Beneficiary ID' },
        { key: 'name', label: 'Name' },
        { key: 'age', label: 'Age' },
        { key: 'program', label: 'Rehab Program' },
        { key: 'location', label: 'Village / Ward' },
        { key: 'status', label: 'Enrollment Status' },
      ];

    case 'volunteers':
      return [
        { key: 'volunteerId', label: 'Volunteer ID' },
        { key: 'name', label: 'Name' },
        { key: 'skill', label: 'Skill Area' },
        { key: 'hoursContributed', label: 'Hours' },
        { key: 'phone', label: 'Contact Phone' },
        { key: 'status', label: 'Duty Status' },
      ];

    case 'employees':
      return [
        { key: 'empId', label: 'Emp ID' },
        { key: 'name', label: 'Employee Name' },
        { key: 'designation', label: 'Designation' },
        { key: 'department', label: 'Department' },
        { key: 'salary', label: 'Monthly Salary' },
        { key: 'status', label: 'Employment Status' },
      ];

    case 'projects':
      return [
        { key: 'projId', label: 'Project ID' },
        { key: 'title', label: 'Project Title' },
        { key: 'location', label: 'Site Location' },
        { key: 'budget', label: 'Target Budget' },
        { key: 'progress', label: 'Progress (%)' },
        { key: 'status', label: 'Project Status' },
      ];

    case 'events':
      return [
        { key: 'eventId', label: 'Event ID' },
        { key: 'title', label: 'Event Title' },
        { key: 'date', label: 'Event Date' },
        { key: 'venue', label: 'Venue Location' },
        { key: 'registeredCount', label: 'Attendees' },
        { key: 'status', label: 'Event Status' },
      ];

    case 'inventory':
      return [
        { key: 'itemCode', label: 'Item Code' },
        { key: 'name', label: 'Item Name' },
        { key: 'category', label: 'Category' },
        { key: 'quantity', label: 'Available Qty' },
        { key: 'unit', label: 'Unit' },
        { key: 'status', label: 'Stock Status' },
      ];

    case 'accounting':
      return [
        { key: 'voucherId', label: 'Voucher No' },
        { key: 'category', label: 'Ledger Category' },
        { key: 'type', label: 'Type' },
        { key: 'amount', label: 'Amount (₹)' },
        { key: 'date', label: 'Date' },
        { key: 'status', label: 'Audit Status' },
      ];

    case 'vendors':
      return [
        { key: 'vendorId', label: 'Vendor ID' },
        { key: 'companyName', label: 'Vendor Name' },
        { key: 'service', label: 'Service Provided' },
        { key: 'poNumber', label: 'Purchase Order' },
        { key: 'billAmount', label: 'Total Amount' },
        { key: 'status', label: 'Payment Status' },
      ];

    case 'csr':
      return [
        { key: 'csrId', label: 'CSR Contract ID' },
        { key: 'partnerName', label: 'Corporate Partner' },
        { key: 'grantAmount', label: 'Annual Grant (₹)' },
        { key: 'targetVillages', label: 'Villages Reached' },
        { key: 'filingStatus', label: 'MCA Filing' },
        { key: 'status', label: 'Contract Status' },
      ];

    case 'documents':
      return [
        { key: 'docId', label: 'Document ID' },
        { key: 'title', label: 'Document Title' },
        { key: 'category', label: 'Category' },
        { key: 'version', label: 'Version' },
        { key: 'uploadDate', label: 'Date Uploaded' },
        { key: 'status', label: 'Access Level' },
      ];

    case 'complaints':
      return [
        { key: 'ticketId', label: 'Ticket ID' },
        { key: 'submittedBy', label: 'Complainant' },
        { key: 'subject', label: 'Subject' },
        { key: 'priority', label: 'Priority' },
        { key: 'assignedTo', label: 'Assigned Officer' },
        { key: 'status', label: 'Resolution Status' },
      ];

    case 'dashboard':
    default:
      return [
        { key: 'id', label: 'Activity Ref' },
        { key: 'module', label: 'Domain Module' },
        { key: 'action', label: 'Operation Summary' },
        { key: 'operator', label: 'Logged By' },
        { key: 'time', label: 'Timestamp' },
        { key: 'status', label: 'Status' },
      ];
  }
};

export const getFormFieldsForModule = (moduleId) => {
  switch (moduleId) {
    case 'profile':
      return [
        { name: 'ngoName', label: 'NGO Name', required: true },
        { name: 'registrationNo', label: 'Registration No', required: true },
        { name: 'taxStatus', label: '12A & 80G Tax Status', type: 'select', options: ['12A & 80G ACTIVE', 'PENDING RENEWAL', 'EXEMPTED'] },
        { name: 'fcraNo', label: 'FCRA License No', required: true },
        { name: 'branch', label: 'Primary Branch / Location', required: true },
        { name: 'status', label: 'Verification Status', type: 'select', options: ['ACTIVE', 'VERIFIED', 'UNDER REVIEW'] },
      ];

    case 'donors':
      return [
        { name: 'donorId', label: 'Donor ID', required: true, defaultValue: 'DNR-' + Math.floor(100 + Math.random() * 900) },
        { name: 'name', label: 'Full Name', required: true },
        { name: 'email', label: 'Email Address', type: 'email', required: true },
        { name: 'totalDonated', label: 'Total Donated Amount (₹)', required: true },
        { name: 'receipt80G', label: '80G Receipt Option', type: 'select', options: ['ISSUED', 'PENDING', 'NOT REQUESTED'] },
        { name: 'status', label: 'Donor Tier', type: 'select', options: ['GOLD', 'SILVER', 'PLATINUM', 'CORPORATE', 'REGULAR'] },
      ];

    case 'donations':
      return [
        { name: 'txnId', label: 'Transaction ID', required: true, defaultValue: 'TXN-' + Math.floor(10000 + Math.random() * 90000) },
        { name: 'donorName', label: 'Donor Name', required: true },
        { name: 'amount', label: 'Donation Amount (₹)', type: 'number', required: true },
        { name: 'paymentMode', label: 'Payment Mode', type: 'select', options: ['UPI QR CODE', 'CREDIT CARD', 'NET BANKING', 'CHEQUE', 'CASH'] },
        { name: 'cause', label: 'Rehabilitation Cause / Fund', required: true },
        { name: 'status', label: 'Payment Status', type: 'select', options: ['COMPLETED', 'PENDING', 'FAILED'] },
      ];

    case 'beneficiaries':
      return [
        { name: 'beneficiaryId', label: 'Beneficiary ID', required: true, defaultValue: 'BEN-' + Math.floor(1000 + Math.random() * 9000) },
        { name: 'name', label: 'Full Name', required: true },
        { name: 'age', label: 'Age', type: 'number', required: true },
        { name: 'program', label: 'Rehabilitation Program', type: 'select', options: ['Adaptive Mobility & Wheelchair Aid', 'Vocational Skill Training', 'Speech Therapy & Hearing Aid', 'Women Disability Empowerment', 'Nutrition & Ration Support'] },
        { name: 'location', label: 'Village / Ward Location', required: true },
        { name: 'status', label: 'Enrollment Status', type: 'select', options: ['ACTIVE', 'COMPLETED', 'ON HOLD'] },
      ];

    case 'volunteers':
      return [
        { name: 'volunteerId', label: 'Volunteer ID', required: true, defaultValue: 'VOL-' + Math.floor(100 + Math.random() * 900) },
        { name: 'name', label: 'Volunteer Name', required: true },
        { name: 'skill', label: 'Skill Area / Role', required: true },
        { name: 'hoursContributed', label: 'Hours Contributed', type: 'number', required: true },
        { name: 'phone', label: 'Contact Phone', required: true },
        { name: 'status', label: 'Duty Status', type: 'select', options: ['ACTIVE', 'ON LEAVE', 'COMPLETED'] },
      ];

    case 'employees':
      return [
        { name: 'empId', label: 'Employee ID', required: true, defaultValue: 'EMP-' + Math.floor(100 + Math.random() * 900) },
        { name: 'name', label: 'Employee Name', required: true },
        { name: 'designation', label: 'Designation', required: true },
        { name: 'department', label: 'Department', type: 'select', options: ['Rehabilitation Care', 'Field Operations', 'Accounts & Finance', 'Volunteer Outreach'] },
        { name: 'salary', label: 'Monthly Salary (₹)', type: 'number', required: true },
        { name: 'status', label: 'Employment Status', type: 'select', options: ['ACTIVE', 'PROBATION', 'ON LEAVE'] },
      ];

    case 'projects':
      return [
        { name: 'projId', label: 'Project ID', required: true, defaultValue: 'PRJ-' + Math.floor(100 + Math.random() * 900) },
        { name: 'title', label: 'Project Title', required: true },
        { name: 'location', label: 'Site Location', required: true },
        { name: 'budget', label: 'Target Budget (₹)', required: true },
        { name: 'progress', label: 'Progress (%)', type: 'number', required: true },
        { name: 'status', label: 'Project Status', type: 'select', options: ['IN PROGRESS', 'COMPLETED', 'PLANNING'] },
      ];

    case 'events':
      return [
        { name: 'eventId', label: 'Event ID', required: true, defaultValue: 'EVT-' + Math.floor(100 + Math.random() * 900) },
        { name: 'title', label: 'Event Title', required: true },
        { name: 'date', label: 'Event Date', type: 'date', required: true },
        { name: 'venue', label: 'Venue Location', required: true },
        { name: 'registeredCount', label: 'Expected Attendees', type: 'number', required: true },
        { name: 'status', label: 'Event Status', type: 'select', options: ['SCHEDULED', 'COMPLETED', 'POSTPONED'] },
      ];

    case 'inventory':
      return [
        { name: 'itemCode', label: 'Item Code', required: true, defaultValue: 'INV-' + Math.floor(1000 + Math.random() * 9000) },
        { name: 'name', label: 'Item Name', required: true },
        { name: 'category', label: 'Category', type: 'select', options: ['Medicines & Therapy Supplies', 'Ration & Nutrition Kits', 'Adaptive Mobility Equipment', 'Educational & Books'] },
        { name: 'quantity', label: 'Available Quantity', type: 'number', required: true },
        { name: 'unit', label: 'Unit of Measure', required: true },
        { name: 'status', label: 'Stock Status', type: 'select', options: ['IN STOCK', 'LOW STOCK', 'OUT OF STOCK'] },
      ];

    case 'accounting':
      return [
        { name: 'voucherId', label: 'Voucher Number', required: true, defaultValue: 'VOU-' + Math.floor(10000 + Math.random() * 90000) },
        { name: 'category', label: 'Ledger Category', required: true },
        { name: 'type', label: 'Transaction Type', type: 'select', options: ['EXPENSE', 'INCOME', 'GRANT'] },
        { name: 'amount', label: 'Amount (₹)', type: 'number', required: true },
        { name: 'date', label: 'Voucher Date', type: 'date', required: true },
        { name: 'status', label: 'Audit Status', type: 'select', options: ['APPROVED', 'PENDING AUDIT', 'REJECTED'] },
      ];

    case 'vendors':
      return [
        { name: 'vendorId', label: 'Vendor ID', required: true, defaultValue: 'VND-' + Math.floor(100 + Math.random() * 900) },
        { name: 'companyName', label: 'Vendor Company Name', required: true },
        { name: 'service', label: 'Service Provided / Contract', required: true },
        { name: 'poNumber', label: 'Purchase Order No', required: true, defaultValue: 'PO-2026-' + Math.floor(10 + Math.random() * 90) },
        { name: 'billAmount', label: 'Total Bill Amount (₹)', required: true },
        { name: 'status', label: 'Payment Status', type: 'select', options: ['PAID', 'PENDING', 'PROCESSING', 'OVERDUE'] },
      ];

    case 'csr':
      return [
        { name: 'csrId', label: 'CSR Contract ID', required: true, defaultValue: 'CSR-' + Math.floor(100 + Math.random() * 900) },
        { name: 'partnerName', label: 'Corporate Partner Name', required: true },
        { name: 'grantAmount', label: 'Annual Grant Amount (₹)', required: true },
        { name: 'targetVillages', label: 'Villages Reached / Target', type: 'number', required: true },
        { name: 'filingStatus', label: 'MCA Filing Status', type: 'select', options: ['Form CSR-1 Verified', 'FILING IN PROGRESS', 'AUDITED'] },
        { name: 'status', label: 'Contract Status', type: 'select', options: ['ACTIVE', 'RENEWAL PENDING', 'COMPLETED'] },
      ];

    case 'documents':
      return [
        { name: 'docId', label: 'Document ID', required: true, defaultValue: 'DOC-' + Math.floor(100 + Math.random() * 900) },
        { name: 'title', label: 'Document Title', required: true },
        { name: 'category', label: 'Document Category', type: 'select', options: ['Tax & Audit', 'Finance & Grants', 'Legal & FCRA', 'Field Reports', 'Administrative'] },
        { name: 'version', label: 'File Version', required: true, defaultValue: 'v1.0' },
        { name: 'uploadDate', label: 'Upload Date', type: 'date', required: true },
        { name: 'status', label: 'Access Level', type: 'select', options: ['PUBLIC', 'INTERNAL', 'CONFIDENTIAL', 'RESTRICTED'] },
      ];

    case 'complaints':
      return [
        { name: 'ticketId', label: 'Ticket ID', required: true, defaultValue: 'TCK-' + Math.floor(100 + Math.random() * 900) },
        { name: 'submittedBy', label: 'Complainant / Center Name', required: true },
        { name: 'subject', label: 'Grievance Subject', required: true },
        { name: 'priority', label: 'Priority Level', type: 'select', options: ['HIGH', 'MEDIUM', 'LOW', 'CRITICAL'] },
        { name: 'assignedTo', label: 'Assigned Officer', required: true },
        { name: 'status', label: 'Resolution Status', type: 'select', options: ['IN PROGRESS', 'RESOLVED', 'PENDING', 'CLOSED'] },
      ];

    case 'dashboard':
      return [
        { name: 'id', label: 'Activity Ref', required: true, defaultValue: 'ACT-' + Math.floor(100 + Math.random() * 900) },
        { name: 'module', label: 'Domain Module', required: true },
        { name: 'action', label: 'Operation Summary', required: true },
        { name: 'operator', label: 'Logged By', required: true },
        { name: 'time', label: 'Timestamp', required: true },
        { name: 'status', label: 'Status', type: 'select', options: ['COMPLETED', 'PENDING', 'IN PROGRESS'] },
      ];

    default:
      return [
        { name: 'name', label: 'Title / Name', required: true },
        { name: 'category', label: 'Category', required: true },
        { name: 'status', label: 'Status', type: 'select', options: ['ACTIVE', 'PENDING', 'COMPLETED', 'INACTIVE'] },
        { name: 'notes', label: 'Operational Notes', type: 'textarea' },
      ];
  }
};

export const getInitialDataForModule = (moduleId) => {
  switch (moduleId) {
    case 'profile':
      return [
        { id: 1, ngoName: 'SANWAAD REHABILITATION CENTRE', registrationNo: 'REG-SANWAAD-2024/MH', taxStatus: '12A & 80G ACTIVE', fcraNo: 'FCRA-994821-IND', branch: 'Main Rehabilitation Campus, Pune', status: 'ACTIVE' },
        { id: 2, ngoName: 'SANWAAD Field Operations Wing', registrationNo: 'REG-SANWAAD-2024/MH-BR2', taxStatus: '12A & 80G ACTIVE', fcraNo: 'FCRA-994821-IND', branch: 'Rural Care Center, Baramati', status: 'ACTIVE' },
      ];

    case 'donors':
      return [
        { id: 1, donorId: 'DNR-101', name: 'Rajesh Sharma', email: 'rajesh.sharma@example.com', totalDonated: '₹1,50,000', receipt80G: 'ISSUED', status: 'PLATINUM' },
        { id: 2, donorId: 'DNR-102', name: 'Priya Malhotra', email: 'priya.m@example.com', totalDonated: '₹50,000', receipt80G: 'ISSUED', status: 'GOLD' },
        { id: 3, donorId: 'DNR-103', name: 'TATA CSR Foundation', email: 'csr@tata.com', totalDonated: '₹12,000,000', receipt80G: 'ISSUED', status: 'CORPORATE' },
        { id: 4, donorId: 'DNR-104', name: 'Dr. Ananya Deshmukh', email: 'ananya@health.org', totalDonated: '₹25,000', receipt80G: 'PENDING', status: 'SILVER' },
      ];

    case 'donations':
      return [
        { id: 1, txnId: 'TXN-98401', donorName: 'Rajesh Sharma', amount: 50000, paymentMode: 'UPI QR CODE', cause: 'Child Disability Mobility Aid', status: 'COMPLETED' },
        { id: 2, txnId: 'TXN-98402', donorName: 'Priya Malhotra', amount: 25000, paymentMode: 'NET BANKING', cause: 'Special Education Therapy Kits', status: 'COMPLETED' },
        { id: 3, txnId: 'TXN-98403', donorName: 'Karan Patel', amount: 10000, paymentMode: 'CREDIT CARD', cause: 'Nutritional Ration Drive', status: 'COMPLETED' },
        { id: 4, txnId: 'TXN-98404', donorName: 'Anonymous Supporter', amount: 5000, paymentMode: 'UPI QR CODE', cause: 'General Rehabilitation Care', status: 'COMPLETED' },
      ];

    case 'beneficiaries':
      return [
        { id: 1, beneficiaryId: 'BEN-4001', name: 'Aarav Shinde', age: 8, program: 'Adaptive Mobility & Wheelchair Aid', location: 'Baramati Village Ward 2', status: 'ACTIVE' },
        { id: 2, beneficiaryId: 'BEN-4002', name: 'Sneha Pawar', age: 14, program: 'Vocational Skill Training', location: 'Haveli Rural Ward 5', status: 'ACTIVE' },
        { id: 3, beneficiaryId: 'BEN-4003', name: 'Rohan Gupta', age: 11, program: 'Speech Therapy & Hearing Aid', location: 'Pune Suburban Rehab Unit', status: 'COMPLETED' },
        { id: 4, beneficiaryId: 'BEN-4004', name: 'Meena Kadam', age: 34, program: 'Women Disability Empowerment', location: 'Shirur Village', status: 'ACTIVE' },
      ];

    case 'volunteers':
      return [
        { id: 1, volunteerId: 'VOL-801', name: 'Vikram Joshi', skill: 'Physiotherapy Assistant', hoursContributed: 120, phone: '+91 98220 11223', status: 'ACTIVE' },
        { id: 2, volunteerId: 'VOL-802', name: 'Neha Kulkarni', skill: 'Special Education Educator', hoursContributed: 85, phone: '+91 97640 44556', status: 'ACTIVE' },
        { id: 3, volunteerId: 'VOL-803', name: 'Amit Verma', skill: 'Medical Drive Logistics', hoursContributed: 45, phone: '+91 99230 77889', status: 'ACTIVE' },
      ];

    case 'employees':
      return [
        { id: 1, empId: 'EMP-201', name: 'Dr. Sunita Ranade', designation: 'Chief Rehabilitation Officer', department: 'Rehabilitation Care', salary: 85000, status: 'ACTIVE' },
        { id: 2, empId: 'EMP-202', name: 'Mahesh Korde', designation: 'Field Operations Coordinator', department: 'Field Operations', salary: 45000, status: 'ACTIVE' },
        { id: 3, empId: 'EMP-203', name: 'Pooja Jadhav', designation: 'Senior Accountant & 80G Officer', department: 'Accounts & Finance', salary: 52000, status: 'ACTIVE' },
      ];

    case 'projects':
      return [
        { id: 1, projId: 'PRJ-301', title: 'Smart Mobility Wheelchair Drive', location: 'Baramati Rural District', budget: '₹15,00,000', progress: 85, status: 'IN PROGRESS' },
        { id: 2, projId: 'PRJ-302', title: 'Special Needs Community School', location: 'Pune Rehabilitation Center', budget: '₹40,00,000', progress: 60, status: 'IN PROGRESS' },
        { id: 3, projId: 'PRJ-303', title: 'Hearing Aid & Speech Therapy Camp', location: 'Shirur Village Complex', budget: '₹8,00,000', progress: 100, status: 'COMPLETED' },
      ];

    case 'events':
      return [
        { id: 1, eventId: 'EVT-501', title: 'Annual Disability Awareness Marathon', date: '2026-08-15', venue: 'SANWAAD Pune Campus', registeredCount: 450, status: 'SCHEDULED' },
        { id: 2, eventId: 'EVT-502', title: 'Free Medical Checkup & Orthotic Fitting Camp', date: '2026-08-28', venue: 'Baramati Rural Care Center', registeredCount: 180, status: 'SCHEDULED' },
      ];

    case 'inventory':
      return [
        { id: 1, itemCode: 'INV-1001', name: 'Pediatric Folding Wheelchairs', category: 'Adaptive Mobility Equipment', quantity: 42, unit: 'Units', status: 'IN STOCK' },
        { id: 2, itemCode: 'INV-1002', name: 'Physiotherapy Exercise Mats', category: 'Therapy Supplies', quantity: 120, unit: 'Pieces', status: 'IN STOCK' },
        { id: 3, itemCode: 'INV-1003', name: 'Multivitamin & Calcium Aid Packs', category: 'Medicines & Nutrition', quantity: 15, unit: 'Kits', status: 'LOW STOCK' },
      ];

    case 'accounting':
      return [
        { id: 1, voucherId: 'VOU-7701', category: 'Rehabilitation Medical Aid Expense', type: 'EXPENSE', amount: 84000, date: '2026-07-28', status: 'APPROVED' },
        { id: 2, voucherId: 'VOU-7702', category: 'CSR Grant Receipt - TATA Trust', type: 'INCOME', amount: 1500000, date: '2026-07-25', status: 'APPROVED' },
      ];

    case 'vendors':
      return [
        { id: 1, vendorId: 'VND-301', companyName: 'Apex Meditech Prosthetics Ltd', service: 'Orthotic & Mobility Devices', poNumber: 'PO-2024-89', billAmount: '₹3,40,000', status: 'PAID' },
        { id: 2, vendorId: 'VND-302', companyName: 'Surya Pharma Distributors', service: 'Rehabilitation Medicines', poNumber: 'PO-2024-92', billAmount: '₹1,15,000', status: 'PENDING' },
      ];

    case 'csr':
      return [
        { id: 1, csrId: 'CSR-901', partnerName: 'Infosys Foundation', grantAmount: '₹50,00,000', targetVillages: 18, filingStatus: 'Form CSR-1 Verified', status: 'ACTIVE' },
        { id: 2, csrId: 'CSR-902', partnerName: 'Bajaj Auto CSR Trust', grantAmount: '₹35,00,000', targetVillages: 12, filingStatus: 'Form CSR-1 Verified', status: 'ACTIVE' },
      ];

    case 'documents':
      return [
        { id: 1, docId: 'DOC-101', title: '12A & 80G Registration Certificate', category: 'Tax & Audit', version: 'v3.0', uploadDate: '2026-01-10', status: 'PUBLIC' },
        { id: 2, docId: 'DOC-102', title: 'SANWAAD Annual Audited Balance Sheet 2025', category: 'Finance', version: 'v1.0', uploadDate: '2026-04-15', status: 'INTERNAL' },
      ];

    case 'complaints':
      return [
        { id: 1, ticketId: 'TCK-201', submittedBy: 'Baramati Center Staff', subject: 'Wheelchair replacement request for Ward 2', priority: 'HIGH', assignedTo: 'Mahesh Korde', status: 'IN PROGRESS' },
      ];

    case 'dashboard':
    default:
      return [
        { id: 'ACT-901', module: 'Donations', action: 'New online donation of ₹25,000 logged via QR Code', operator: 'Payment Gateway', time: '10 mins ago', status: 'COMPLETED' },
        { id: 'ACT-902', module: 'Beneficiaries', action: 'Beneficiary BEN-4004 enrolled in Vocational Skill Training', operator: 'Mahesh Korde', time: '35 mins ago', status: 'COMPLETED' },
        { id: 'ACT-903', module: '80G Receipts', action: 'Tax Exemption Receipt #80G-4412 issued to Rajesh Sharma', operator: 'Pooja Jadhav', time: '1 hour ago', status: 'COMPLETED' },
        { id: 'ACT-904', module: 'Inventory', action: '15 Mobility kits dispatched to Baramati Care Center', operator: 'Logistics Desk', time: '2 hours ago', status: 'COMPLETED' },
      ];
  }
};
