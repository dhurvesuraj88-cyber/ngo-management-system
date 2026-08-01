import React, { useState } from 'react';
import './LandingPage.css';

// Component Imports
import Navbar from '../components/Navbar';
import Hero from '../components/Hero';
import AboutUs from '../components/AboutUs';
import ImpactStats from '../components/ImpactStats';
import Programs from '../components/Programs';
import FeaturedProjects from '../components/FeaturedProjects';
import RecentEvents from '../components/RecentEvents';
import Gallery from '../components/Gallery';
import SuccessStories from '../components/SuccessStories';
import Partners from '../components/Partners';
import Testimonials from '../components/Testimonials';
import VolunteerCTA from '../components/VolunteerCTA';
import DonationSection from '../components/DonationSection';
import WhyChooseUs from '../components/WhyChooseUs';
import NewsBlog from '../components/NewsBlog';
import ContactSection from '../components/ContactSection';
import Footer from '../components/Footer';
import RoleDashboard from '../components/RoleDashboard';

// Modal Imports
import DonationModal from '../components/modals/DonationModal';
import VolunteerModal from '../components/modals/VolunteerModal';
import ProjectModal from '../components/modals/ProjectModal';
import ArticleModal from '../components/modals/ArticleModal';
import LightboxModal from '../components/modals/LightboxModal';
import AuthModal from '../components/modals/AuthModal';

const LandingPage = () => {
  // Modal states
  const [donationModalOpen, setDonationModalOpen] = useState(false);
  const [donationAmount, setDonationAmount] = useState(1000);
  const [volunteerModalOpen, setVolunteerModalOpen] = useState(false);
  const [authModalOpen, setAuthModalOpen] = useState(false);
  const [selectedProject, setSelectedProject] = useState(null);
  const [selectedArticle, setSelectedArticle] = useState(null);
  const [selectedLightboxPhoto, setSelectedLightboxPhoto] = useState(null);

  // User Auth & View State
  const [currentUser, setCurrentUser] = useState(null); // { name, email, role }
  const [viewMode, setViewMode] = useState('landing'); // 'landing' or 'dashboard'

  const handleOpenDonation = (amount = 1000) => {
    setDonationAmount(amount);
    setDonationModalOpen(true);
  };

  const handleOpenVolunteer = () => {
    setVolunteerModalOpen(true);
  };

  const handleLoginSuccess = (user) => {
    setCurrentUser(user);
    setViewMode('dashboard');
  };

  const handleLogout = () => {
    setCurrentUser(null);
    setViewMode('landing');
  };

  // Render Dashboard view if user is logged in & viewMode === 'dashboard'
  if (currentUser && viewMode === 'dashboard') {
    return (
      <RoleDashboard
        user={currentUser}
        onLogout={handleLogout}
        onReturnToSite={() => setViewMode('landing')}
      />
    );
  }

  return (
    <div className="landing-page-root">
      {/* 1. Navigation Header & Top Bar with Auth Login */}
      <Navbar
        onOpenDonation={handleOpenDonation}
        onOpenVolunteer={handleOpenVolunteer}
        onOpenAuth={() => setAuthModalOpen(true)}
        currentUser={currentUser}
        onLogout={handleLogout}
        onOpenDashboard={() => setViewMode('dashboard')}
      />

      {/* 2. Hero Section (First Screen) */}
      <Hero
        onOpenDonation={handleOpenDonation}
        onOpenVolunteer={handleOpenVolunteer}
      />

      {/* 3. About Us Section */}
      <AboutUs />

      {/* 4. Impact Statistics (Animated Counters) */}
      <ImpactStats />

      {/* 5. Our Programs / What We Do */}
      <Programs onOpenDonation={handleOpenDonation} />

      {/* 6. Featured Projects */}
      <FeaturedProjects
        onSelectProject={(proj) => setSelectedProject(proj)}
        onOpenDonation={handleOpenDonation}
      />

      {/* 7. Recent Events */}
      <RecentEvents onOpenVolunteer={handleOpenVolunteer} />

      {/* 8. Gallery */}
      <Gallery onOpenLightbox={(photo) => setSelectedLightboxPhoto(photo)} />

      {/* 9. Success Stories */}
      <SuccessStories onOpenDonation={handleOpenDonation} />

      {/* 10. Partners & Sponsors Slider */}
      <Partners />

      {/* 11. Testimonials */}
      <Testimonials />

      {/* 12. Volunteer CTA Section */}
      <VolunteerCTA onOpenVolunteer={handleOpenVolunteer} />

      {/* 13. Donation Section */}
      <DonationSection onOpenDonation={handleOpenDonation} />

      {/* 14. Why Choose Us */}
      <WhyChooseUs />

      {/* 15. News & Blog */}
      <NewsBlog onSelectArticle={(article) => setSelectedArticle(article)} />

      {/* 16. Contact Section */}
      <ContactSection />

      {/* 17. Footer */}
      <Footer
        onOpenDonation={handleOpenDonation}
        onOpenVolunteer={handleOpenVolunteer}
      />

      {/* Modals */}
      <AuthModal
        isOpen={authModalOpen}
        onClose={() => setAuthModalOpen(false)}
        onLoginSuccess={handleLoginSuccess}
      />

      <DonationModal
        isOpen={donationModalOpen}
        onClose={() => setDonationModalOpen(false)}
        defaultAmount={donationAmount}
      />

      <VolunteerModal
        isOpen={volunteerModalOpen}
        onClose={() => setVolunteerModalOpen(false)}
      />

      <ProjectModal
        project={selectedProject}
        onClose={() => setSelectedProject(null)}
        onDonateClick={handleOpenDonation}
      />

      <ArticleModal
        article={selectedArticle}
        onClose={() => setSelectedArticle(null)}
      />

      <LightboxModal
        photo={selectedLightboxPhoto}
        onClose={() => setSelectedLightboxPhoto(null)}
      />
    </div>
  );
};

export default LandingPage;