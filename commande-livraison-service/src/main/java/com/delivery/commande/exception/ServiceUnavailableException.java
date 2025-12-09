package com.delivery.commande.exception;

/**
 * Exception levée quand un service externe est indisponible
 */
public class ServiceUnavailableException extends RuntimeException {

    public ServiceUnavailableException(String message) {
        super(message);
    }
}