package com.delivery.commande.config;

import com.delivery.commande.exception.ResourceNotFoundException;
import com.delivery.commande.exception.ServiceUnavailableException;
import feign.Response;
import feign.codec.ErrorDecoder;

/**
 * Custom Error Decoder pour gérer les erreurs Feign
 */
public class CustomFeignErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 404:
                return new ResourceNotFoundException(
                        "Resource not found in Restaurant Service"
                );
            case 503:
                return new ServiceUnavailableException(
                        "Restaurant Service is currently unavailable"
                );
            default:
                return defaultErrorDecoder.decode(methodKey, response);
        }
    }
}