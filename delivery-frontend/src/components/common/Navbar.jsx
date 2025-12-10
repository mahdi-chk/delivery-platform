import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { ShoppingCart, Home, History, Package } from 'lucide-react';
import { usePanier } from '../../context/PanierContext';

const Navbar = () => {
  const { compterArticles } = usePanier();
  const navigate = useNavigate();
  const nombreArticles = compterArticles();

  return (
    <nav style={styles.navbar}>
      <div style={styles.container}>
        <Link to="/" style={styles.logo}>
          🚚 DeliveryApp
        </Link>

        <div style={styles.menu}>
          <Link to="/" style={styles.menuItem}>
            <Home size={20} />
            <span>Accueil</span>
          </Link>

          <Link to="/restaurants" style={styles.menuItem}>
            <Package size={20} />
            <span>Restaurants</span>
          </Link>

          <button 
            onClick={() => navigate('/checkout')} 
            style={styles.cartButton}
          >
            <ShoppingCart size={20} />
            <span>Panier</span>
            {nombreArticles > 0 && (
              <span style={styles.badge}>{nombreArticles}</span>
            )}
          </button>
        </div>
      </div>
    </nav>
  );
};

const styles = {
  navbar: {
    backgroundColor: '#2563eb',
    color: 'white',
    padding: '1rem 0',
    boxShadow: '0 2px 4px rgba(0,0,0,0.1)',
    position: 'sticky',
    top: 0,
    zIndex: 1000,
  },
  container: {
    maxWidth: '1200px',
    margin: '0 auto',
    padding: '0 1rem',
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
  },
  logo: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    color: 'white',
    textDecoration: 'none',
  },
  menu: {
    display: 'flex',
    gap: '2rem',
    alignItems: 'center',
  },
  menuItem: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.5rem',
    color: 'white',
    textDecoration: 'none',
    fontSize: '1rem',
    transition: 'opacity 0.2s',
  },
  cartButton: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.5rem',
    backgroundColor: '#1e40af',
    color: 'white',
    border: 'none',
    padding: '0.5rem 1rem',
    borderRadius: '0.5rem',
    cursor: 'pointer',
    fontSize: '1rem',
    position: 'relative',
    transition: 'background-color 0.2s',
  },
  badge: {
    position: 'absolute',
    top: '-8px',
    right: '-8px',
    backgroundColor: '#ef4444',
    color: 'white',
    borderRadius: '50%',
    width: '24px',
    height: '24px',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    fontSize: '0.75rem',
    fontWeight: 'bold',
  },
};

export default Navbar;