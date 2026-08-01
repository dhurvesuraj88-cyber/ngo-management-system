import React, { useState, useEffect, useRef } from 'react';
import { statisticsData } from '../data/ngoData';
import './ImpactStats.css';

const StatCard = ({ icon, prefix, count, suffix, label, isVisible }) => {
  const [displayCount, setDisplayCount] = useState(0);

  useEffect(() => {
    if (!isVisible) return;
    let start = 0;
    const duration = 2000;
    const stepTime = 30;
    const steps = duration / stepTime;
    const increment = count / steps;

    const timer = setInterval(() => {
      start += increment;
      if (start >= count) {
        setDisplayCount(count);
        clearInterval(timer);
      } else {
        setDisplayCount(Math.floor(start));
      }
    }, stepTime);

    return () => clearInterval(timer);
  }, [isVisible, count]);

  return (
    <div className="stat-card glass-card">
      <div className="stat-icon-wrapper">{icon}</div>
      <div className="stat-number">
        {prefix}
        {displayCount.toLocaleString('en-IN')}
        {suffix}
      </div>
      <div className="stat-label">{label}</div>
    </div>
  );
};

const ImpactStats = () => {
  const [isVisible, setIsVisible] = useState(false);
  const sectionRef = useRef(null);

  useEffect(() => {
    const observer = new IntersectionObserver(
      ([entry]) => {
        if (entry.isIntersecting) {
          setIsVisible(true);
        }
      },
      { threshold: 0.2 }
    );

    if (sectionRef.current) {
      observer.observe(sectionRef.current);
    }

    return () => {
      if (sectionRef.current) observer.unobserve(sectionRef.current);
    };
  }, []);

  return (
    <section id="impact" ref={sectionRef} className="section-padding impact-section">
      <div className="container-custom">
        <div className="section-header text-white">
          <span className="section-badge badge-dark">Our Track Record</span>
          <h2 className="section-title text-white">Our Impact in Numbers</h2>
          <p className="section-subtitle text-light-muted">
            Tangible results achieved through the collective effort of our donors, volunteers, and ground teams.
          </p>
        </div>

        <div className="stats-grid">
          {statisticsData.map((stat) => (
            <StatCard key={stat.id} {...stat} isVisible={isVisible} />
          ))}
        </div>
      </div>
    </section>
  );
};

export default ImpactStats;
