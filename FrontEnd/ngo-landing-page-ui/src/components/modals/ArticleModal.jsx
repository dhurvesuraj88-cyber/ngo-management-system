import React from 'react';
import { FaTimes, FaCalendarAlt, FaClock, FaFolderOpen } from 'react-icons/fa';
import './ArticleModal.css';

const ArticleModal = ({ article, onClose }) => {
  if (!article) return null;

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="article-modal-card glass-modal" onClick={(e) => e.stopPropagation()}>
        <button className="modal-close-btn" onClick={onClose} aria-label="Close modal">
          <FaTimes />
        </button>

        <div className="article-modal-img">
          <img src={article.image} alt={article.title} />
        </div>

        <div className="article-modal-content">
          <div className="article-tags">
            <span><FaFolderOpen /> {article.category}</span>
            <span><FaCalendarAlt /> {article.date}</span>
            <span><FaClock /> {article.readTime}</span>
          </div>

          <h2>{article.title}</h2>
          <p className="article-lead">{article.snippet}</p>

          <div className="article-full-body">
            <p>{article.content}</p>
            <p>Our team continues to work tirelessly on the ground with community representatives to ensure that every initiative delivers long-lasting impact. Through rigorous monitoring and community involvement, we build trust and foster real development.</p>
            <blockquote>
              "Real change happens when communities come together with purpose and support."
            </blockquote>
            <p>If you would like to support or get involved in our upcoming campaigns, feel free to contact our outreach team or join us as a volunteer!</p>
          </div>

          <button className="btn btn-outline" onClick={onClose}>
            Close Article
          </button>
        </div>
      </div>
    </div>
  );
};

export default ArticleModal;
