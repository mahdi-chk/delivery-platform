import React from 'react';
import { Trash2, Plus, Minus } from 'lucide-react';
import { usePanier } from '../../context/PanierContext';

const Panier = () => {
  const {
    panier,
    restaurant,
    ajouterAuPanier,
    retirerDuPanier,
    supprimerDuPanier,
    calculerTotal,
  } = usePanier();

  if (panier.length === 0) {
    return (
      <div style={styles.emptyCart}>
        <p style={styles.emptyText}>🛒 Votre panier est vide</p>
      </div>
    );
  }

  return (
    <div style={styles.container}>
      <h3 style={styles.title}>Votre Panier</h3>
      
      {restaurant && (
        <div style={styles.restaurantBanner}>
          <span>📍 {restaurant.nom}</span>
        </div>
      )}

      <div style={styles.items}>
        {panier.map((item) => (
          <div key={item.id} style={styles.item}>
            <div style={styles.itemInfo}>
              <h4 style={styles.itemName}>{item.nom}</h4>
              <p style={styles.itemPrice}>{item.prix?.toFixed(2)} DH</p>
            </div>

            <div style={styles.itemActions}>
              <button
                onClick={() => retirerDuPanier(item.id)}
                style={styles.quantityButton}
              >
                <Minus size={16} />
              </button>
              
              <span style={styles.quantity}>{item.quantite}</span>
              
              <button
                onClick={() => ajouterAuPanier(item, restaurant)}
                style={styles.quantityButton}
              >
                <Plus size={16} />
              </button>

              <button
                onClick={() => supprimerDuPanier(item.id)}
                style={styles.deleteButton}
              >
                <Trash2 size={18} />
              </button>
            </div>
          </div>
        ))}
      </div>

      <div style={styles.total}>
        <span style={styles.totalLabel}>Total</span>
        <span style={styles.totalAmount}>{calculerTotal().toFixed(2)} DH</span>
      </div>
    </div>
  );
};

const styles = {
  container: {
    backgroundColor: 'white',
    borderRadius: '0.75rem',
    padding: '1.5rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
  },
  title: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    marginBottom: '1rem',
    color: '#111827',
  },
  restaurantBanner: {
    backgroundColor: '#dbeafe',
    color: '#2563eb',
    padding: '0.75rem',
    borderRadius: '0.5rem',
    marginBottom: '1rem',
    fontSize: '0.875rem',
    fontWeight: '600',
  },
  items: {
    marginBottom: '1.5rem',
  },
  item: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    padding: '1rem 0',
    borderBottom: '1px solid #e5e7eb',
  },
  itemInfo: {
    flex: 1,
  },
  itemName: {
    fontSize: '1rem',
    fontWeight: '600',
    color: '#111827',
    marginBottom: '0.25rem',
  },
  itemPrice: {
    fontSize: '0.875rem',
    color: '#6b7280',
  },
  itemActions: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.75rem',
  },
  quantityButton: {
    width: '32px',
    height: '32px',
    border: '1px solid #e5e7eb',
    backgroundColor: 'white',
    borderRadius: '0.375rem',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    cursor: 'pointer',
    transition: 'background-color 0.2s',
  },
  quantity: {
    fontSize: '1rem',
    fontWeight: '600',
    minWidth: '30px',
    textAlign: 'center',
  },
  deleteButton: {
    padding: '0.5rem',
    border: 'none',
    backgroundColor: 'transparent',
    color: '#ef4444',
    cursor: 'pointer',
  },
  total: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    paddingTop: '1rem',
    borderTop: '2px solid #e5e7eb',
  },
  totalLabel: {
    fontSize: '1.25rem',
    fontWeight: 'bold',
    color: '#111827',
  },
  totalAmount: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    color: '#2563eb',
  },
  emptyCart: {
    textAlign: 'center',
    padding: '3rem',
  },
  emptyText: {
    fontSize: '1.125rem',
    color: '#6b7280',
  },
};

export default Panier;