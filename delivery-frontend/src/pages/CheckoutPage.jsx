import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { ArrowLeft, CheckCircle } from 'lucide-react';
import Panier from '../components/commande/Panier';
import CommandeForm from '../components/commande/CommandeForm';
import { usePanier } from '../context/PanierContext';
import commandeService from '../services/commandeService';

const CheckoutPage = () => {
  const navigate = useNavigate();
  const { panier, restaurant, viderPanier } = usePanier();
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [commandeId, setCommandeId] = useState(null);

  const handleSubmit = async (formData) => {
    try {
      setLoading(true);
      setError(null);

      // Préparer les données de commande
      const commandeData = {
        clientNom: formData.clientNom,
        clientAdresse: formData.clientAdresse,
        clientTelephone: formData.clientTelephone,
        restaurantId: restaurant.id,
        items: panier.map(item => ({
          platId: item.id,
          quantite: item.quantite,
        })),
      };

      // Créer la commande
      const result = await commandeService.createCommande(commandeData);
      
      setCommandeId(result.id);
      viderPanier();
      
    } catch (err) {
      setError(err.message || 'Une erreur est survenue lors de la commande');
    } finally {
      setLoading(false);
    }
  };

  if (commandeId) {
    return (
      <div style={styles.container}>
        <div style={styles.successContainer}>
          <CheckCircle size={80} color="#16a34a" />
          <h1 style={styles.successTitle}>Commande confirmée !</h1>
          <p style={styles.successText}>
            Votre commande #{commandeId} a été enregistrée avec succès.
          </p>
          <p style={styles.successSubtext}>
            Vous recevrez votre commande dans 30-45 minutes.
          </p>
          
          <div style={styles.successButtons}>
            <button 
              onClick={() => navigate(`/tracking/${commandeId}`)}
              style={styles.trackButton}
            >
              Suivre ma commande
            </button>
            <button 
              onClick={() => navigate('/restaurants')}
              style={styles.newOrderButton}
            >
              Nouvelle commande
            </button>
          </div>
        </div>
      </div>
    );
  }

  if (panier.length === 0) {
    return (
      <div style={styles.container}>
        <div style={styles.emptyContainer}>
          <h2 style={styles.emptyTitle}>Votre panier est vide</h2>
          <p style={styles.emptyText}>
            Ajoutez des plats depuis nos restaurants pour passer commande
          </p>
          <button 
            onClick={() => navigate('/restaurants')}
            style={styles.browseButton}
          >
            Découvrir les restaurants
          </button>
        </div>
      </div>
    );
  }

  return (
    <div style={styles.container}>
      <div style={styles.content}>
        <button onClick={() => navigate(-1)} style={styles.backButton}>
          <ArrowLeft size={20} />
          <span>Retour</span>
        </button>

        <h1 style={styles.title}>Finaliser la commande</h1>

        {error && (
          <div style={styles.errorBanner}>
            <p>{error}</p>
          </div>
        )}

        <div style={styles.grid}>
          <div style={styles.formColumn}>
            <CommandeForm onSubmit={handleSubmit} loading={loading} />
          </div>

          <div style={styles.cartColumn}>
            <Panier />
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
    maxWidth: '1200px',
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
  errorBanner: {
    backgroundColor: '#fee2e2',
    color: '#991b1b',
    padding: '1rem',
    borderRadius: '0.5rem',
    marginBottom: '1.5rem',
  },
  grid: {
    display: 'grid',
    gridTemplateColumns: '1fr',
    gap: '2rem',
  },
  formColumn: {},
  cartColumn: {},
  successContainer: {
    maxWidth: '600px',
    margin: '4rem auto',
    textAlign: 'center',
    backgroundColor: 'white',
    padding: '3rem',
    borderRadius: '1rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
  },
  successTitle: {
    fontSize: '2rem',
    fontWeight: 'bold',
    color: '#111827',
    marginTop: '1.5rem',
    marginBottom: '1rem',
  },
  successText: {
    fontSize: '1.125rem',
    color: '#374151',
    marginBottom: '0.5rem',
  },
  successSubtext: {
    fontSize: '1rem',
    color: '#6b7280',
    marginBottom: '2rem',
  },
  successButtons: {
    display: 'flex',
    flexDirection: 'column',
    gap: '1rem',
  },
  trackButton: {
    padding: '1rem',
    backgroundColor: '#2563eb',
    color: 'white',
    border: 'none',
    borderRadius: '0.5rem',
    fontSize: '1rem',
    fontWeight: '600',
    cursor: 'pointer',
  },
  newOrderButton: {
    padding: '1rem',
    backgroundColor: 'white',
    color: '#2563eb',
    border: '2px solid #2563eb',
    borderRadius: '0.5rem',
    fontSize: '1rem',
    fontWeight: '600',
    cursor: 'pointer',
  },
  emptyContainer: {
    maxWidth: '600px',
    margin: '4rem auto',
    textAlign: 'center',
    backgroundColor: 'white',
    padding: '3rem',
    borderRadius: '1rem',
  },
  emptyTitle: {
    fontSize: '1.75rem',
    fontWeight: 'bold',
    marginBottom: '1rem',
    color: '#111827',
  },
  emptyText: {
    fontSize: '1.125rem',
    color: '#6b7280',
    marginBottom: '2rem',
  },
  browseButton: {
    padding: '1rem 2rem',
    backgroundColor: '#2563eb',
    color: 'white',
    border: 'none',
    borderRadius: '0.5rem',
    fontSize: '1rem',
    fontWeight: '600',
    cursor: 'pointer',
  },
};

// Media query pour responsive
const mediaQueryStyle = `
  @media (min-width: 768px) {
    .checkout-grid {
      grid-template-columns: 1fr 400px;
    }
  }
`;

const styleSheet = document.styleSheets[0];
styleSheet.insertRule(mediaQueryStyle, styleSheet.cssRules.length);

export default CheckoutPage;