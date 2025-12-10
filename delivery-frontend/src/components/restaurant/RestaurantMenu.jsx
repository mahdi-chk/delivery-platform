import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { ArrowLeft, Star, Clock, MapPin, Plus, Minus, ShoppingCart } from 'lucide-react';
import Loading from '../common/Loading';
import restaurantService from '../../services/restaurantService';
import { usePanier } from '../../context/PanierContext';

const RestaurantMenu = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const { ajouterAuPanier, panier } = usePanier();
  
  const [restaurant, setRestaurant] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [quantities, setQuantities] = useState({});

  useEffect(() => {
    fetchRestaurantMenu();
  }, [id]);

  const fetchRestaurantMenu = async () => {
    try {
      setLoading(true);
      const data = await restaurantService.getRestaurantMenu(id);
      setRestaurant(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const handleAddToCart = (plat) => {
    const restaurantInfo = {
      id: restaurant.id,
      nom: restaurant.nom,
    };
    ajouterAuPanier(plat, restaurantInfo);
  };

  const getPlatQuantityInCart = (platId) => {
    const item = panier.find(item => item.id === platId);
    return item ? item.quantite : 0;
  };

  if (loading) return <Loading message="Chargement du menu..." />;
  if (error) return <div style={styles.error}>Erreur: {error}</div>;
  if (!restaurant) return <div style={styles.error}>Restaurant non trouvé</div>;

  return (
    <div style={styles.container}>
      {/* Header Restaurant */}
      <div style={styles.header}>
        <button onClick={() => navigate('/restaurants')} style={styles.backButton}>
          <ArrowLeft size={20} />
          <span>Retour</span>
        </button>

        <div style={styles.restaurantInfo}>
          <h1 style={styles.restaurantName}>{restaurant.nom}</h1>
          
          <div style={styles.restaurantDetails}>
            <div style={styles.detailItem}>
              <Star size={18} color="#fbbf24" fill="#fbbf24" />
              <span>{restaurant.rating || 'N/A'}</span>
            </div>
            <div style={styles.detailItem}>
              <MapPin size={18} color="#6b7280" />
              <span>{restaurant.adresse}</span>
            </div>
            <div style={styles.detailItem}>
              <Clock size={18} color="#6b7280" />
              <span>{restaurant.horairesOuverture}</span>
            </div>
          </div>

          <div style={styles.cuisineTag}>{restaurant.typesCuisine}</div>
        </div>
      </div>

      {/* Menu par catégorie */}
      <div style={styles.menuContainer}>
        <h2 style={styles.menuTitle}>Notre Menu</h2>
        
        {restaurant.menuParCategorie && Object.keys(restaurant.menuParCategorie).length > 0 ? (
          Object.entries(restaurant.menuParCategorie).map(([categorie, plats]) => (
            <div key={categorie} style={styles.categorySection}>
              <h3 style={styles.categoryTitle}>{categorie}</h3>
              <div style={styles.platsGrid}>
                {plats.map((plat) => (
                  <PlatCard
                    key={plat.id}
                    plat={plat}
                    onAdd={handleAddToCart}
                    quantityInCart={getPlatQuantityInCart(plat.id)}
                  />
                ))}
              </div>
            </div>
          ))
        ) : (
          <p style={styles.noMenu}>Aucun plat disponible pour le moment</p>
        )}
      </div>

      {/* Floating Cart Button */}
      {panier.length > 0 && (
        <button 
          onClick={() => navigate('/checkout')} 
          style={styles.floatingCart}
        >
          <ShoppingCart size={24} />
          <span>Voir le panier ({panier.length})</span>
        </button>
      )}
    </div>
  );
};

const PlatCard = ({ plat, onAdd, quantityInCart }) => {
  return (
    <div style={styles.platCard}>
      <div style={styles.platImage}>
        🍽️
      </div>
      
      <div style={styles.platContent}>
        <div style={styles.platHeader}>
          <h4 style={styles.platName}>{plat.nom}</h4>
          {!plat.disponible && (
            <span style={styles.unavailableBadge}>Indisponible</span>
          )}
        </div>
        
        <p style={styles.platDescription}>
          {plat.description || 'Délicieux plat de notre chef'}
        </p>
        
        <div style={styles.platFooter}>
          <span style={styles.platPrice}>{plat.prix?.toFixed(2)} DH</span>
          
          <button
            onClick={() => onAdd(plat)}
            disabled={!plat.disponible}
            style={{
              ...styles.addButton,
              ...(quantityInCart > 0 ? styles.addButtonActive : {}),
              ...(!plat.disponible ? styles.addButtonDisabled : {}),
            }}
          >
            <Plus size={18} />
            {quantityInCart > 0 && (
              <span style={styles.quantityBadge}>{quantityInCart}</span>
            )}
          </button>
        </div>
      </div>
    </div>
  );
};

const styles = {
  container: {
    minHeight: '100vh',
    backgroundColor: '#f9fafb',
  },
  header: {
    backgroundColor: 'white',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
    padding: '1.5rem',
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
    marginBottom: '1rem',
    fontSize: '0.875rem',
  },
  restaurantInfo: {
    maxWidth: '1200px',
    margin: '0 auto',
  },
  restaurantName: {
    fontSize: '2rem',
    fontWeight: 'bold',
    color: '#111827',
    marginBottom: '1rem',
  },
  restaurantDetails: {
    display: 'flex',
    gap: '2rem',
    flexWrap: 'wrap',
    marginBottom: '1rem',
  },
  detailItem: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.5rem',
    color: '#6b7280',
  },
  cuisineTag: {
    display: 'inline-block',
    padding: '0.5rem 1rem',
    backgroundColor: '#dbeafe',
    color: '#2563eb',
    borderRadius: '9999px',
    fontSize: '0.875rem',
    fontWeight: '600',
  },
  menuContainer: {
    maxWidth: '1200px',
    margin: '0 auto',
    padding: '2rem 1rem',
  },
  menuTitle: {
    fontSize: '1.75rem',
    fontWeight: 'bold',
    color: '#111827',
    marginBottom: '2rem',
  },
  categorySection: {
    marginBottom: '3rem',
  },
  categoryTitle: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    color: '#374151',
    marginBottom: '1.5rem',
    paddingBottom: '0.5rem',
    borderBottom: '2px solid #e5e7eb',
  },
  platsGrid: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(280px, 1fr))',
    gap: '1.5rem',
  },
  platCard: {
    backgroundColor: 'white',
    borderRadius: '0.75rem',
    overflow: 'hidden',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
    transition: 'transform 0.2s, box-shadow 0.2s',
  },
  platImage: {
    height: '120px',
    backgroundColor: '#f3f4f6',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    fontSize: '3rem',
  },
  platContent: {
    padding: '1rem',
  },
  platHeader: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'start',
    marginBottom: '0.5rem',
  },
  platName: {
    fontSize: '1.125rem',
    fontWeight: '600',
    color: '#111827',
    flex: 1,
  },
  unavailableBadge: {
    fontSize: '0.75rem',
    color: '#ef4444',
    backgroundColor: '#fee2e2',
    padding: '0.25rem 0.5rem',
    borderRadius: '0.25rem',
  },
  platDescription: {
    fontSize: '0.875rem',
    color: '#6b7280',
    marginBottom: '1rem',
    lineHeight: '1.5',
  },
  platFooter: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
  },
  platPrice: {
    fontSize: '1.25rem',
    fontWeight: 'bold',
    color: '#2563eb',
  },
  addButton: {
    position: 'relative',
    padding: '0.5rem 1rem',
    backgroundColor: '#2563eb',
    color: 'white',
    border: 'none',
    borderRadius: '0.5rem',
    cursor: 'pointer',
    display: 'flex',
    alignItems: 'center',
    gap: '0.25rem',
    transition: 'background-color 0.2s',
  },
  addButtonActive: {
    backgroundColor: '#16a34a',
  },
  addButtonDisabled: {
    backgroundColor: '#d1d5db',
    cursor: 'not-allowed',
  },
  quantityBadge: {
    marginLeft: '0.25rem',
    fontWeight: 'bold',
  },
  floatingCart: {
    position: 'fixed',
    bottom: '2rem',
    right: '2rem',
    backgroundColor: '#2563eb',
    color: 'white',
    border: 'none',
    borderRadius: '9999px',
    padding: '1rem 1.5rem',
    display: 'flex',
    alignItems: 'center',
    gap: '0.75rem',
    fontSize: '1rem',
    fontWeight: '600',
    cursor: 'pointer',
    boxShadow: '0 10px 15px -3px rgba(0,0,0,0.2)',
    zIndex: 1000,
    transition: 'transform 0.2s',
  },
  error: {
    textAlign: 'center',
    padding: '2rem',
    color: '#ef4444',
    fontSize: '1.125rem',
  },
  noMenu: {
    textAlign: 'center',
    padding: '3rem',
    color: '#6b7280',
    fontSize: '1.125rem',
  },
};

export default RestaurantMenu;