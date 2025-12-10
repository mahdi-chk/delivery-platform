import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { ArrowLeft, Phone, MapPin, CheckCircle, Clock } from 'lucide-react';
import Loading from '../components/common/Loading';
import commandeService from '../services/commandeService';

const TrackingPage = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [suivi, setSuivi] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetchSuivi();
    // Refresh toutes les 30 secondes
    const interval = setInterval(fetchSuivi, 30000);
    return () => clearInterval(interval);
  }, [id]);

  const fetchSuivi = async () => {
    try {
      setLoading(true);
      const data = await commandeService.getSuiviCommande(id);
      setSuivi(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  if (loading && !suivi) return <Loading message="Chargement du suivi..." />;
  if (error) return <div style={styles.error}>Erreur: {error}</div>;
  if (!suivi) return <div style={styles.error}>Commande non trouvée</div>;

  return (
    <div style={styles.container}>
      <div style={styles.content}>
        <button onClick={() => navigate('/')} style={styles.backButton}>
          <ArrowLeft size={20} />
          <span>Retour</span>
        </button>

        <h1 style={styles.title}>Suivi de commande</h1>

        {/* Status Card */}
        <div style={styles.statusCard}>
          <div style={styles.statusHeader}>
            <h2 style={styles.statusTitle}>{suivi.statutLibelle}</h2>
            <div style={styles.progressBar}>
              <div 
                style={{
                  ...styles.progressFill,
                  width: `${suivi.pourcentageProgression}%`,
                }}
              />
            </div>
          </div>

          <div style={styles.restaurantInfo}>
            <h3 style={styles.restaurantName}>📍 {suivi.restaurantNom}</h3>
          </div>

          {/* Livreur info */}
          {suivi.livreurNom && (
            <div style={styles.livreurCard}>
              <h4 style={styles.livreurTitle}>Votre livreur</h4>
              <div style={styles.livreurInfo}>
                <div>
                  <p style={styles.livreurName}>{suivi.livreurNom}</p>
                  {suivi.livreurPosition && (
                    <p style={styles.livreurPosition}>
                      <MapPin size={16} />
                      <span>{suivi.livreurPosition}</span>
                    </p>
                  )}
                </div>
                {suivi.livreurTelephone && (
                  <a 
                    href={`tel:${suivi.livreurTelephone}`}
                    style={styles.phoneButton}
                  >
                    <Phone size={20} />
                  </a>
                )}
              </div>
            </div>
          )}
        </div>

        {/* Timeline */}
        <div style={styles.timelineCard}>
          <h3 style={styles.timelineTitle}>Historique</h3>
          <div style={styles.timeline}>
            {suivi.historique?.map((etape, index) => (
              <div key={index} style={styles.timelineItem}>
                <div style={styles.timelineMarker}>
                  {etape.complete ? (
                    <CheckCircle size={24} color="#16a34a" fill="#16a34a" />
                  ) : (
                    <Clock size={24} color="#d1d5db" />
                  )}
                </div>
                <div style={styles.timelineContent}>
                  <h4 style={{
                    ...styles.timelineLabel,
                    ...(etape.complete ? styles.timelineLabelComplete : {}),
                  }}>
                    {etape.libelle}
                  </h4>
                  {etape.date && (
                    <p style={styles.timelineDate}>
                      {new Date(etape.date).toLocaleString('fr-FR')}
                    </p>
                  )}
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

const styles = {
  container: {
    minHeight: '100vh',
    backgroundColor: '#f9fafb',
    padding: '2rem 1rem',
  },
  content: {
    maxWidth: '800px',
    margin: '0 auto',
  },
  backButton: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.5rem',
    padding: '0.5rem 1rem',
    border: '1px solid #e5e7eb',
    backgroundColor: 'white',
    borderRadius: '0.5rem',
    cursor: 'pointer',
    marginBottom: '1.5rem',
  },
  title: {
    fontSize: '2rem',
    fontWeight: 'bold',
    color: '#111827',
    marginBottom: '2rem',
  },
  statusCard: {
    backgroundColor: 'white',
    borderRadius: '0.75rem',
    padding: '2rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
    marginBottom: '2rem',
  },
  statusHeader: {
    marginBottom: '2rem',
  },
  statusTitle: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    color: '#111827',
    marginBottom: '1rem',
  },
  progressBar: {
    width: '100%',
    height: '8px',
    backgroundColor: '#e5e7eb',
    borderRadius: '9999px',
    overflow: 'hidden',
  },
  progressFill: {
    height: '100%',
    backgroundColor: '#2563eb',
    transition: 'width 0.5s ease',
  },
  restaurantInfo: {
    paddingBottom: '1.5rem',
    borderBottom: '1px solid #e5e7eb',
  },
  restaurantName: {
    fontSize: '1.125rem',
    fontWeight: '600',
    color: '#374151',
  },
  livreurCard: {
    marginTop: '1.5rem',
    padding: '1.5rem',
    backgroundColor: '#f9fafb',
    borderRadius: '0.5rem',
  },
  livreurTitle: {
    fontSize: '1rem',
    fontWeight: '600',
    color: '#6b7280',
    marginBottom: '1rem',
  },
  livreurInfo: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
  },
  livreurName: {
    fontSize: '1.125rem',
    fontWeight: '600',
    color: '#111827',
    marginBottom: '0.5rem',
  },
  livreurPosition: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.5rem',
    fontSize: '0.875rem',
    color: '#6b7280',
  },
  phoneButton: {
    width: '48px',
    height: '48px',
    backgroundColor: '#2563eb',
    color: 'white',
    borderRadius: '50%',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    textDecoration: 'none',
  },
  timelineCard: {
    backgroundColor: 'white',
    borderRadius: '0.75rem',
    padding: '2rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
  },
  timelineTitle: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    color: '#111827',
    marginBottom: '1.5rem',
  },
  timeline: {
    position: 'relative',
  },
  timelineItem: {
    display: 'flex',
    gap: '1rem',
    marginBottom: '1.5rem',
    position: 'relative',
  },
  timelineMarker: {
    flexShrink: 0,
  },
  timelineContent: {
    flex: 1,
  },
  timelineLabel: {
    fontSize: '1rem',
    fontWeight: '600',
    color: '#6b7280',
    marginBottom: '0.25rem',
  },
  timelineLabelComplete: {
    color: '#111827',
  },
  timelineDate: {
    fontSize: '0.875rem',
    color: '#9ca3af',
  },
  error: {
    textAlign: 'center',
    padding: '2rem',
    color: '#ef4444',
    fontSize: '1.125rem',
  },
};

export default TrackingPage;