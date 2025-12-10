import React, { useState } from 'react';

const CommandeForm = ({ onSubmit, loading }) => {
  const [formData, setFormData] = useState({
    clientNom: '',
    clientAdresse: '',
    clientTelephone: '',
  });

  const [errors, setErrors] = useState({});

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
    // Clear error when user starts typing
    if (errors[name]) {
      setErrors({ ...errors, [name]: '' });
    }
  };

  const validate = () => {
    const newErrors = {};

    if (!formData.clientNom.trim()) {
      newErrors.clientNom = 'Le nom est obligatoire';
    }

    if (!formData.clientAdresse.trim()) {
      newErrors.clientAdresse = "L'adresse est obligatoire";
    }

    if (formData.clientTelephone && !/^[0-9+\-\s()]*$/.test(formData.clientTelephone)) {
      newErrors.clientTelephone = 'Format de téléphone invalide';
    }

    return newErrors;
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    
    const newErrors = validate();
    if (Object.keys(newErrors).length > 0) {
      setErrors(newErrors);
      return;
    }

    onSubmit(formData);
  };

  return (
    <form onSubmit={handleSubmit} style={styles.form}>
      <h3 style={styles.title}>Informations de livraison</h3>

      <div style={styles.formGroup}>
        <label style={styles.label}>Nom complet *</label>
        <input
          type="text"
          name="clientNom"
          value={formData.clientNom}
          onChange={handleChange}
          style={{
            ...styles.input,
            ...(errors.clientNom ? styles.inputError : {}),
          }}
          placeholder="Ex: Ahmed Tazi"
        />
        {errors.clientNom && (
          <span style={styles.errorText}>{errors.clientNom}</span>
        )}
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Adresse de livraison *</label>
        <textarea
          name="clientAdresse"
          value={formData.clientAdresse}
          onChange={handleChange}
          style={{
            ...styles.textarea,
            ...(errors.clientAdresse ? styles.inputError : {}),
          }}
          placeholder="Ex: 12 Rue Allal Ben Abdellah, Rabat"
          rows="3"
        />
        {errors.clientAdresse && (
          <span style={styles.errorText}>{errors.clientAdresse}</span>
        )}
      </div>

      <div style={styles.formGroup}>
        <label style={styles.label}>Téléphone</label>
        <input
          type="tel"
          name="clientTelephone"
          value={formData.clientTelephone}
          onChange={handleChange}
          style={{
            ...styles.input,
            ...(errors.clientTelephone ? styles.inputError : {}),
          }}
          placeholder="Ex: +212 537 12 34 56"
        />
        {errors.clientTelephone && (
          <span style={styles.errorText}>{errors.clientTelephone}</span>
        )}
      </div>

      <button
        type="submit"
        disabled={loading}
        style={{
          ...styles.submitButton,
          ...(loading ? styles.submitButtonDisabled : {}),
        }}
      >
        {loading ? 'Commande en cours...' : 'Confirmer la commande'}
      </button>
    </form>
  );
};

const styles = {
  form: {
    backgroundColor: 'white',
    borderRadius: '0.75rem',
    padding: '1.5rem',
    boxShadow: '0 1px 3px rgba(0,0,0,0.1)',
  },
  title: {
    fontSize: '1.5rem',
    fontWeight: 'bold',
    marginBottom: '1.5rem',
    color: '#111827',
  },
  formGroup: {
    marginBottom: '1.25rem',
  },
  label: {
    display: 'block',
    fontSize: '0.875rem',
    fontWeight: '600',
    color: '#374151',
    marginBottom: '0.5rem',
  },
  input: {
    width: '100%',
    padding: '0.75rem',
    border: '1px solid #d1d5db',
    borderRadius: '0.5rem',
    fontSize: '1rem',
    outline: 'none',
    transition: 'border-color 0.2s',
    boxSizing: 'border-box',
  },
  textarea: {
    width: '100%',
    padding: '0.75rem',
    border: '1px solid #d1d5db',
    borderRadius: '0.5rem',
    fontSize: '1rem',
    outline: 'none',
    transition: 'border-color 0.2s',
    resize: 'vertical',
    fontFamily: 'inherit',
    boxSizing: 'border-box',
  },
  inputError: {
    borderColor: '#ef4444',
  },
  errorText: {
    display: 'block',
    fontSize: '0.875rem',
    color: '#ef4444',
    marginTop: '0.25rem',
  },
  submitButton: {
    width: '100%',
    padding: '1rem',
    backgroundColor: '#2563eb',
    color: 'white',
    border: 'none',
    borderRadius: '0.5rem',
    fontSize: '1rem',
    fontWeight: '600',
    cursor: 'pointer',
    transition: 'background-color 0.2s',
  },
  submitButtonDisabled: {
    backgroundColor: '#9ca3af',
    cursor: 'not-allowed',
  },
};

export default CommandeForm;