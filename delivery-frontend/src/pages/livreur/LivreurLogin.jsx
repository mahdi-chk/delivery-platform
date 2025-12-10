import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useLivreur } from '../../context/LivreurContext';
import livreurService from '../../services/livreurService';
import { Truck, LogIn } from 'lucide-react';

const LivreurLogin = () => {
  const navigate = useNavigate();
  const { login, isAuthenticated } = useLivreur();
  const [livreurs, setLivreurs] = useState([]);
  const [selectedLivreur, setSelectedLivreur] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    if (isAuthenticated) {
      navigate('/livreur/dashboard');
    }
    fetchLivreurs();
  }, [isAuthenticated]);

  const fetchLivreurs = async () => {
    try {
      setLoading(true);
      const livreurs = await livreurService.getAllLivreurs();
      setLivreurs(livreurs);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const handleLogin = () => {
    if (!selectedLivreur) {
      setError('Veuillez sélectionner un livreur');
      return;
    }

    const livreur = livreurs.find(l => l.id === parseInt(selectedLivreur));
    if (livreur) {
      login(livreur);
      navigate('/livreur/dashboard');
    }
  };

  return (
    <div style={styles.container}>
      <div style={styles.loginCard}>
        <div style={styles.header}>
          <Truck size={48} color="#2563eb" />
          <h1 style={styles.title}>Espace Livreur</h1>
          <p style={styles.subtitle}>Connectez-vous pour gérer vos livraisons</p>
        </div>

        {error && (
          <div style={styles.error}>{error}</div>
        )}

        {loading ? (
          <p style={styles.loading}>Chargement...</p>
        ) : (
          <>
            <div style={styles.formGroup}>
              <label style={styles.label}>Sélectionnez votre profil</label>
              <select
                value={selectedLivreur}
                onChange={(e) => setSelectedLivreur(e.target.value)}
                style={styles.select}
              >
                <option value="">-- Choisir un livreur --</option>
                {livreurs.map((livreur) => (
                  <option key={livreur.id} value={livreur.id}>
                    {livreur.nom} - {livreur.vehicule}
                  </option>
                ))}
              </select>
            </div>

            <button onClick={handleLogin} style={styles.loginButton}>
              <LogIn size={20} />
              <span>Se connecter</span>
            </button>
          </>
        )}

        <div style={styles.note}>
          <p style={styles.noteText}>
            📝 Note : Ceci est une démo. En production, utilisez une authentification sécurisée.
          </p>
        </div>
      </div>
    </div>
  );
};

const styles = {
  container: {
    minHeight: '100vh',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: '#f9fafb',
    padding: '2rem',
  },
  loginCard: {
    backgroundColor: 'white',
    borderRadius: '1rem',
    padding: '3rem',
    maxWidth: '500px',
    width: '100%',
    boxShadow: '0 4px 6px rgba(0,0,0,0.1)',
  },
  header: {
    textAlign: 'center',
    marginBottom: '2rem',
  },
  title: {
    fontSize: '2rem',
    fontWeight: 'bold',
    color: '#111827',
    marginTop: '1rem',
    marginBottom: '0.5rem',
  },
  subtitle: {
    fontSize: '1rem',
    color: '#6b7280',
  },
  error: {
    backgroundColor: '#fee2e2',
    color: '#991b1b',
    padding: '1rem',
    borderRadius: '0.5rem',
    marginBottom: '1.5rem',
    textAlign: 'center',
  },
  loading: {
    textAlign: 'center',
    color: '#6b7280',
    padding: '2rem',
  },
  formGroup: {
    marginBottom: '1.5rem',
  },
  label: {
    display: 'block',
    fontSize: '0.875rem',
    fontWeight: '600',
    color: '#374151',
    marginBottom: '0.5rem',
  },
  select: {
    width: '100%',
    padding: '0.75rem',
    border: '1px solid #d1d5db',
    borderRadius: '0.5rem',
    fontSize: '1rem',
    outline: 'none',
  },
  loginButton: {
    width: '100%',
    padding: '1rem',
    backgroundColor: '#2563eb',
    color: 'white',
    border: 'none',
    borderRadius: '0.5rem',
    fontSize: '1rem',
    fontWeight: '600',
    cursor: 'pointer',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    gap: '0.5rem',
  },
  note: {
    marginTop: '2rem',
    padding: '1rem',
    backgroundColor: '#f3f4f6',
    borderRadius: '0.5rem',
  },
  noteText: {
    fontSize: '0.875rem',
    color: '#6b7280',
    textAlign: 'center',
  },
};

export default LivreurLogin;