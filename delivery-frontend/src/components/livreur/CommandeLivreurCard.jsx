import React from 'react';
import { MapPin, Phone, CheckCircle, Package } from 'lucide-react';

const CommandeLivreurCard = ({ commande, onUpdateStatut }) => {
  const getStatutColor = (statut) => {
    switch (statut) {
      case 'EN_ATTENTE':
        return '#f59e0b';
      case 'CONFIRMEE':
        return '#3b82f6';
      case 'PREPAREE':
        return '#8b5cf6';
      case 'EN_LIVRAISON':
        return '#2563eb';
      case 'LIVREE':
        return '#16a34a';
      case 'ANNULEE':
        return '#ef4444';
      default:
        return '#6b7280';
    }
  };

  const getNextStatut = (currentStatut) => {
    switch (currentStatut) {
      case 'PREPAREE':
        return { statut: 'EN_LIVRAISON', label: 'Commencer la livraison' };
      case 'EN_LIVRAISON':
        return { statut: 'LIVREE', label: 'Marquer comme livrée' };
      default:
        return null;
    }
  };

  const nextAction = getNextStatut(commande.statut);

  return (
    <div style={styles.card}>
      <div style={styles.header}>
        <div style={styles.headerTop}>
          <h3 style={styles.commandeId}>Commande #{commande.id}</h3>
          <span 
            style={{
              ...styles.statutBadge,
              backgroundColor: getStatutColor(commande.statut),
            }}
          >
            {commande.statut}
          </span>
        </div>
        <p style={styles.restaurant}>
          📍 {commande.restaurantNom || 'Restaurant'}
        </p>
      </div>

      <div style={styles.content}>
        <div style={styles.clientInfo}>
          <h4 style={styles.sectionTitle}>Client</h4>
          <p style={styles.clientName}>{commande.clientNom}</p>
          <div style={styles.infoRow}>
            <MapPin size={16} color="#6b7280" />
            <span style={styles.infoText}>{commande.clientAdresse}</span>
          </div>
          {commande.clientTelephone && (
            <a 
              href={`tel:${commande.clientTelephone}`}
              style={styles.phoneLink}
            >
              <Phone size={16} />
              <span>{commande.clientTelephone}</span>
            </a>
          )}
        </div>

        <div style={styles.orderDetails}>
          <h4 style={styles.sectionTitle}>Détails</h4>
          {commande.lignesCommande?.map((ligne, index) => (
            <div key={index} style={styles.orderItem}>
              <span>{ligne.quantite}x {ligne.platNom}</span>
              <span>{ligne.prixUnitaire?.toFixed(2)} DH</span>
            </div>
          ))}
          <div style={styles.total}>
            <span style={styles.totalLabel}>Total</span>
            <span style={styles.totalAmount}>
              {commande.montantTotal?.toFixed(2)} DH
            </span>
          </div>
        </div>
      </div>

      {nextAction && (
        <button
          onClick={() => onUpdateStatut(commande.id, nextAction.statut)}
          style={styles.actionButton}
        >
          <CheckCircle size={20} />
          <span>{nextAction.label}</span>
        </button>
      )}
    </div>
  );
};

const styles = {
  card: {
    backgroundColor: 'white',
    borderRadius: '0.75rem',
    overflow: 'hidden',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
    transition: 'transform 0.2s, box-shadow 0.2s',
  },
  header: {
    padding: '1.25rem',
    backgroundColor: '#f9fafb',
    borderBottom: '1px solid #e5e7eb',
  },
  headerTop: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: '0.5rem',
  },
  commandeId: {
    fontSize: '1.125rem',
    fontWeight: 'bold',
    color: '#111827',
  },
  statutBadge: {
    padding: '0.25rem 0.75rem',
    borderRadius: '9999px',
    color: 'white',
    fontSize: '0.75rem',
    fontWeight: '600',
  },
  restaurant: {
    fontSize: '0.875rem',
    color: '#6b7280',
  },
  content: {
    padding: '1.25rem',
  },
  clientInfo: {
    marginBottom: '1.5rem',
    paddingBottom: '1.5rem',
    borderBottom: '1px solid #e5e7eb',
  },
  sectionTitle: {
    fontSize: '0.875rem',
    fontWeight: '600',
    color: '#6b7280',
    marginBottom: '0.75rem',
    textTransform: 'uppercase',
  },
  clientName: {
    fontSize: '1.125rem',
    fontWeight: '600',
    color: '#111827',
    marginBottom: '0.5rem',
  },
  infoRow: {
    display: 'flex',
    alignItems: 'start',
    gap: '0.5rem',
    marginBottom: '0.5rem',
  },
  infoText: {
    fontSize: '0.875rem',
    color: '#6b7280',
    lineHeight: '1.5',
  },
  phoneLink: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.5rem',
    padding: '0.5rem 1rem',
    backgroundColor: '#2563eb',
    color: 'white',
    textDecoration: 'none',
    borderRadius: '0.5rem',
    fontSize: '0.875rem',
    fontWeight: '600',
    marginTop: '0.75rem',
    width: 'fit-content',
  },
  orderDetails: {},
  orderItem: {
    display: 'flex',
    justifyContent: 'space-between',
    fontSize: '0.875rem',
    color: '#374151',
    marginBottom: '0.5rem',
  },
  total: {
    display: 'flex',
    justifyContent: 'space-between',
    marginTop: '1rem',
    paddingTop: '1rem',
    borderTop: '1px solid #e5e7eb',
  },
  totalLabel: {
    fontSize: '1rem',
    fontWeight: '600',
    color: '#111827',
  },
    totalAmount: {
    fontSize: '1.125rem',
    fontWeight: 'bold',
    color: '#16a34a',
  },
  actionButton: {
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    gap: '0.5rem',
    width: '100%',
    padding: '0.75rem 1rem',
    backgroundColor: '#2563eb',
    color: 'white',
    border: 'none',
    borderRadius: '0.5rem',
    fontSize: '0.875rem',
    fontWeight: '600',
    cursor: 'pointer',
    transition: 'background-color 0.2s',
    marginTop: '1.25rem',
  },
};

export default CommandeLivreurCard;