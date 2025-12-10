import React from 'react';
import { useNavigate } from 'react-router-dom';
import { Star, Clock, MapPin } from 'lucide-react';

const RestaurantCard = ({ restaurant }) => {
  const navigate = useNavigate();

  const handleClick = () => {
    navigate(`/restaurant/${restaurant.id}`);
  };

  return (
    <div style={styles.card} onClick={handleClick}>
      <div style={styles.imageContainer}>
        <div style={styles.imagePlaceholder}>
          🍽️
        </div>
        {!restaurant.disponible && (
          <div style={styles.closedBadge}>Fermé</div>
        )}
      </div>

      <div style={styles.content}>
        <h3 style={styles.name}>{restaurant.nom}</h3>
        
        <div style={styles.info}>
          <MapPin size={16} color="#6b7280" />
          <span style={styles.infoText}>{restaurant.adresse}</span>
        </div>

        <div style={styles.info}>
          <Clock size={16} color="#6b7280" />
          <span style={styles.infoText}>
            {restaurant.horairesOuverture || '11h-23h'}
          </span>
        </div>

        <div style={styles.footer}>
          <div style={styles.rating}>
            <Star size={16} color="#fbbf24" fill="#fbbf24" />
            <span style={styles.ratingText}>{restaurant.rating || 'N/A'}</span>
          </div>

          <div style={styles.cuisine}>
            {restaurant.typesCuisine}
          </div>
        </div>
      </div>
    </div>
  );
};

const styles = {
  card: {
    backgroundColor: 'white',
    borderRadius: '0.75rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
    overflow: 'hidden',
    cursor: 'pointer',
    transition: 'transform 0.2s, box-shadow 0.2s',
  },
  imageContainer: {
    position: 'relative',
    height: '180px',
    backgroundColor: '#f3f4f6',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
  },
  imagePlaceholder: {
    fontSize: '4rem',
  },
  closedBadge: {
    position: 'absolute',
    top: '1rem',
    right: '1rem',
    backgroundColor: '#ef4444',
    color: 'white',
    padding: '0.25rem 0.75rem',
    borderRadius: '9999px',
    fontSize: '0.875rem',
    fontWeight: 'bold',
  },
  content: {
    padding: '1.25rem',
  },
  name: {
    fontSize: '1.25rem',
    fontWeight: 'bold',
    marginBottom: '0.75rem',
    color: '#111827',
  },
  info: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.5rem',
    marginBottom: '0.5rem',
  },
  infoText: {
    fontSize: '0.875rem',
    color: '#6b7280',
  },
  footer: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginTop: '1rem',
    paddingTop: '1rem',
    borderTop: '1px solid #e5e7eb',
  },
  rating: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.25rem',
  },
  ratingText: {
    fontSize: '0.875rem',
    fontWeight: '600',
    color: '#111827',
  },
  cuisine: {
    fontSize: '0.75rem',
    color: '#6b7280',
    backgroundColor: '#f3f4f6',
    padding: '0.25rem 0.75rem',
    borderRadius: '9999px',
  },
};

// Hover effect
const cardHoverStyle = `
  .restaurant-card:hover {
    transform: translateY(-4px);
    box-shadow: 0 10px 15px -3px rgba(0,0,0,0.1);
  }
`;

const styleSheet = document.styleSheets[0];
styleSheet.insertRule(cardHoverStyle, styleSheet.cssRules.length);

export default RestaurantCard;