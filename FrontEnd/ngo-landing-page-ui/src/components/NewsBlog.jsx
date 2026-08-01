import React from 'react';
import { FaCalendarAlt, FaClock, FaArrowRight } from 'react-icons/fa';
import { newsBlogData } from '../data/ngoData';
import './NewsBlog.css';

const NewsBlog = ({ onSelectArticle }) => {
  return (
    <section id="news" className="section-padding news-section">
      <div className="container-custom">
        <div className="section-header">
          <span className="section-badge">Updates & Stories</span>
          <h2 className="section-title">Latest News & Articles</h2>
          <p className="section-subtitle">
            Stay informed about our latest campaigns, ground reports, press features, and impact updates.
          </p>
        </div>

        <div className="news-grid">
          {newsBlogData.map((article) => (
            <div key={article.id} className="news-card">
              <div className="news-img-box">
                <img src={article.image} alt={article.title} />
                <span className="news-cat-tag">{article.category}</span>
              </div>

              <div className="news-body">
                <div className="news-meta">
                  <span><FaCalendarAlt /> {article.date}</span>
                  <span><FaClock /> {article.readTime}</span>
                </div>

                <h3>{article.title}</h3>
                <p>{article.snippet}</p>

                <button className="read-more-btn" onClick={() => onSelectArticle(article)}>
                  Read Full Story <FaArrowRight />
                </button>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default NewsBlog;
