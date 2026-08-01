import React, { useState } from 'react';
import { FaSearchPlus, FaImages } from 'react-icons/fa';
import { galleryData } from '../data/ngoData';
import './Gallery.css';

const Gallery = ({ onOpenLightbox }) => {
  const [selectedCategory, setSelectedCategory] = useState('All');

  const categories = ['All', 'Events', 'Volunteers', 'Children', 'Education', 'Medical Camps', 'Plantation'];

  const filteredPhotos = galleryData.filter((item) => {
    if (selectedCategory === 'All') return true;
    return item.category === selectedCategory;
  });

  return (
    <section id="gallery" className="section-padding gallery-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge"><FaImages /> Media Archive</span>
          <h2 className="section-title">Photo Gallery & Field Moments</h2>
          <p className="section-subtitle">
            A visual journey showcasing our ground activities, village drives, smiles, and progress.
          </p>

          <div className="gallery-filter-bar">
            {categories.map((cat) => (
              <button
                key={cat}
                className={`gallery-filter-btn ${selectedCategory === cat ? 'active' : ''}`}
                onClick={() => setSelectedCategory(cat)}
              >
                {cat}
              </button>
            ))}
          </div>
        </div>

        <div className="gallery-grid">
          {filteredPhotos.map((photo) => (
            <div
              key={photo.id}
              className="gallery-item-card"
              onClick={() => onOpenLightbox(photo)}
            >
              <img src={photo.image} alt={photo.title} />
              <div className="gallery-overlay">
                <span className="gallery-cat-tag">{photo.category}</span>
                <h4>{photo.title}</h4>
                <div className="zoom-icon-circle">
                  <FaSearchPlus />
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default Gallery;
