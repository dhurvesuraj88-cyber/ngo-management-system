import React, { useState } from 'react';
import { FaCalendarAlt, FaClock, FaMapMarkerAlt, FaCheckCircle, FaUserPlus } from 'react-icons/fa';
import { eventsData } from '../data/ngoData';
import './RecentEvents.css';

const RecentEvents = ({ onOpenVolunteer }) => {
  const [filter, setFilter] = useState('All');
  const [registeredEvents, setRegisteredEvents] = useState({});

  const filteredEvents = eventsData.filter((evt) => {
    if (filter === 'Upcoming') return evt.type === 'Upcoming';
    if (filter === 'Completed') return evt.type === 'Completed';
    return true;
  });

  const handleRegister = (id) => {
    setRegisteredEvents((prev) => ({ ...prev, [id]: true }));
  };

  return (
    <section id="events" className="section-padding events-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Ground Drives</span>
          <h2 className="section-title">Recent & Upcoming Events</h2>
          <p className="section-subtitle">
            Participate in our ground activities or explore our recently conducted community outreach drives.
          </p>

          <div className="event-tabs-pills">
            <button
              className={`event-tab-pill ${filter === 'All' ? 'active' : ''}`}
              onClick={() => setFilter('All')}
            >
              All Events
            </button>
            <button
              className={`event-tab-pill ${filter === 'Upcoming' ? 'active' : ''}`}
              onClick={() => setFilter('Upcoming')}
            >
              Upcoming Drives
            </button>
            <button
              className={`event-tab-pill ${filter === 'Completed' ? 'active' : ''}`}
              onClick={() => setFilter('Completed')}
            >
              Completed Drives
            </button>
          </div>
        </div>

        <div className="events-grid">
          {filteredEvents.map((evt) => (
            <div key={evt.id} className="event-card">
              <div className="event-img-box">
                <img src={evt.image} alt={evt.title} />
                <span className={`event-status-pill ${evt.type === 'Upcoming' ? 'upcoming' : 'completed'}`}>
                  {evt.type}
                </span>
              </div>

              <div className="event-content-box">
                <div className="event-date-row">
                  <span><FaCalendarAlt /> {evt.date}</span>
                  <span><FaClock /> {evt.time}</span>
                </div>

                <h3>{evt.title}</h3>
                <p className="event-location"><FaMapMarkerAlt /> {evt.location}</p>
                <p className="event-desc">{evt.desc}</p>

                {evt.type === 'Upcoming' ? (
                  !registeredEvents[evt.id] ? (
                    <button className="btn btn-primary btn-sm full-width-btn" onClick={() => handleRegister(evt.id)}>
                      <FaUserPlus /> Join as Participant
                    </button>
                  ) : (
                    <div className="registered-msg">
                      <FaCheckCircle /> Registered! Confirmation sent.
                    </div>
                  )
                ) : (
                  <button className="btn btn-outline btn-sm full-width-btn" onClick={onOpenVolunteer}>
                    Volunteered in Drive
                  </button>
                )}
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default RecentEvents;
