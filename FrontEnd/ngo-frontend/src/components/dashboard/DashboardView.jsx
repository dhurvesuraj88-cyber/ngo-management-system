import React, { useState, useEffect } from 'react';
import {
  TrendingUp,
  FolderGit2,
  Users,
  Award,
  Filter,
  Search,
  CheckCircle2,
  Clock,
  ArrowUpRight,
  RefreshCw,
  Plus,
  Calendar,
  MapPin,
  Ticket,
  ChevronRight,
  Sparkles
} from 'lucide-react';

export default function DashboardView({ summary, onNavigate, onRefresh, globalSearch, setGlobalSearch, currentUser }) {
  const displayName = currentUser?.name || currentUser?.username || 'Admin';

  const [searchQuery, setSearchQuery] = useState(globalSearch || '');
  const [selectedFilter, setSelectedFilter] = useState('All');
  const [showFilterMenu, setShowFilterMenu] = useState(false);
  const [upcomingEvents, setUpcomingEvents] = useState([]);

  useEffect(() => {
    if (globalSearch !== undefined) {
      setSearchQuery(globalSearch);
    }
  }, [globalSearch]);

  const handleSearchChange = (val) => {
    setSearchQuery(val);
    if (setGlobalSearch) setGlobalSearch(val);
  };

  useEffect(() => {
    const fetchEvents = async () => {
      try {
        const res = await fetch('http://localhost:8080/api/events');
        if (res.ok) {
          const data = await res.json();
          setUpcomingEvents(data);
        }
      } catch (err) {
        setUpcomingEvents([
          { id: 1, eventName: "Annual NGO Fundraiser & Philanthropy Gala 2026", eventType: "Fundraiser", eventDate: "2026-10-15", venueLocation: "Taj Palace Convention Centre, Mumbai", coordinatorLead: "Ananya Gupta", status: "Invitation Sent", totalInvited: 500, registeredAttendees: 380, targetCapacity: 400, budgetAllocated: 500000.0 },
          { id: 2, eventName: "Rural Health Checkup & Free Medicine Camp", eventType: "Medical Camp", eventDate: "2026-08-20", venueLocation: "Community Hall, Madhubani Bihar", coordinatorLead: "Dr. Ramesh Nair", status: "Ongoing", totalInvited: 800, registeredAttendees: 650, targetCapacity: 800, budgetAllocated: 250000.0 },
          { id: 3, eventName: "Women Entrepreneurship & Skill Workshop", eventType: "Workshop", eventDate: "2026-06-10", venueLocation: "Self-Help Group Centre, Bhopal MP", coordinatorLead: "Sneha Patel", status: "Completed", totalInvited: 200, registeredAttendees: 195, targetCapacity: 200, budgetAllocated: 120000.0 }
        ]);
      }
    };
    fetchEvents();
  }, []);

  const filterOptions = ['All', 'This Month', 'This Quarter', 'This Fiscal Year'];

  const stats = [
    {
      title: 'Total Donations',
      value: `₹${(summary?.totalDonations || 3475000).toLocaleString('en-IN')}`,
      change: '+18.4% vs last month',
      icon: TrendingUp,
      color: '#2563eb',
      bgColor: '#eff6ff'
    },
    {
      title: 'Active Projects',
      value: summary?.activeProjects || 14,
      change: '2 new launched',
      icon: FolderGit2,
      color: '#10b981',
      bgColor: '#d1fae5'
    },
    {
      title: 'Beneficiaries Reached',
      value: (summary?.totalBeneficiaries || 25400).toLocaleString('en-IN'),
      change: '+1,200 this month',
      icon: Users,
      color: '#f59e0b',
      bgColor: '#fef3c7'
    },
    {
      title: 'Active Volunteers',
      value: summary?.activeVolunteers || 1250,
      change: '85 hrs contributed',
      icon: Award,
      color: '#8b5cf6',
      bgColor: '#f3e8ff'
    }
  ];

  const monthlyData = summary?.monthlyCharts || [
    { month: 'Jan', income: 420000, expense: 280000 },
    { month: 'Feb', income: 380000, expense: 310000 },
    { month: 'Mar', income: 510000, expense: 410000 },
    { month: 'Apr', income: 460000, expense: 350000 },
    { month: 'May', income: 600000, expense: 490000 },
    { month: 'Jun', income: 780000, expense: 520000 },
    { month: 'Jul', income: 850000, expense: 610000 }
  ];

  const maxVal = Math.max(...monthlyData.map(d => Math.max(d.income, d.expense)));

  return (
    <div style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '1.75rem' }}>
      
      {/* 🌟 WELCOME HERO BANNER (MATCHING ATTACHED SCREENSHOT FORMAT EXACTLY) */}
      <div
        style={{
          background: 'linear-gradient(135deg, #f5f3ff 0%, #ede9fe 50%, #fae8ff 100%)',
          border: '1px solid #e9d5ff',
          borderRadius: '20px',
          padding: '1.75rem 2.25rem',
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'space-between',
          position: 'relative',
          overflow: 'hidden',
          boxShadow: '0 10px 25px -5px rgba(124, 58, 237, 0.08)'
        }}
      >
        {/* Left Welcome Greetings & Quick Stat Pills */}
        <div style={{ flex: 1, zIndex: 2 }}>
          <h2 style={{ fontSize: '1.75rem', fontWeight: 800, color: '#3b0764', margin: 0, display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
            Welcome back, {displayName}! 👋
          </h2>
          <p style={{ fontSize: '0.9rem', color: '#6b21a8', marginTop: '0.4rem', fontWeight: 500 }}>
            Here's what's happening with Sanwaad Rehabilitation Centre today.
          </p>

          {/* Stat Pills */}
          <div style={{ display: 'flex', alignItems: 'center', gap: '1.25rem', marginTop: '1.5rem' }}>
            <div
              style={{
                background: 'rgba(255, 255, 255, 0.85)',
                backdropFilter: 'blur(8px)',
                border: '1px solid #e9d5ff',
                padding: '0.65rem 1.25rem',
                borderRadius: '14px',
                display: 'flex',
                alignItems: 'center',
                gap: '0.85rem',
                boxShadow: '0 2px 8px rgba(124, 58, 237, 0.06)'
              }}
            >
              <div style={{ width: '38px', height: '38px', borderRadius: '10px', background: '#f3e8ff', color: '#7e22ce', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
                <Calendar size={20} />
              </div>
              <div>
                <div style={{ fontSize: '1.2rem', fontWeight: 800, color: '#6b21a8', lineHeight: 1.1 }}>03</div>
                <div style={{ fontSize: '0.75rem', fontWeight: 700, color: '#7e22ce' }}>Upcoming Events</div>
              </div>
            </div>

            <div
              style={{
                background: 'rgba(255, 255, 255, 0.85)',
                backdropFilter: 'blur(8px)',
                border: '1px solid #e9d5ff',
                padding: '0.65rem 1.25rem',
                borderRadius: '14px',
                display: 'flex',
                alignItems: 'center',
                gap: '0.85rem',
                boxShadow: '0 2px 8px rgba(124, 58, 237, 0.06)'
              }}
            >
              <div style={{ width: '38px', height: '38px', borderRadius: '10px', background: '#fce7f3', color: '#db2777', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
                <Users size={20} />
              </div>
              <div>
                <div style={{ fontSize: '1.2rem', fontWeight: 800, color: '#9d174d', lineHeight: 1.1 }}>08</div>
                <div style={{ fontSize: '0.75rem', fontWeight: 700, color: '#be185d' }}>Pending Approvals</div>
              </div>
            </div>
          </div>
        </div>

        {/* Right Quote & Vector Graphic Art */}
        <div style={{ display: 'flex', alignItems: 'center', gap: '2rem', zIndex: 2 }}>
          <div style={{ textAlign: 'left', maxWidth: '280px' }}>
            <p style={{ fontSize: '0.95rem', fontWeight: 700, color: '#581c87', fontStyle: 'italic', lineHeight: 1.35, margin: 0 }}>
              “Alone we can do so little; together we can do so much.”
            </p>
            <span style={{ fontSize: '0.8rem', color: '#7e22ce', fontWeight: 600, marginTop: '0.4rem', display: 'block' }}>
              — Helen Keller
            </span>
          </div>

          {/* Hands holding heart Vector Art */}
          <div style={{ position: 'relative', width: '180px', height: '120px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
            <svg width="170" height="120" viewBox="0 0 200 140" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M100 75 C80 45, 40 45, 40 80 C40 105, 100 130, 100 130 C100 130, 160 105, 160 80 C160 45, 120 45, 100 75 Z" fill="url(#heartGradient)" />
              <path d="M25 125 C45 105, 75 90, 100 100" stroke="#7e22ce" strokeWidth="12" strokeLinecap="round" opacity="0.85" />
              <path d="M175 125 C155 105, 125 90, 100 100" stroke="#7e22ce" strokeWidth="12" strokeLinecap="round" opacity="0.85" />
              <circle cx="170" cy="40" r="4" fill="#a855f7" />
              <circle cx="30" cy="50" r="3" fill="#ec4899" />
              <defs>
                <linearGradient id="heartGradient" x1="40" y1="45" x2="160" y2="130" gradientUnits="userSpaceOnUse">
                  <stop stopColor="#ec4899" />
                  <stop offset="1" stopColor="#8b5cf6" />
                </linearGradient>
              </defs>
            </svg>
          </div>
        </div>
      </div>
      
      {/* DASHBOARD TOP TOOLBAR */}
      <div
        className="card"
        style={{
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'space-between',
          flexWrap: 'wrap',
          gap: '1rem',
          padding: '1.25rem 1.75rem',
          background: 'linear-gradient(135deg, #ffffff 0%, #f8fafc 100%)',
          borderLeft: '5px solid #2563eb'
        }}
      >
        <div>
          <h2 style={{ fontSize: '1.35rem', fontWeight: 800, color: '#0f172a' }}>
            Executive Impact Dashboard
          </h2>
          <p style={{ fontSize: '0.85rem', color: '#64748b', marginTop: '2px' }}>
            Real-time telemetry on donations, upcoming event schedules, project progression, and NGO compliance.
          </p>
        </div>

        <div style={{ display: 'flex', alignItems: 'center', gap: '0.85rem', flexWrap: 'wrap' }}>
          <div className="search-wrapper">
            <Search className="search-icon" size={16} />
            <input
              type="text"
              placeholder="Search telemetry..."
              className="search-input"
              value={searchQuery}
              onChange={(e) => setSearchQuery(e.target.value)}
            />
          </div>

          <div style={{ position: 'relative' }}>
            <button
              className="btn btn-secondary"
              onClick={() => setShowFilterMenu(!showFilterMenu)}
              style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}
            >
              <Filter size={16} />
              <span>{selectedFilter}</span>
            </button>

            {showFilterMenu && (
              <div
                className="card"
                style={{
                  position: 'absolute',
                  right: 0,
                  top: '110%',
                  zIndex: 50,
                  minWidth: '160px',
                  padding: '0.5rem',
                  boxShadow: '0 10px 15px -3px rgba(0,0,0,0.1)'
                }}
              >
                {filterOptions.map((option) => (
                  <button
                    key={option}
                    style={{
                      width: '100%',
                      textAlign: 'left',
                      padding: '0.5rem 0.75rem',
                      border: 'none',
                      background: selectedFilter === option ? '#f1f5f9' : 'transparent',
                      color: selectedFilter === option ? '#2563eb' : '#334155',
                      fontWeight: selectedFilter === option ? 700 : 500,
                      borderRadius: '6px',
                      cursor: 'pointer',
                      fontSize: '0.825rem'
                    }}
                    onClick={() => {
                      setSelectedFilter(option);
                      setShowFilterMenu(false);
                    }}
                  >
                    {option}
                  </button>
                ))}
              </div>
            )}
          </div>

          <button
            className="btn btn-secondary"
            onClick={onRefresh}
            title="Refresh Metrics"
            style={{ padding: '0.6rem' }}
          >
            <RefreshCw size={16} />
          </button>
        </div>
      </div>

      {/* STATS OVERVIEW CARDS */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.25rem' }}>
        {stats.map((stat, idx) => {
          const Icon = stat.icon;
          return (
            <div
              key={idx}
              className="card"
              style={{
                display: 'flex',
                alignItems: 'center',
                gap: '1.25rem',
                padding: '1.25rem'
              }}
            >
              <div
                style={{
                  width: '52px',
                  height: '52px',
                  borderRadius: '12px',
                  background: stat.bgColor,
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'center',
                  flexShrink: 0
                }}
              >
                <Icon size={26} color={stat.color} />
              </div>
              <div>
                <span style={{ fontSize: '0.8rem', fontWeight: 600, color: '#64748b' }}>
                  {stat.title}
                </span>
                <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#0f172a', margin: '2px 0' }}>
                  {stat.value}
                </h3>
                <span style={{ fontSize: '0.75rem', fontWeight: 600, color: '#10b981' }}>
                  {stat.change}
                </span>
              </div>
            </div>
          );
        })}
      </div>

      {/* 📅 UPCOMING EVENTS & PROGRAM SCHEDULE WIDGET */}
      <div className="card" style={{ padding: '1.5rem', borderLeft: '5px solid #7e22ce' }}>
        <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: '1.25rem' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
            <div style={{ width: '42px', height: '42px', background: '#f3e8ff', borderRadius: '10px', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
              <Calendar size={22} color="#7e22ce" />
            </div>
            <div>
              <h3 style={{ fontSize: '1.2rem', fontWeight: 800, color: '#0f172a' }}>Upcoming Events & Program Schedule</h3>
              <p style={{ fontSize: '0.825rem', color: '#64748b' }}>Scheduled NGO fundraising galas, health camps, workshops, and community invitations</p>
            </div>
          </div>
          {onNavigate && (
            <button 
              className="btn btn-secondary" 
              onClick={() => onNavigate('events')}
              style={{ fontSize: '0.825rem', fontWeight: 700, display: 'inline-flex', alignItems: 'center', gap: '0.4rem', color: '#7e22ce', borderColor: '#d8b4fe' }}
            >
              Go to Event Management <ChevronRight size={16} />
            </button>
          )}
        </div>

        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(3, 1fr)', gap: '1.25rem' }}>
          {upcomingEvents.map((evt) => (
            <div 
              key={evt.id} 
              style={{
                padding: '1.25rem',
                borderRadius: '10px',
                background: '#faf5ff',
                border: '1px solid #e9d5ff',
                display: 'flex',
                flexDirection: 'column',
                justify: 'space-between',
                boxShadow: '0 2px 4px rgba(0,0,0,0.02)'
              }}
            >
              <div>
                <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: '0.5rem' }}>
                  <span className="badge" style={{ background: '#7e22ce', color: '#ffffff', fontWeight: 700, fontSize: '0.72rem' }}>
                    {evt.eventType || 'Event'}
                  </span>
                  <span className={`badge badge-${(evt.status || 'upcoming').toLowerCase().replace(' ', '-')}`}>
                    {evt.status || 'Scheduled'}
                  </span>
                </div>

                <h4 style={{ fontSize: '0.98rem', fontWeight: 800, color: '#0f172a', lineHeight: 1.3, marginBottom: '0.6rem' }}>
                  {evt.eventName}
                </h4>

                <div style={{ display: 'flex', flexDirection: 'column', gap: '0.35rem', fontSize: '0.8rem', color: '#475569' }}>
                  <div style={{ display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Calendar size={14} color="#7e22ce" />
                    <strong>Date:</strong> {evt.eventDate}
                  </div>
                  <div style={{ display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <MapPin size={14} color="#dc2626" />
                    <strong>Venue:</strong> {evt.venueLocation}
                  </div>
                  <div style={{ display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                    <Users size={14} color="#2563eb" />
                    <strong>Lead & Capacity:</strong> {evt.coordinatorLead} • ({evt.registeredAttendees || 0}/{evt.targetCapacity || 0} Registered)
                  </div>
                </div>
              </div>

              {onNavigate && (
                <button
                  className="btn btn-primary"
                  onClick={() => onNavigate('events')}
                  style={{ marginTop: '1rem', width: '100%', justifyContent: 'center', fontSize: '0.8rem', background: '#7e22ce' }}
                >
                  <Ticket size={14} /> Manage Event Details
                </button>
              )}
            </div>
          ))}
        </div>
      </div>

      {/* TELEMETRY & APPROVALS GRID */}
      <div style={{ display: 'grid', gridTemplateColumns: '2fr 1fr', gap: '1.5rem' }}>
        
        {/* Income vs Expense Bar Chart */}
        <div className="card" style={{ display: 'flex', flexDirection: 'column', justifyContent: 'space-between' }}>
          <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: '1rem' }}>
            <div>
              <h3 style={{ fontSize: '1.1rem', fontWeight: 700, color: '#0f172a' }}>Monthly Income & Expense Telemetry</h3>
              <p style={{ fontSize: '0.8rem', color: '#64748b' }}>Comparison of donations received vs grant deployments (FY 2026)</p>
            </div>

            <div style={{ display: 'flex', alignItems: 'center', gap: '1rem', fontSize: '0.8rem', fontWeight: 600 }}>
              <span style={{ display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                <span style={{ width: 10, height: 10, borderRadius: '50%', background: '#2563eb' }}></span> Income (₹)
              </span>
              <span style={{ display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                <span style={{ width: 10, height: 10, borderRadius: '50%', background: '#f59e0b' }}></span> Expenses (₹)
              </span>
            </div>
          </div>

          <div style={{ height: '240px', display: 'flex', alignItems: 'flex-end', justifyContent: 'space-between', gap: '1rem', padding: '1rem 0', borderBottom: '1px solid #e2e8f0' }}>
            {monthlyData.map((d, i) => {
              const incPct = (d.income / maxVal) * 100;
              const expPct = (d.expense / maxVal) * 100;
              return (
                <div key={i} style={{ flex: 1, display: 'flex', flexDirection: 'column', alignItems: 'center', gap: '0.5rem', height: '100%', justifyContent: 'flex-end' }}>
                  <div style={{ display: 'flex', alignItems: 'flex-end', gap: '4px', width: '100%', justifyContent: 'center', height: '100%' }}>
                    <div
                      style={{
                        width: '40%',
                        maxBytes: '24px',
                        height: `${incPct}%`,
                        background: 'linear-gradient(180deg, #3b82f6 0%, #1d4ed8 100%)',
                        borderRadius: '4px 4px 0 0',
                        transition: 'height 0.4s ease'
                      }}
                      title={`Income: ₹${d.income.toLocaleString()}`}
                    ></div>
                    <div
                      style={{
                        width: '40%',
                        maxBytes: '24px',
                        height: `${expPct}%`,
                        background: 'linear-gradient(180deg, #fbbf24 0%, #d97706 100%)',
                        borderRadius: '4px 4px 0 0',
                        transition: 'height 0.4s ease'
                      }}
                      title={`Expense: ₹${d.expense.toLocaleString()}`}
                    ></div>
                  </div>
                  <span style={{ fontSize: '0.75rem', fontWeight: 600, color: '#64748b' }}>{d.month}</span>
                </div>
              );
            })}
          </div>
        </div>

        {/* Pending Approvals Widget */}
        <div className="card" style={{ display: 'flex', flexDirection: 'column' }}>
          <h3 style={{ fontSize: '1.1rem', fontWeight: 700, color: '#0f172a', marginBottom: '0.25rem' }}>
            Pending Approvals
          </h3>
          <p style={{ fontSize: '0.8rem', color: '#64748b', marginBottom: '1.25rem' }}>
            Action items requiring Super Admin verification
          </p>

          <div style={{ display: 'flex', flexDirection: 'column', gap: '0.85rem', flex: 1 }}>
            {(summary?.pendingApprovals || [
              { id: '101', title: '80G Tax Exemption Certificate Request', requester: 'Rajesh Kumar', type: 'Tax Certificate', date: '2026-07-29' },
              { id: '102', title: 'Voucher #VOUCH-1004 Expense Approval (₹45,000)', requester: 'Karan Malhotra', type: 'Finance Voucher', date: '2026-07-30' },
              { id: '103', title: 'New Volunteer Skill Endorsement', requester: 'Sneha Patel', type: 'Volunteer', date: '2026-07-31' }
            ]).map((app) => (
              <div
                key={app.id}
                style={{
                  padding: '0.85rem',
                  borderRadius: '8px',
                  background: '#f8fafc',
                  border: '1px solid #e2e8f0',
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'space-between'
                }}
              >
                <div>
                  <h4 style={{ fontSize: '0.85rem', fontWeight: 700, color: '#0f172a', lineHeight: 1.2 }}>{app.title}</h4>
                  <p style={{ fontSize: '0.75rem', color: '#64748b', marginTop: '2px' }}>Requested by {app.requester} • {app.date}</p>
                </div>
                <button
                  className="btn btn-primary"
                  style={{ padding: '0.35rem 0.7rem', fontSize: '0.75rem' }}
                  onClick={() => alert(`Approved request: ${app.title}`)}
                >
                  Approve
                </button>
              </div>
            ))}
          </div>
        </div>
      </div>

      {/* RECENT ACTIVITY STREAM */}
      <div className="card">
        <h3 style={{ fontSize: '1.1rem', fontWeight: 700, color: '#0f172a', marginBottom: '1rem' }}>
          Recent Activity Stream
        </h3>
        <div style={{ display: 'flex', flexDirection: 'column', gap: '0.85rem' }}>
          {(summary?.recentActivities || [
            { id: '1', time: '10 mins ago', user: 'Tata Trusts', action: 'Donated ₹500,000 via NetBanking for Rural Education' },
            { id: '2', time: '1 hour ago', user: 'Meenakshi Das', action: 'Approved Voucher VOUCH-1002 (₹120,000 Relief Kits)' },
            { id: '3', time: '3 hours ago', user: 'Karan Malhotra', action: 'Updated progress on Project Vidya 2026 (1,450 children reached)' },
            { id: '4', time: '5 hours ago', user: 'Ananya Gupta', action: 'Logged 8 hours of volunteering for Shiksha Mission' }
          ]).map((act) => (
            <div
              key={act.id}
              style={{
                display: 'flex',
                alignItems: 'center',
                gap: '1rem',
                padding: '0.75rem 1rem',
                borderRadius: '8px',
                background: '#f8fafc',
                border: '1px solid #f1f5f9'
              }}
            >
              <div style={{ width: 32, height: 32, borderRadius: '50%', background: '#eff6ff', color: '#2563eb', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
                <Clock size={16} />
              </div>
              <div style={{ flex: 1 }}>
                <span style={{ fontSize: '0.875rem', color: '#0f172a', fontWeight: 600 }}>{act.user}</span>
                <span style={{ fontSize: '0.875rem', color: '#475569', marginLeft: '6px' }}>{act.action}</span>
              </div>
              <span style={{ fontSize: '0.75rem', color: '#94a3b8', fontWeight: 500 }}>{act.time}</span>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
