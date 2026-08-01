import React from "react";
import "./Statistics.css";
import {
  FaUsers,
  FaGraduationCap,
  FaHandsHelping,
  FaLeaf,
} from "react-icons/fa";

const Statistics = () => {
  const stats = [
    {
      icon: <FaUsers />,
      number: "25,000+",
      title: "Lives Impacted",
    },
    {
      icon: <FaGraduationCap />,
      number: "5,000+",
      title: "Children Educated",
    },
    {
      icon: <FaHandsHelping />,
      number: "300+",
      title: "Volunteers",
    },
    {
      icon: <FaLeaf />,
      number: "120+",
      title: "Villages Served",
    },
  ];

  return (
    <section className="statistics-section">
      <div className="container">

        <div className="section-title">
          <h2>Our Impact in Numbers</h2>
          <p>
            Together, we are creating meaningful change across communities.
          </p>
        </div>

        <div className="statistics-grid">
          {stats.map((item, index) => (
            <div className="stat-card" key={index}>
              <div className="stat-icon">{item.icon}</div>

              <h3>{item.number}</h3>

              <p>{item.title}</p>
            </div>
          ))}
        </div>

      </div>
    </section>
  );
};

export default Statistics;