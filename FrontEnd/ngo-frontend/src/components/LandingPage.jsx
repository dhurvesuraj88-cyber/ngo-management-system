import React, { useState } from 'react';
import {
  Heart,
  Users,
  Award,
  ShieldCheck,
  ArrowRight,
  CheckCircle,
  TrendingUp,
  Building2,
  Globe,
  Sparkles,
  PhoneCall,
  Mail,
  MapPin,
  X,
  CreditCard,
  UserCheck,
  UserPlus,
  LogIn,
  Handshake,
  Download,
  BookOpen,
  Activity,
  Zap,
  DollarSign,
  PieChart,
  Smile,
  Shield
} from 'lucide-react';

export default function LandingPage({ onOpenLogin, onOpenRegister, onOpenPortal }) {
  const [showDonateModal, setShowDonateModal] = useState(false);
  const [selectedCampaign, setSelectedCampaign] = useState(null);
  const [donationAmount, setDonationAmount] = useState(1000);
  const [donorName, setDonorName] = useState('');
  const [donorEmail, setDonorEmail] = useState('');
  const [donationFrequency, setDonationFrequency] = useState('Monthly'); // 'Monthly' | 'One-Time'
  const [need80G, setNeed80G] = useState(true);
  const [donationSuccess, setDonationSuccess] = useState(false);

  const [showVolunteerModal, setShowVolunteerModal] = useState(false);
  const [volSuccess, setVolSuccess] = useState(false);
  const [volName, setVolName] = useState('');
  const [volEmail, setVolEmail] = useState('');
  const [volSkill, setVolSkill] = useState('Teaching');

  const campaigns = [
    {
      id: 1,
      title: "Shiksha Rural Education Mission",
      category: "Education",
      target: 1000000,
      raised: 750000,
      image: "https://images.unsplash.com/photo-1509062522246-3755977927d7?auto=format&fit=crop&w=600&q=80",
      description: "Equipping 2,000+ underprivileged children in Rajasthan with solar-powered smart digital classrooms & annual learning kits.",
      impactNote: "₹1,000 educates 1 child for a full quarter"
    },
    {
      id: 2,
      title: "Health & Clean Water Initiative",
      category: "Healthcare",
      target: 500000,
      raised: 380000,
      image: "https://images.unsplash.com/photo-1576091160399-112ba8d25d1d?auto=format&fit=crop&w=600&q=80",
      description: "Deploying solar-powered RO water purification units and mobile health clinic vans in remote tribal villages.",
      impactNote: "₹2,500 provides clean water for an entire family"
    },
    {
      id: 3,
      title: "Women Micro-Entrepreneurship",
      category: "Livelihood",
      target: 800000,
      raised: 800000,
      image: "https://images.unsplash.com/photo-1542838132-92c53300491e?auto=format&fit=crop&w=600&q=80",
      description: "Providing vocational tailoring, artisan craft workshops, and micro-capital grants to 500 rural women entrepreneurs.",
      impactNote: "₹5,000 funds a full artisan tailoring kit"
    },
    {
      id: 4,
      title: "Disaster Relief & Emergency Rehab",
      category: "Disaster Relief",
      target: 600000,
      raised: 420000,
      image: "https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?auto=format&fit=crop&w=600&q=80",
      description: "Providing immediate dry-ration food kits, emergency shelter, and hygiene supplies to flood-affected communities.",
      impactNote: "₹500 provides emergency ration kit for 1 week"
    }
  ];

  const stories = [
    {
      name: "Pooja Sharma",
      age: "14 Years Old • Rajasthan",
      story: "Before SANWAAD established the Smart Digital Classroom, I had to walk 6 km every day to attend school. Now I have access to computer learning and scored 92% in my exams!",
      image: "https://images.unsplash.com/photo-1544717305-2782549b5136?auto=format&fit=crop&w=400&q=80",
      category: "Education Beneficiary"
    },
    {
      name: "Sunita Devi",
      age: "Self-Help Group Leader • MP",
      story: "The micro-grant and tailoring workshop enabled me to open my own boutique. Today I employ 4 women from my village and support my children's higher education.",
      image: "https://images.unsplash.com/photo-1573496359142-b8d87734a5a2?auto=format&fit=crop&w=400&q=80",
      category: "Women Entrepreneur"
    },
    {
      name: "Ramesh Kumar",
      age: "Farmer • Bihar",
      story: "The solar RO water plant in our village reduced waterborne illnesses by 90%. Our children are healthier, and medical expenses dropped drastically.",
      image: "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&w=400&q=80",
      category: "Health Program"
    }
  ];

  const handleDonateSubmit = (e) => {
    e.preventDefault();
    setDonationSuccess(true);
  };

  const handleVolunteerSubmit = (e) => {
    e.preventDefault();
    setVolSuccess(true);
  };

  const getAmountImpactText = (amt) => {
    if (amt <= 500) return "Provides emergency dry-ration kits for 1 family for a week.";
    if (amt <= 1000) return "Sponsors 1 child's smart classroom education & learning kit for a quarter.";
    if (amt <= 2500) return "Provides clean drinking water & basic medical screening for 1 household.";
    return "Funds vocational training & micro-capital equipment for a rural woman entrepreneur.";
  };

  return (
    <div style={{ background: '#fdfbf7', color: '#1c1917', minHeight: '100vh', fontFamily: "'Inter', sans-serif" }}>
      {/* 1. TOP ANNOUNCEMENT BAR */}
      <div style={{ background: 'linear-gradient(90deg, #064e3b 0%, #047857 100%)', color: '#a7f3d0', padding: '0.45rem 2rem', fontSize: '0.8rem', fontWeight: 600, display: 'flex', alignItems: 'center', justifyContent: 'space-between', borderBottom: '1px solid rgba(255,255,255,0.1)' }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem' }}>
          <span style={{ background: '#f59e0b', color: '#0f172a', padding: '0.15rem 0.55rem', borderRadius: '4px', fontSize: '0.7rem', fontWeight: 800, letterSpacing: '0.04em' }}>
            50% TAX DEDUCTION
          </span>
          <span>All contributions are eligible for instant 80G Tax Exemption Certificates under the Income Tax Act.</span>
        </div>
        <div style={{ display: 'flex', alignItems: 'center', gap: '1.5rem' }}>
          <span>📞 Helpline: 1800-246-8000</span>
          <span>✉️ contact@sanwaad.org</span>
        </div>
      </div>

      {/* 2. PUBLIC HEADER NAVBAR */}
      <header
        style={{
          background: 'rgba(6, 44, 34, 0.96)',
          backdropFilter: 'blur(10px)',
          color: 'white',
          position: 'sticky',
          top: 0,
          zIndex: 50,
          borderBottom: '1px solid rgba(255,255,255,0.1)',
          padding: '0.9rem 3rem',
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'space-between'
        }}
      >
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.85rem', cursor: 'pointer' }} onClick={() => window.scrollTo({ top: 0, behavior: 'smooth' })}>
          <div style={{ width: 44, height: 44, borderRadius: 10, background: '#ffffff', padding: '3px', display: 'flex', alignItems: 'center', justifyContent: 'center', boxShadow: '0 4px 12px rgba(255, 255, 255, 0.2)', flexShrink: 0 }}>
            <img src="/logo.png" alt="SANWAAD Logo" style={{ width: '100%', height: '100%', objectFit: 'contain' }} />
          </div>
          <div>
            <h1 style={{ fontSize: '1.2rem', fontWeight: 800, letterSpacing: '-0.02em', color: '#ffffff', lineHeight: 1.1 }}>SANWAAD REHABILITATION CENTRE</h1>
            <p style={{ fontSize: '0.7rem', color: '#a7f3d0', fontWeight: 700, letterSpacing: '0.06em', textTransform: 'uppercase', marginTop: '2px' }}>UNDERSTAND | SUPPORT | EMPOWER</p>
          </div>
        </div>

        <nav style={{ display: 'flex', alignItems: 'center', gap: '1.75rem', fontSize: '0.875rem', fontWeight: 600 }}>
          {[
            { label: 'Causes & Missions', href: '#causes' },
            { label: 'Financial Governance', href: '#transparency' },
            { label: 'Impact Stories', href: '#stories' },
            { label: '80G Tax Exemption', href: '#compliance' }
          ].map((link, idx) => (
            <a
              key={idx}
              href={link.href}
              style={{
                color: '#ecfdf5',
                textDecoration: 'none',
                padding: '0.35rem 0.5rem',
                borderRadius: '6px',
                transition: 'all 0.25s cubic-bezier(0.4, 0, 0.2, 1)',
                display: 'inline-block'
              }}
              onMouseOver={(e) => {
                e.currentTarget.style.color = '#fbbf24';
                e.currentTarget.style.transform = 'translateY(-2px)';
                e.currentTarget.style.textShadow = '0 0 10px rgba(251, 191, 36, 0.4)';
              }}
              onMouseOut={(e) => {
                e.currentTarget.style.color = '#ecfdf5';
                e.currentTarget.style.transform = 'translateY(0)';
                e.currentTarget.style.textShadow = 'none';
              }}
            >
              {link.label}
            </a>
          ))}
          
          <button
            onClick={() => {
              setSelectedCampaign(campaigns[0]);
              setShowDonateModal(true);
            }}
            style={{
              background: 'linear-gradient(135deg, #e11d48 0%, #be123c 100%)',
              color: '#ffffff',
              border: 'none',
              padding: '0.65rem 1.4rem',
              borderRadius: '8px',
              fontWeight: 700,
              cursor: 'pointer',
              display: 'flex',
              alignItems: 'center',
              gap: '0.4rem',
              boxShadow: '0 4px 14px rgba(225, 29, 72, 0.4)',
              fontSize: '0.85rem',
              transition: 'all 0.25s cubic-bezier(0.4, 0, 0.2, 1)'
            }}
            onMouseOver={(e) => {
              e.currentTarget.style.transform = 'translateY(-2px) scale(1.03)';
              e.currentTarget.style.boxShadow = '0 6px 20px rgba(225, 29, 72, 0.65)';
            }}
            onMouseOut={(e) => {
              e.currentTarget.style.transform = 'translateY(0) scale(1)';
              e.currentTarget.style.boxShadow = '0 4px 14px rgba(225, 29, 72, 0.4)';
            }}
          >
            <Heart size={16} fill="#ffffff" /> Donate Now
          </button>

          <button
            onClick={onOpenLogin}
            style={{
              background: 'linear-gradient(135deg, #2563eb 0%, #3b82f6 50%, #1d4ed8 100%)',
              color: '#ffffff',
              border: '1px solid rgba(255, 255, 255, 0.3)',
              padding: '0.65rem 1.4rem',
              borderRadius: '8px',
              fontWeight: 800,
              cursor: 'pointer',
              display: 'flex',
              alignItems: 'center',
              gap: '0.5rem',
              fontSize: '0.85rem',
              letterSpacing: '0.02em',
              boxShadow: '0 4px 16px rgba(37, 99, 235, 0.45)',
              transition: 'all 0.25s cubic-bezier(0.4, 0, 0.2, 1)'
            }}
            onMouseOver={(e) => {
              e.currentTarget.style.transform = 'translateY(-2px) scale(1.03)';
              e.currentTarget.style.boxShadow = '0 6px 22px rgba(59, 130, 246, 0.65)';
            }}
            onMouseOut={(e) => {
              e.currentTarget.style.transform = 'translateY(0) scale(1)';
              e.currentTarget.style.boxShadow = '0 4px 16px rgba(37, 99, 235, 0.45)';
            }}
          >
            <LogIn size={16} color="#ffffff" /> Login
          </button>
        </nav>
      </header>

      {/* 3. HERO BANNER WITH VIBRANT EMERALD & WARM CRIMSON PALETTE */}
      <section
        style={{
          background: 'linear-gradient(135deg, #042f2e 0%, #065f46 55%, #0f766e 100%)',
          color: 'white',
          padding: '4.5rem 3rem 6rem 3rem',
          position: 'relative',
          overflow: 'hidden'
        }}
      >
        <div style={{ position: 'absolute', top: 0, left: 0, right: 0, bottom: 0, background: 'radial-gradient(circle at 75% 25%, rgba(52, 211, 153, 0.2), transparent 60%)', pointerEvents: 'none' }}></div>

        <div style={{ maxWidth: '1200px', margin: '0 auto', display: 'grid', gridTemplateColumns: '1.2fr 0.8fr', gap: '3.5rem', alignItems: 'center', position: 'relative', zIndex: 10 }}>
          {/* Hero Left Content */}
          <div>
            <span style={{ display: 'inline-flex', alignItems: 'center', gap: '0.5rem', background: 'rgba(255,255,255,0.12)', border: '1px solid rgba(255,255,255,0.2)', color: '#fbbf24', padding: '0.4rem 1rem', borderRadius: '9999px', fontSize: '0.825rem', fontWeight: 700, marginBottom: '1.25rem' }}>
              <Sparkles size={15} color="#fbbf24" /> 12A & 80G Certified Non-Profit • 100% Tax Exemption
            </span>
            <h1 style={{ fontSize: '3rem', fontWeight: 800, lineHeight: 1.15, marginBottom: '1.25rem', letterSpacing: '-0.02em', color: '#ffffff' }}>
              Rebuilding Lives, Restoring Hope & Empowering Rural India
            </h1>
            <p style={{ fontSize: '1.05rem', color: '#a7f3d0', lineHeight: 1.6, marginBottom: '2rem', fontWeight: 400 }}>
              SANWAAD REHABILITATION CENTRE is a premier non-profit dedicated to uplifting rural communities. We deliver transparent, high-impact programs in digital education, accessible healthcare, and sustainable livelihood.
            </p>

            <div style={{ display: 'flex', alignItems: 'center', gap: '1.5rem', flexWrap: 'wrap' }}>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', fontSize: '0.85rem', color: '#ecfdf5', fontWeight: 600 }}>
                <CheckCircle size={18} color="#6ee7b7" /> 50% Tax Exemption (80G)
              </div>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', fontSize: '0.85rem', color: '#ecfdf5', fontWeight: 600 }}>
                <CheckCircle size={18} color="#6ee7b7" /> Audited Financial Trails
              </div>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', fontSize: '0.85rem', color: '#ecfdf5', fontWeight: 600 }}>
                <CheckCircle size={18} color="#6ee7b7" /> Direct Ground Delivery
              </div>
            </div>
          </div>

          {/* Hero Right Giving Widget Box */}
          <div style={{ background: '#ffffff', borderRadius: '20px', padding: '2rem', color: '#1c1917', boxShadow: '0 20px 40px rgba(0,0,0,0.3)', border: '1px solid #f3f4f6' }}>
            <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: '1.25rem' }}>
              <h3 style={{ fontSize: '1.2rem', fontWeight: 800, color: '#065f46', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
                <Heart size={20} color="#e11d48" fill="#e11d48" /> Support Our Cause
              </h3>
              <span style={{ fontSize: '0.75rem', background: '#fef3c7', color: '#92400e', padding: '0.2rem 0.65rem', borderRadius: '9999px', fontWeight: 800 }}>
                80G Eligible
              </span>
            </div>

            {/* Frequency Selector */}
            <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '0.5rem', background: '#f3f4f6', padding: '0.25rem', borderRadius: '10px', marginBottom: '1.25rem' }}>
              <button
                type="button"
                onClick={() => setDonationFrequency('Monthly')}
                style={{
                  padding: '0.5rem',
                  borderRadius: '8px',
                  border: 'none',
                  background: donationFrequency === 'Monthly' ? '#065f46' : 'transparent',
                  color: donationFrequency === 'Monthly' ? '#ffffff' : '#57534e',
                  fontWeight: 700,
                  fontSize: '0.825rem',
                  cursor: 'pointer'
                }}
              >
                🔄 Give Monthly
              </button>
              <button
                type="button"
                onClick={() => setDonationFrequency('One-Time')}
                style={{
                  padding: '0.5rem',
                  borderRadius: '8px',
                  border: 'none',
                  background: donationFrequency === 'One-Time' ? '#065f46' : 'transparent',
                  color: donationFrequency === 'One-Time' ? '#ffffff' : '#57534e',
                  fontWeight: 700,
                  fontSize: '0.825rem',
                  cursor: 'pointer'
                }}
              >
                💝 Give One-Time
              </button>
            </div>

            {/* Amount Preset Chips */}
            <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '0.5rem', marginBottom: '1rem' }}>
              {[500, 1000, 2500, 5000].map((amt) => (
                <button
                  key={amt}
                  type="button"
                  onClick={() => setDonationAmount(amt)}
                  style={{
                    padding: '0.65rem 0.25rem',
                    borderRadius: '10px',
                    border: donationAmount === amt ? '2px solid #059669' : '1px solid #e7e5e4',
                    background: donationAmount === amt ? '#ecfdf5' : '#ffffff',
                    color: donationAmount === amt ? '#047857' : '#292524',
                    fontWeight: 800,
                    fontSize: '0.9rem',
                    cursor: 'pointer',
                    transition: 'all 0.15s ease'
                  }}
                >
                  ₹{amt}
                </button>
              ))}
            </div>

            {/* Dynamic Impact Note */}
            <div style={{ background: '#fefce8', padding: '0.75rem 1rem', borderRadius: '10px', border: '1px solid #fef08a', fontSize: '0.8rem', color: '#854d0e', fontWeight: 600, marginBottom: '1.25rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
              <Zap size={16} color="#d97706" />
              <span>{getAmountImpactText(donationAmount)}</span>
            </div>

            <button
              onClick={() => {
                setSelectedCampaign(campaigns[0]);
                setShowDonateModal(true);
              }}
              style={{
                width: '100%',
                padding: '0.85rem',
                borderRadius: '12px',
                background: 'linear-gradient(135deg, #e11d48 0%, #be123c 100%)',
                color: '#ffffff',
                fontWeight: 800,
                fontSize: '1rem',
                border: 'none',
                cursor: 'pointer',
                display: 'flex',
                alignItems: 'center',
                justifyContent: 'center',
                gap: '0.5rem',
                boxShadow: '0 6px 18px rgba(225, 29, 72, 0.4)'
              }}
            >
              <Heart size={18} fill="#ffffff" /> Donate ₹{Number(donationAmount).toLocaleString('en-IN')} {donationFrequency === 'Monthly' ? '/ Month' : ''}
            </button>
          </div>
        </div>
      </section>

      {/* 4. LIVE IMPACT METRICS BAR */}
      <section style={{ marginTop: '-2.5rem', padding: '0 3rem', position: 'relative', zIndex: 20 }}>
        <div style={{ maxWidth: '1150px', margin: '0 auto', display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.5rem' }}>
          {[
            { label: 'Total Contributions Raised', value: '₹3.47 Cr+', icon: TrendingUp, color: '#059669' },
            { label: 'Lives Directly Empowered', value: '25,400+', icon: Users, color: '#d97706' },
            { label: 'Smart Classrooms Active', value: '120 Units', icon: BookOpen, color: '#2563eb' },
            { label: 'Efficiency & Audit Score', value: '98.4%', icon: ShieldCheck, color: '#e11d48' }
          ].map((stat, i) => {
            const Icon = stat.icon;
            return (
              <div key={i} className="card" style={{ display: 'flex', alignItems: 'center', gap: '1.25rem', padding: '1.6rem 1.5rem', boxShadow: '0 10px 30px rgba(0,0,0,0.06)', borderRadius: '16px', background: '#ffffff', border: '1px solid #f3f4f6' }}>
                <div style={{ width: 52, height: 52, borderRadius: 14, background: `${stat.color}15`, color: stat.color, display: 'flex', alignItems: 'center', justifyContent: 'center', flexShrink: 0 }}>
                  <Icon size={26} />
                </div>
                <div>
                  <h3 style={{ fontSize: '1.5rem', fontWeight: 800, color: '#1c1917', lineHeight: 1.1 }}>{stat.value}</h3>
                  <p style={{ fontSize: '0.8rem', color: '#78716c', fontWeight: 600, marginTop: '3px' }}>{stat.label}</p>
                </div>
              </div>
            );
          })}
        </div>
      </section>

      {/* 5. FEATURED CAUSES / CAMPAIGNS SECTION */}
      <section id="causes" style={{ padding: '6rem 3rem 4rem 3rem' }}>
        <div style={{ maxWidth: '1150px', margin: '0 auto' }}>
          <div style={{ textAlign: 'center', marginBottom: '3.5rem' }}>
            <span style={{ fontSize: '0.85rem', fontWeight: 700, color: '#059669', textTransform: 'uppercase', letterSpacing: '0.06em' }}>Grassroots Initiatives</span>
            <h2 style={{ fontSize: '2.25rem', fontWeight: 800, color: '#064e3b', marginTop: '0.4rem' }}>Featured Urgent Campaigns</h2>
            <p style={{ fontSize: '1rem', color: '#78716c', marginTop: '0.5rem', maxWidth: '650px', margin: '0.5rem auto 0 auto' }}>
              Choose a cause close to your heart. Every program is monitored in real-time with full financial audit trails.
            </p>
          </div>

          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.5rem' }}>
            {campaigns.map((camp) => {
              const pct = Math.min(100, Math.round((camp.raised / camp.target) * 100));
              return (
                <div key={camp.id} className="card" style={{ padding: 0, overflow: 'hidden', display: 'flex', flexDirection: 'column', borderRadius: '16px', border: '1px solid #e7e5e4', background: '#ffffff', boxShadow: '0 4px 15px rgba(0,0,0,0.04)' }}>
                  <div style={{ height: 180, background: `#cbd5e1 url(${camp.image}) center/cover no-repeat`, position: 'relative' }}>
                    <span style={{ position: 'absolute', top: 12, left: 12, background: '#065f46', color: 'white', padding: '0.3rem 0.75rem', borderRadius: 9999, fontSize: '0.725rem', fontWeight: 700 }}>
                      {camp.category}
                    </span>
                  </div>

                  <div style={{ padding: '1.25rem', flex: 1, display: 'flex', flexDirection: 'column' }}>
                    <h3 style={{ fontSize: '1.05rem', fontWeight: 700, color: '#1c1917', marginBottom: '0.4rem', lineHeight: 1.3 }}>{camp.title}</h3>
                    <p style={{ fontSize: '0.8rem', color: '#78716c', lineHeight: 1.5, marginBottom: '1.25rem', flex: 1 }}>{camp.description}</p>

                    {/* Progress Bar */}
                    <div style={{ marginBottom: '1.15rem' }}>
                      <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.8rem', fontWeight: 700, marginBottom: '0.35rem' }}>
                        <span style={{ color: '#1c1917' }}>Raised: ₹{camp.raised.toLocaleString('en-IN')}</span>
                        <span style={{ color: '#059669' }}>{pct}%</span>
                      </div>
                      <div style={{ height: 7, background: '#e7e5e4', borderRadius: 9999, overflow: 'hidden' }}>
                        <div style={{ width: `${pct}%`, height: '100%', background: 'linear-gradient(90deg, #059669, #047857)', borderRadius: 9999 }}></div>
                      </div>
                      <div style={{ fontSize: '0.725rem', color: '#a8a29e', marginTop: '0.35rem' }}>
                        Goal: ₹{camp.target.toLocaleString('en-IN')}
                      </div>
                    </div>

                    <button
                      className="btn"
                      onClick={() => {
                        setSelectedCampaign(camp);
                        setShowDonateModal(true);
                      }}
                      style={{ width: '100%', justifyContent: 'center', fontSize: '0.825rem', padding: '0.65rem', background: '#e11d48', color: '#ffffff', fontWeight: 700, borderRadius: '8px', border: 'none', cursor: 'pointer', display: 'flex', alignItems: 'center', gap: '0.4rem' }}
                    >
                      <Heart size={15} fill="#ffffff" /> Support Cause
                    </button>
                  </div>
                </div>
              );
            })}
          </div>
        </div>
      </section>

      {/* 6. TRANSPARENCY & FINANCIAL GOVERNANCE */}
      <section id="transparency" style={{ background: '#ffffff', padding: '5.5rem 3rem', borderTop: '1px solid #e7e5e4', borderBottom: '1px solid #e7e5e4' }}>
        <div style={{ maxWidth: '1150px', margin: '0 auto', display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '4rem', alignItems: 'center' }}>
          <div>
            <span style={{ fontSize: '0.85rem', fontWeight: 700, color: '#059669', textTransform: 'uppercase', letterSpacing: '0.06em' }}>100% Financial Accountability</span>
            <h2 style={{ fontSize: '2.25rem', fontWeight: 800, color: '#064e3b', marginTop: '0.4rem', marginBottom: '1rem' }}>
              Where Every Rupee of Your Contribution Goes
            </h2>
            <p style={{ fontSize: '0.975rem', color: '#78716c', lineHeight: 1.6, marginBottom: '2rem' }}>
              We adhere to global NGO governance standards. 88% of all funds are deployed directly into grassroots project implementation.
            </p>

            <div style={{ display: 'flex', flexDirection: 'column', gap: '1.25rem' }}>
              <div>
                <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.875rem', fontWeight: 700, color: '#1c1917', marginBottom: '0.35rem' }}>
                  <span>Direct Beneficiary Program Delivery</span>
                  <span style={{ color: '#059669' }}>88%</span>
                </div>
                <div style={{ height: 10, background: '#e7e5e4', borderRadius: 9999, overflow: 'hidden' }}>
                  <div style={{ width: '88%', height: '100%', background: '#059669', borderRadius: 9999 }}></div>
                </div>
              </div>

              <div>
                <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.875rem', fontWeight: 700, color: '#1c1917', marginBottom: '0.35rem' }}>
                  <span>Audits, Governance & Statutory Compliance</span>
                  <span style={{ color: '#2563eb' }}>7%</span>
                </div>
                <div style={{ height: 10, background: '#e7e5e4', borderRadius: 9999, overflow: 'hidden' }}>
                  <div style={{ width: '7%', height: '100%', background: '#2563eb', borderRadius: 9999 }}></div>
                </div>
              </div>

              <div>
                <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.875rem', fontWeight: 700, color: '#1c1917', marginBottom: '0.35rem' }}>
                  <span>Fundraising & Community Awareness</span>
                  <span style={{ color: '#d97706' }}>5%</span>
                </div>
                <div style={{ height: 10, background: '#e7e5e4', borderRadius: 9999, overflow: 'hidden' }}>
                  <div style={{ width: '5%', height: '100%', background: '#d97706', borderRadius: 9999 }}></div>
                </div>
              </div>
            </div>
          </div>

          <div style={{ background: '#fdfbf7', padding: '2.5rem', borderRadius: '20px', border: '1px solid #d6d3d1', boxShadow: '0 6px 20px rgba(0,0,0,0.03)' }}>
            <h3 style={{ fontSize: '1.25rem', fontWeight: 800, color: '#064e3b', marginBottom: '1.25rem', display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
              <ShieldCheck size={22} color="#059669" /> Statutory Accreditations
            </h3>

            <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem' }}>
              <div style={{ padding: '0.9rem 1.1rem', background: '#ffffff', borderRadius: '10px', border: '1px solid #e7e5e4' }}>
                <span style={{ color: '#78716c', fontSize: '0.75rem', fontWeight: 700, display: 'block' }}>12A REGISTRATION (INCOME TAX DEPT)</span>
                <strong style={{ color: '#1c1917', fontSize: '0.9rem' }}>ITBA/12A/2021-22/DEL/981</strong>
              </div>
              <div style={{ padding: '0.9rem 1.1rem', background: '#ffffff', borderRadius: '10px', border: '1px solid #e7e5e4' }}>
                <span style={{ color: '#78716c', fontSize: '0.75rem', fontWeight: 700, display: 'block' }}>80G TAX EXEMPTION CERTIFICATE</span>
                <strong style={{ color: '#1c1917', fontSize: '0.9rem' }}>CIT(E)/80G/2021-22/DEL/442</strong>
              </div>
              <div style={{ padding: '0.9rem 1.1rem', background: '#ffffff', borderRadius: '10px', border: '1px solid #e7e5e4' }}>
                <span style={{ color: '#78716c', fontSize: '0.75rem', fontWeight: 700, display: 'block' }}>FCRA REGISTRATION (MINISTRY OF HOME AFFAIRS)</span>
                <strong style={{ color: '#1c1917', fontSize: '0.9rem' }}>03000214452022 (Permitted for Global Grants)</strong>
              </div>
              <div style={{ padding: '0.9rem 1.1rem', background: '#ffffff', borderRadius: '10px', border: '1px solid #e7e5e4' }}>
                <span style={{ color: '#78716c', fontSize: '0.75rem', fontWeight: 700, display: 'block' }}>NITI AAYOG NGO DARPAN & CSR-1</span>
                <strong style={{ color: '#1c1917', fontSize: '0.9rem' }}>DL/2021/0291448 • CSR00018920</strong>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* 7. STORIES OF HOPE & HUMAN IMPACT */}
      <section id="stories" style={{ padding: '5.5rem 3rem' }}>
        <div style={{ maxWidth: '1150px', margin: '0 auto' }}>
          <div style={{ textAlign: 'center', marginBottom: '3.5rem' }}>
            <span style={{ fontSize: '0.85rem', fontWeight: 700, color: '#059669', textTransform: 'uppercase', letterSpacing: '0.06em' }}>Transformational Stories</span>
            <h2 style={{ fontSize: '2.25rem', fontWeight: 800, color: '#064e3b', marginTop: '0.4rem' }}>Real People, Real Impact</h2>
            <p style={{ fontSize: '1rem', color: '#78716c', marginTop: '0.5rem' }}>See how your donations create lasting rehabilitation and hope across communities.</p>
          </div>

          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(3, 1fr)', gap: '2rem' }}>
            {stories.map((st, idx) => (
              <div key={idx} className="card" style={{ padding: '2rem', borderRadius: '18px', display: 'flex', flexDirection: 'column', background: '#ffffff', border: '1px solid #e7e5e4', boxShadow: '0 4px 20px rgba(0,0,0,0.04)' }}>
                <span style={{ fontSize: '0.75rem', background: '#ecfdf5', color: '#047857', padding: '0.25rem 0.65rem', borderRadius: '9999px', fontWeight: 700, width: 'fit-content', marginBottom: '1.25rem' }}>
                  {st.category}
                </span>

                <p style={{ fontSize: '0.925rem', color: '#44403c', lineHeight: 1.6, fontStyle: 'italic', flex: 1, marginBottom: '1.5rem' }}>
                  "{st.story}"
                </p>

                <div style={{ display: 'flex', alignItems: 'center', gap: '0.85rem' }}>
                  <img src={st.image} alt={st.name} style={{ width: 46, height: 46, borderRadius: '50%', objectFit: 'cover' }} />
                  <div>
                    <h4 style={{ fontSize: '0.95rem', fontWeight: 800, color: '#1c1917' }}>{st.name}</h4>
                    <span style={{ fontSize: '0.75rem', color: '#78716c' }}>{st.age}</span>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* 8. VOLUNTEER & CORPORATE CSR CALLOUT BANNER */}
      <section style={{ background: 'linear-gradient(135deg, #042f2e 0%, #065f46 100%)', color: 'white', padding: '5rem 3rem', textAlign: 'center', position: 'relative' }}>
        <div style={{ maxWidth: '850px', margin: '0 auto' }}>
          <h2 style={{ fontSize: '2.5rem', fontWeight: 800, marginBottom: '1rem' }}>Become a Catalyst for Change</h2>
          <p style={{ fontSize: '1.1rem', color: '#a7f3d0', lineHeight: 1.6, marginBottom: '2.5rem' }}>
            Whether you are an individual wanting to volunteer your skills or a corporation looking for CSR partnerships, your involvement makes a tangible difference.
          </p>

          <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'center', gap: '1.25rem', flexWrap: 'wrap' }}>
            <button
              onClick={() => setShowVolunteerModal(true)}
              style={{
                fontSize: '0.95rem',
                padding: '0.85rem 2rem',
                borderRadius: '10px',
                background: 'linear-gradient(135deg, #059669 0%, #047857 100%)',
                color: '#ffffff',
                fontWeight: 700,
                border: 'none',
                cursor: 'pointer',
                display: 'flex',
                alignItems: 'center',
                gap: '0.5rem',
                boxShadow: '0 6px 18px rgba(5, 150, 105, 0.4)'
              }}
            >
              <UserPlus size={18} /> Apply as a Volunteer
            </button>
          </div>
        </div>
      </section>

      {/* 9. PUBLIC FOOTER */}
      <footer style={{ background: '#062c22', color: '#a7f3d0', padding: '4rem 3rem 2rem 3rem', borderTop: '1px solid rgba(255,255,255,0.1)' }}>
        <div style={{ maxWidth: '1150px', margin: '0 auto', display: 'grid', gridTemplateColumns: '2fr 1fr 1fr 1.5fr', gap: '3rem', marginBottom: '3rem' }}>
          <div>
            <h3 style={{ fontSize: '1.2rem', fontWeight: 800, color: 'white', marginBottom: '0.75rem' }}>SANWAAD REHABILITATION CENTRE</h3>
            <p style={{ fontSize: '0.85rem', lineHeight: 1.6, marginBottom: '1.25rem', color: '#6ee7b7' }}>
              Empowering rural communities through sustainable education, healthcare, and livelihood interventions.
            </p>
          </div>

          <div>
            <h4 style={{ color: 'white', fontSize: '0.95rem', fontWeight: 700, marginBottom: '1rem' }}>Quick Navigation</h4>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.5rem', fontSize: '0.85rem' }}>
              <a href="#causes" style={{ color: '#a7f3d0', textDecoration: 'none' }}>Causes & Campaigns</a>
              <a href="#transparency" style={{ color: '#a7f3d0', textDecoration: 'none' }}>Financial Governance</a>
              <a href="#compliance" style={{ color: '#a7f3d0', textDecoration: 'none' }}>80G Tax Exemption</a>
              <span onClick={() => setShowVolunteerModal(true)} style={{ cursor: 'pointer', color: '#fbbf24' }}>Volunteer Sign Up</span>
            </div>
          </div>

          <div>
            <h4 style={{ color: 'white', fontSize: '0.95rem', fontWeight: 700, marginBottom: '1rem' }}>Statutory Details</h4>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.5rem', fontSize: '0.85rem' }}>
              <span>12A Reg: ITBA/12A/2021</span>
              <span>80G Reg: CIT(E)/80G/2021</span>
              <span>FCRA Permit: 03000214452022</span>
              <span>CSR-1 Reg: CSR00018920</span>
            </div>
          </div>

          <div>
            <h4 style={{ color: 'white', fontSize: '0.95rem', fontWeight: 700, marginBottom: '1rem' }}>Headquarters</h4>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.65rem', fontSize: '0.85rem' }}>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}><MapPin size={16} color="#6ee7b7" /> 14 Institutional Area, Lodhi Road, New Delhi</div>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}><PhoneCall size={16} color="#6ee7b7" /> +91 11 2468 9000</div>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}><Mail size={16} color="#6ee7b7" /> contact@sanwaad.org</div>
            </div>
          </div>
        </div>

        <div style={{ maxWidth: '1150px', margin: '0 auto', paddingTop: '1.5rem', borderTop: '1px solid rgba(255,255,255,0.08)', textAlign: 'center', fontSize: '0.75rem', color: '#6ee7b7' }}>
          © 2026 SANWAAD FOUNDATION (sanwaad.org). Official Non-Profit Public Website. Built with Java 21 & React.
        </div>
      </footer>

      {/* 10. DONATION MODAL */}
      {showDonateModal && (
        <div className="modal-overlay" onClick={() => setShowDonateModal(false)}>
          <div className="modal-card" style={{ maxWidth: '520px' }} onClick={(e) => e.stopPropagation()}>
            <div className="modal-header" style={{ background: '#065f46', color: '#ffffff' }}>
              <h3 style={{ fontSize: '1.15rem', fontWeight: 800 }}>Support {selectedCampaign ? selectedCampaign.title : 'SANWAAD REHABILITATION CENTRE'}</h3>
              <button onClick={() => setShowDonateModal(false)} style={{ background: 'none', border: 'none', cursor: 'pointer', color: '#a7f3d0' }}>
                <X size={20} />
              </button>
            </div>

            {donationSuccess ? (
              <div className="modal-body" style={{ textAlign: 'center', padding: '2.5rem 1.5rem' }}>
                <div style={{ width: 60, height: 60, borderRadius: '50%', background: '#d1fae5', color: '#059669', display: 'inline-flex', alignItems: 'center', justifyContent: 'center', marginBottom: '1rem' }}>
                  <CheckCircle size={32} />
                </div>
                <h3 style={{ fontSize: '1.35rem', fontWeight: 800, color: '#065f46' }}>Thank You for Your Generosity!</h3>
                <p style={{ fontSize: '0.9rem', color: '#57534e', margin: '0.5rem 0 1.5rem 0' }}>
                  Your donation of <strong>₹{Number(donationAmount).toLocaleString('en-IN')}</strong> has been successfully received. Receipt #RCP-2026-{(Math.floor(Math.random() * 800) + 100)} and 80G tax exemption certificate have been dispatched to <strong>{donorEmail}</strong>.
                </p>
                <button className="btn btn-primary" onClick={() => { setDonationSuccess(false); setShowDonateModal(false); }} style={{ background: '#065f46' }}>
                  Done
                </button>
              </div>
            ) : (
              <form onSubmit={handleDonateSubmit}>
                <div className="modal-body">
                  <div style={{ marginBottom: '1.25rem' }}>
                    <label style={{ fontSize: '0.85rem', fontWeight: 700, color: '#292524', display: 'block', marginBottom: '0.5rem' }}>
                      Select Donation Amount (INR ₹)
                    </label>
                    <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '0.5rem', marginBottom: '0.75rem' }}>
                      {[500, 1000, 2500, 5000].map((amt) => (
                        <button
                          key={amt}
                          type="button"
                          onClick={() => setDonationAmount(amt)}
                          style={{
                            padding: '0.6rem',
                            borderRadius: '8px',
                            border: donationAmount === amt ? '2px solid #059669' : '1px solid #d6d3d1',
                            background: donationAmount === amt ? '#ecfdf5' : '#ffffff',
                            color: donationAmount === amt ? '#047857' : '#1c1917',
                            fontWeight: 700,
                            cursor: 'pointer'
                          }}
                        >
                          ₹{amt}
                        </button>
                      ))}
                    </div>
                    <input
                      type="number"
                      className="form-control"
                      value={donationAmount}
                      onChange={(e) => setDonationAmount(e.target.value)}
                      placeholder="Or enter custom amount"
                      required
                    />
                  </div>

                  <div className="form-group">
                    <label>Full Name</label>
                    <input type="text" className="form-control" placeholder="e.g. Rajesh Kumar" value={donorName} onChange={(e) => setDonorName(e.target.value)} required />
                  </div>

                  <div className="form-group">
                    <label>Email Address (For 80G Tax Receipt)</label>
                    <input type="email" className="form-control" placeholder="rajesh@example.com" value={donorEmail} onChange={(e) => setDonorEmail(e.target.value)} required />
                  </div>

                  <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', background: '#fdfbf7', padding: '0.75rem', borderRadius: '8px', border: '1px solid #e7e5e4', margin: '1rem 0' }}>
                    <input type="checkbox" id="tax80g" checked={need80G} onChange={(e) => setNeed80G(e.target.checked)} />
                    <label htmlFor="tax80g" style={{ fontSize: '0.825rem', color: '#1c1917', fontWeight: 600, cursor: 'pointer' }}>
                      I require Section 80G Tax Exemption Receipt
                    </label>
                  </div>
                </div>

                <div className="modal-footer">
                  <button type="button" className="btn btn-secondary" onClick={() => setShowDonateModal(false)}>Cancel</button>
                  <button type="submit" className="btn btn-primary" style={{ background: '#e11d48' }}>
                    <CreditCard size={16} /> Pay ₹{Number(donationAmount).toLocaleString('en-IN')} Securely
                  </button>
                </div>
              </form>
            )}
          </div>
        </div>
      )}

      {/* 11. VOLUNTEER MODAL */}
      {showVolunteerModal && (
        <div className="modal-overlay" onClick={() => setShowVolunteerModal(false)}>
          <div className="modal-card" style={{ maxWidth: '480px' }} onClick={(e) => e.stopPropagation()}>
            <div className="modal-header" style={{ background: '#065f46', color: '#ffffff' }}>
              <h3 style={{ fontSize: '1.2rem', fontWeight: 700 }}>Join SANWAAD REHABILITATION CENTRE as a Volunteer</h3>
              <button onClick={() => setShowVolunteerModal(false)} style={{ background: 'none', border: 'none', cursor: 'pointer', color: '#a7f3d0' }}>
                <X size={20} />
              </button>
            </div>

            {volSuccess ? (
              <div className="modal-body" style={{ textAlign: 'center', padding: '2.5rem 1.5rem' }}>
                <div style={{ width: 60, height: 60, borderRadius: '50%', background: '#d1fae5', color: '#059669', display: 'inline-flex', alignItems: 'center', justifyContent: 'center', marginBottom: '1rem' }}>
                  <CheckCircle size={32} />
                </div>
                <h3 style={{ fontSize: '1.35rem', fontWeight: 800, color: '#065f46' }}>Application Received!</h3>
                <p style={{ fontSize: '0.9rem', color: '#57534e', margin: '0.5rem 0 1.5rem 0' }}>
                  Thank you <strong>{volName}</strong>. Our Volunteer Coordinator will review your skills ({volSkill}) and reach out to <strong>{volEmail}</strong> within 24 hours.
                </p>
                <button className="btn btn-primary" onClick={() => { setVolSuccess(false); setShowVolunteerModal(false); }} style={{ background: '#065f46' }}>
                  Close
                </button>
              </div>
            ) : (
              <form onSubmit={handleVolunteerSubmit}>
                <div className="modal-body">
                  <div className="form-group">
                    <label>Full Name</label>
                    <input type="text" className="form-control" placeholder="e.g. Ananya Gupta" value={volName} onChange={(e) => setVolName(e.target.value)} required />
                  </div>

                  <div className="form-group">
                    <label>Email Address</label>
                    <input type="email" className="form-control" placeholder="ananya@example.com" value={volEmail} onChange={(e) => setVolEmail(e.target.value)} required />
                  </div>

                  <div className="form-group">
                    <label>Primary Skill / Area of Interest</label>
                    <select className="form-control" value={volSkill} onChange={(e) => setVolSkill(e.target.value)}>
                      <option value="Teaching">Teaching & Rural Education</option>
                      <option value="Medical">Healthcare & First Aid</option>
                      <option value="Logistics">Field Operations & Relief Logistics</option>
                      <option value="IT">Digital & Technology Support</option>
                      <option value="Marketing">Social Media & Communications</option>
                    </select>
                  </div>
                </div>

                <div className="modal-footer">
                  <button type="button" className="btn btn-secondary" onClick={() => setShowVolunteerModal(false)}>Cancel</button>
                  <button type="submit" className="btn btn-primary" style={{ background: '#059669' }}>
                    Submit Volunteer Application
                  </button>
                </div>
              </form>
            )}
          </div>
        </div>
      )}    </div>
  );
}
