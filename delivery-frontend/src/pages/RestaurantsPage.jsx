import React from 'react';
import RestaurantList from '../components/restaurant/RestaurantList';

const RestaurantsPage = () => {
  return (
    <div style={styles.container}>
      <RestaurantList />
    </div>
  );
};

const styles = {
  container: {
    minHeight: '100vh',
    backgroundColor: '#f9fafb',
  },
};

export default RestaurantsPage;