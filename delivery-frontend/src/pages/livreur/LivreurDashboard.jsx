import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useLivreur } from '../../context/LivreurContext';
import livreurService from '../../services/livreurService';
import { 
  LogOut, 
  Power, 
  Package, 
  CheckCircle, 
  Clock,
  Star,
  TrendingUp 
} from 'lucide-react';
import CommandeLivreurCard from '../../components/livreur/CommandeLivreurCard';
import Loading from '../../components/common/Loading';

const LivreurDashboard = () => {
  const navigate = useNavigate();
  const { livreur, isAuthenticated, logout, updateLivreur } = useLivreur();
  
  const [commandes, setCommandes] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [refreshing, setRefreshing] = useState(false);

  useEffect(() => {
    if (!isAuthenticated) {
      navigate('/livreur/login');
      return;
    }
    fetchCommandes();
    // Auto-refresh toutes les 30 secondes
    const interval = setInterval(fetchCommandes, 30000);
    return () => clearInterval(interval);
  }, [isAuthenticated, livreur]);

  const fetchCommandes = async () => {
    if (!livreur) return;
    
    try {
      setRefreshing(true);
      const data = await livreurService.getCommandesLivreur(livreur.id);
      setCommandes(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
      setRefreshing(false);
    }
  };

  const handleToggleDisponibilite = async () => {
    try {
      const updatedLivreur = await livreurService.toggleDisponibilite(livreur.id);
      updateLivreur(updatedLivreur);
    } catch (err) {
      alert('Erreur lors du changement de disponibilité');
    }
  };

  const handleUpdateStatut = async (commandeId, newStatut) => {
    try {
      await livreurService.updateStatutCommande(commandeId, newStatut);
      fetchCommandes();
    } catch (err) {
      alert('Erreur lors de la mise à jour du statut');
    }
  };

  const handleLogout = () => {
    logout();
    navigate('/livreur/login');
  };

  // Statistiques
  const commandesEnCours = commandes.filter(c => 
    c.statut === 'EN_LIVRAISON' || c.statut === 'PREPAREE'
  ).length;
  
  const commandesLivrees = commandes.filter(c => 
    c.statut === 'LIVREE'
  ).length;

  if (loading) return <Loading message="Chargement du tableau de bord..." />;

  return (
    <div style={styles.container}>
      {/* Header */}
      <div style={styles.header}>
        <div style={styles.profileSection}>
          <div style={styles.avatar}>
            {livreur?.nom?.charAt(0)}
          </div>
          <div>
            <h1 style={styles.welcomeText}>Bonjour, {livreur?.nom}</h1>
            <p style={styles.vehiculeText}>
              🛵 {livreur?.vehicule} • {livreur?.position}
            </p>
          </div>
        </div>

        <div style={styles.actions}>
          <button
            onClick={handleToggleDisponibilite}
            style={{
              ...styles.disponibiliteButton,
              backgroundColor: livreur?.disponible ? '#16a34a' : '#ef4444',
            }}
          >
            <Power size={20} />
            <span>{livreur?.disponible ? 'Disponible' : 'Indisponible'}</span>
          </button>

          <button onClick={handleLogout} style={styles.logoutButton}>
            <LogOut size={20} />
          </button>
        </div>
      </div>

      {/* Stats */}
      <div style={styles.stats}>
        <StatCard
          icon={<Package size={24} color="#2563eb" />}
          label="En cours"
          value={commandesEnCours}
          color="#dbeafe"
        />
        <StatCard
          icon={<CheckCircle size={24} color="#16a34a" />}
          label="Livrées"
          value={commandesLivrees}
          color="#dcfce7"
        />
        <StatCard
          icon={<Star size={24} color="#f59e0b" />}
          label="Note"
          value={livreur?.rating?.toFixed(1) || 'N/A'}
          color="#fef3c7"
        />
      </div>

      {/* Commandes */}
      <div style={styles.commandesSection}>
        <div style={styles.commandesHeader}>
          <h2 style={styles.sectionTitle}>Mes commandes</h2>
          <button 
            onClick={fetchCommandes} 
            disabled={refreshing}
            style={styles.refreshButton}
          >
            {refreshing ? 'Actualisation...' : '🔄 Actualiser'}
          </button>
        </div>

        {error && (
          <div style={styles.error}>{error}</div>
        )}

        {commandes.length === 0 ? (
          <div style={styles.noCommandes}>
            <Clock size={48} color="#9ca3af" />
            <p style={styles.noCommandesText}>
              Aucune commande pour le moment
            </p>
          </div>
        ) : (
          <div style={styles.commandesGrid}>
            {commandes.map((commande) => (
              <CommandeLivreurCard
                key={commande.id}
                commande={commande}
                onUpdateStatut={handleUpdateStatut}
              />
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

const StatCard = ({ icon, label, value, color }) => {
  return (
    <div style={{ ...styles.statCard, backgroundColor: color }}>
      <div style={styles.statIcon}>{icon}</div>
      <div>
        <p style={styles.statValue}>{value}</p>
        <p style={styles.statLabel}>{label}</p>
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
  header: {
    maxWidth: '1200px',
    margin: '0 auto 2rem',
    backgroundColor: 'white',
    borderRadius: '1rem',
    padding: '1.5rem',
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    flexWrap: 'wrap',
    gap: '1rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
  },
  profileSection: {
    display: 'flex',
    alignItems: 'center',
    gap: '1rem',
  },
  avatar: {
    width: '60px',
    height: '60px',
    borderRadius: '50%',
    backgroundColor: '#2563eb',
    color: 'white',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    fontSize: '1.5rem',
    fontWeight: 'bold',
  },
  welcomeText: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    color: '#111827',
    marginBottom: '0.25rem',
  },
  vehiculeText: {
    fontSize: '0.875rem',
    color: '#6b7280',
  },
  actions: {
    display: 'flex',
    gap: '1rem',
  },
  disponibiliteButton: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.5rem',
    padding: '0.75rem 1.5rem',
    border: 'none',
    borderRadius: '0.5rem',
    color: 'white',
    fontSize: '1rem',
    fontWeight: '600',
    cursor: 'pointer',
  },
  logoutButton: {
    padding: '0.75rem',
    backgroundColor: '#ef4444',
    color: 'white',
    border: 'none',
    borderRadius: '0.5rem',
    cursor: 'pointer',
    display: 'flex',
    alignItems: 'center',
  },
  stats: {
    maxWidth: '1200px',
    margin: '0 auto 2rem',
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fit, minmax(200px, 1fr))',
    gap: '1rem',
  },
  statCard: {
    padding: '1.5rem',
    borderRadius: '0.75rem',
    display: 'flex',
    alignItems: 'center',
    gap: '1rem',
  },
  statIcon: {},
  statValue: {
    fontSize: '2rem',
    fontWeight: 'bold',
    color: '#111827',
  },
  statLabel: {
    fontSize: '0.875rem',
    color: '#6b7280',
    fontWeight: '600',
  },
  commandesSection: {
    maxWidth: '1200px',
    margin: '0 auto',
  },
  commandesHeader: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: '1.5rem',
  },
  sectionTitle: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    color: '#111827',
  },
  refreshButton: {
    padding: '0.5rem 1rem',
    backgroundColor: 'white',
    border: '1px solid #e5e7eb',
    borderRadius: '0.5rem',
    cursor: 'pointer',
    fontSize: '0.875rem',
  },
  error: {
    backgroundColor: '#fee2e2',
    color: '#991b1b',
    padding: '1rem',
    borderRadius: '0.5rem',
    marginBottom: '1.5rem',
  },
  noCommandes: {
    textAlign: 'center',
    padding: '4rem',
    backgroundColor: 'white',
    borderRadius: '1rem',
  },
  noCommandesText: {
    marginTop: '1rem',
    fontSize: '1.125rem',
    color: '#6b7280',
  },
  commandesGrid: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(350px, 1fr))',
    gap: '1.5rem',
  },
};

export default LivreurDashboard;