import React, { useState } from 'react';
import { FaQuoteLeft, FaExchangeAlt, FaMapMarkerAlt, FaHeart } from 'react-icons/fa';
import { successStoriesData } from '../data/ngoData';
import './SuccessStories.css';

const StoryCard = ({ storyItem, onOpenDonation }) => {
  const [viewState, setViewState] = useState('after'); // 'before' or 'after'

  return (
    <div className="story-card glass-card">
      <div className="story-img-column">
        <img src={storyItem.photo} alt={storyItem.name} />
        <span className="story-tag-badge">{storyItem.tag}</span>
      </div>

      <div className="story-info-column">
        <div className="story-header-row">
          <div>
            <h3>{storyItem.name}, {storyItem.age}</h3>
            <span className="story-location"><FaMapMarkerAlt /> {storyItem.location}</span>
          </div>

          {/* Interactive Before & After Toggle Switch */}
          <div className="before-after-toggle">
            <button
              className={`ba-btn ${viewState === 'before' ? 'active' : ''}`}
              onClick={() => setViewState('before')}
            >
              Before
            </button>
            <button
              className={`ba-btn ${viewState === 'after' ? 'active' : ''}`}
              onClick={() => setViewState('after')}
            >
              After (Today)
            </button>
          </div>
        </div>

        <p className="story-narrative-text">{storyItem.story}</p>

        {/* Dynamic Before / After Card Highlight */}
        <div className={`ba-status-box ${viewState === 'before' ? 'before-box' : 'after-box'}`}>
          <div className="ba-status-header">
            <FaExchangeAlt /> 
            <strong>{viewState === 'before' ? 'Initial Life Situation:' : 'Life Transformation Outcome:'}</strong>
          </div>
          <p>
            {viewState === 'before' ? storyItem.beforeText : storyItem.afterText}
          </p>
        </div>

        <button className="btn btn-primary btn-sm" onClick={() => onOpenDonation(1000)}>
          <FaHeart /> Help Write Another Success Story
        </button>
      </div>
    </div>
  );
};

const SuccessStories = ({ onOpenDonation }) => {
  return (
    <section id="stories" className="section-padding stories-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Real Transformation</span>
          <h2 className="section-title">Success Stories & Lives Changed</h2>
          <p className="section-subtitle">
            Toggle between Before & After to witness the tangible impact made possible by your donations.
          </p>
        </div>

        <div className="stories-list">
          {successStoriesData.map((item) => (
            <StoryCard key={item.id} storyItem={item} onOpenDonation={onOpenDonation} />
          ))}
        </div>
      </div>
    </section>
  );
};

export default SuccessStories;