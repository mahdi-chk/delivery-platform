import React, { useState, useEffect } from 'react';
import { Search, Filter } from 'lucide-react';
import RestaurantCard from './RestaurantCard';
import Loading from '../common/Loading';
import restaurantService from '../../services/restaurantService';

const RestaurantList = () => {
  const [restaurants, setRestaurants] = useState([]);
  const [filteredRestaurants, setFilteredRestaurants] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedCuisine, setSelectedCuisine] = useState('all');

  useEffect(() => {
    fetchRestaurants();
  }, []);

  useEffect(() => {
    filterRestaurants();
  }, [searchTerm, selectedCuisine, restaurants]);

  const fetchRestaurants = async () => {
  try {
    console.log('🔄 Fetching restaurants from API...');
    setLoading(true);
    
    const data = await restaurantService.getAllRestaurants();
    
    console.log('✅ Restaurants received:', data);
    setRestaurants(data.restaurants || []);
    setFilteredRestaurants(data.restaurants || []);
  } catch (err) {
    console.error('❌ Error fetching restaurants:', err);
    setError(err.message);
  } finally {
    setLoading(false);
  }
  };

  const filterRestaurants = () => {
    let filtered = restaurants;

    // Filtre par recherche
    if (searchTerm) {
      filtered = filtered.filter((r) =>
        r.nom.toLowerCase().includes(searchTerm.toLowerCase())
      );
    }

    // Filtre par type de cuisine
    if (selectedCuisine !== 'all') {
      filtered = filtered.filter((r) =>
        r.typesCuisine?.toLowerCase().includes(selectedCuisine.toLowerCase())
      );
    }

    setFilteredRestaurants(filtered);
  };

  const cuisineTypes = ['all', 'Italien', 'Marocain', 'Japonais', 'Américain', 'Indien'];

  if (loading) return <Loading message="Chargement des restaurants..." />;
  if (error) return <div style={styles.error}>Erreur: {error}</div>;

  return (
    <div style={styles.container}>
      <div style={styles.header}>
        <h1 style={styles.title}>Restaurants Disponibles</h1>
        <p style={styles.subtitle}>
          {filteredRestaurants.length} restaurant(s) trouvé(s)
        </p>
      </div>

      <div style={styles.filters}>
        <div style={styles.searchBox}>
          <Search size={20} color="#6b7280" />
          <input
            type="text"
            placeholder="Rechercher un restaurant..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            style={styles.searchInput}
          />
        </div>

        <div style={styles.cuisineFilters}>
          <Filter size={20} color="#6b7280" />
          {cuisineTypes.map((cuisine) => (
            <button
              key={cuisine}
              onClick={() => setSelectedCuisine(cuisine)}
              style={{
                ...styles.cuisineButton,
                ...(selectedCuisine === cuisine ? styles.cuisineButtonActive : {}),
              }}
            >
              {cuisine === 'all' ? 'Tous' : cuisine}
            </button>
          ))}
        </div>
      </div>

      {filteredRestaurants.length === 0 ? (
        <div style={styles.noResults}>
          <p>Aucun restaurant trouvé</p>
        </div>
      ) : (
        <div style={styles.grid}>
          {filteredRestaurants.map((restaurant) => (
            <div key={restaurant.id} className="restaurant-card">
              <RestaurantCard restaurant={restaurant} />
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

const styles = {
  container: {
    maxWidth: '1200px',
    margin: '0 auto',
    padding: '2rem 1rem',
  },
  header: {
    marginBottom: '2rem',
  },
  title: {
    fontSize: '2rem',
    fontWeight: 'bold',
    color: '#111827',
    marginBottom: '0.5rem',
  },
  subtitle: {
    fontSize: '1rem',
    color: '#6b7280',
  },
  filters: {
    marginBottom: '2rem',
  },
  searchBox: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.75rem',
    padding: '0.75rem 1rem',
    backgroundColor: 'white',
    borderRadius: '0.5rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
    marginBottom: '1rem',
  },
  searchInput: {
    flex: 1,
    border: 'none',
    outline: 'none',
    fontSize: '1rem',
  },
  cuisineFilters: {
    display: 'flex',
    alignItems: 'center',
    gap: '0.75rem',
    flexWrap: 'wrap',
  },
  cuisineButton: {
    padding: '0.5rem 1rem',
    border: '1px solid #e5e7eb',
    backgroundColor: 'white',
    borderRadius: '9999px',
    cursor: 'pointer',
    fontSize: '0.875rem',
    transition: 'all 0.2s',
  },
  cuisineButtonActive: {
    backgroundColor: '#2563eb',
    color: 'white',
    borderColor: '#2563eb',
  },
  grid: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(300px, 1fr))',
    gap: '1.5rem',
  },
  error: {
    textAlign: 'center',
    padding: '2rem',
    color: '#ef4444',
    fontSize: '1.125rem',
  },
  noResults: {
    textAlign: 'center',
    padding: '4rem',
    color: '#6b7280',
    fontSize: '1.125rem',
  },
};

export default RestaurantList;