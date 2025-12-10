import React from 'react';
import RestaurantMenu from '../components/restaurant/RestaurantMenu';

const MenuPage = () => {
  return (
    <div style={styles.container}>
      <RestaurantMenu />
    </div>
  );
};

const styles = {
  container: {
    minHeight: '100vh',
    backgroundColor: '#f9fafb',
  },
};

export default MenuPage;