import React from 'react';
import { useNavigate } from 'react-router-dom';
import { ShoppingBag, Clock, Star, TrendingUp } from 'lucide-react';

const HomePage = () => {
  const navigate = useNavigate();

  return (
    <div style={styles.container}>
      {/* Hero Section */}
      <div style={styles.hero}>
        <div style={styles.heroContent}>
          <h1 style={styles.heroTitle}>
            Commandez vos plats préférés
          </h1>
          <p style={styles.heroSubtitle}>
            Des centaines de restaurants à votre disposition. Livraison rapide et sécurisée.
          </p>
          <button 
            onClick={() => navigate('/restaurants')} 
            style={styles.ctaButton}
          >
            <ShoppingBag size={20} />
            <span>Découvrir les restaurants</span>
          </button>
        </div>
        <div style={styles.heroImage}>
          🍕🍔🍣
        </div>
      </div>

      {/* Features Section */}
      <div style={styles.features}>
        <h2 style={styles.sectionTitle}>Pourquoi nous choisir ?</h2>
        <div style={styles.featuresGrid}>
          <FeatureCard
            icon={<Clock size={40} color="#2563eb" />}
            title="Livraison rapide"
            description="Recevez vos commandes en moins de 45 minutes"
          />
          <FeatureCard
            icon={<Star size={40} color="#2563eb" />}
            title="Meilleurs restaurants"
            description="Une sélection des restaurants les mieux notés"
          />
          <FeatureCard
            icon={<TrendingUp size={40} color="#2563eb" />}
            title="Suivi en temps réel"
            description="Suivez votre commande étape par étape"
          />
        </div>
      </div>

      {/* CTA Section */}
      <div style={styles.ctaSection}>
        <h2 style={styles.ctaTitle}>Prêt à commander ?</h2>
        <p style={styles.ctaText}>
          Découvrez nos restaurants et commandez en quelques clics
        </p>
        <button 
          onClick={() => navigate('/restaurants')} 
          style={styles.ctaButtonSecondary}
        >
          Voir les restaurants
        </button>
      </div>
    </div>
  );
};

const FeatureCard = ({ icon, title, description }) => {
  return (
    <div style={styles.featureCard}>
      <div style={styles.featureIcon}>{icon}</div>
      <h3 style={styles.featureTitle}>{title}</h3>
      <p style={styles.featureDescription}>{description}</p>
    </div>
  );
};

const styles = {
  container: {
    minHeight: '100vh',
  },
  hero: {
    backgroundColor: '#f0f9ff',
    padding: '4rem 1rem',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    gap: '4rem',
    flexWrap: 'wrap',
  },
  heroContent: {
    maxWidth: '500px',
  },
  heroTitle: {
    fontSize: '3rem',
    fontWeight: 'bold',
    color: '#111827',
    marginBottom: '1rem',
    lineHeight: '1.2',
  },
  heroSubtitle: {
    fontSize: '1.25rem',
    color: '#6b7280',
    marginBottom: '2rem',
    lineHeight: '1.6',
  },
  ctaButton: {
    display: 'inline-flex',
    alignItems: 'center',
    gap: '0.75rem',
    padding: '1rem 2rem',
    backgroundColor: '#2563eb',
    color: 'white',
    border: 'none',
    borderRadius: '0.5rem',
    fontSize: '1.125rem',
    fontWeight: '600',
    cursor: 'pointer',
    transition: 'background-color 0.2s',
  },
  heroImage: {
    fontSize: '8rem',
  },
  features: {
    maxWidth: '1200px',
    margin: '0 auto',
    padding: '4rem 1rem',
  },
  sectionTitle: {
    fontSize: '2.5rem',
    fontWeight: 'bold',
    textAlign: 'center',
    marginBottom: '3rem',
    color: '#111827',
  },
  featuresGrid: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fit, minmax(280px, 1fr))',
    gap: '2rem',
  },
  featureCard: {
    textAlign: 'center',
    padding: '2rem',
    backgroundColor: 'white',
    borderRadius: '0.75rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
  },
  featureIcon: {
    marginBottom: '1rem',
  },
  featureTitle: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    marginBottom: '0.75rem',
    color: '#111827',
  },
  featureDescription: {
    fontSize: '1rem',
    color: '#6b7280',
    lineHeight: '1.6',
  },
  ctaSection: {
    backgroundColor: '#2563eb',
    color: 'white',
    padding: '4rem 1rem',
    textAlign: 'center',
  },
  ctaTitle: {
    fontSize: '2.5rem',
    fontWeight: 'bold',
    marginBottom: '1rem',
  },
  ctaText: {
    fontSize: '1.25rem',
    marginBottom: '2rem',
    opacity: 0.9,
  },
  ctaButtonSecondary: {
    padding: '1rem 2rem',
    backgroundColor: 'white',
    color: '#2563eb',
    border: 'none',
    borderRadius: '0.5rem',
    fontSize: '1.125rem',
    fontWeight: '600',
    cursor: 'pointer',
  },
};

export default HomePage;