import React from 'react';

const Footer = () => {
  return (
    <footer style={styles.footer}>
      <div style={styles.container}>
        <p>© 2025 DeliveryApp </p>
        <p style={styles.tech}>
          Spring Boot • Spring Cloud • React • MySQL
        </p>
      </div>
    </footer>
  );
};

const styles = {
  footer: {
    backgroundColor: '#1f2937',
    color: 'white',
    padding: '2rem 0',
    marginTop: 'auto',
  },
  container: {
    maxWidth: '1200px',
    margin: '0 auto',
    textAlign: 'center',
  },
  tech: {
    marginTop: '0.5rem',
    fontSize: '0.875rem',
    color: '#9ca3af',
  },
};

export default Footer;