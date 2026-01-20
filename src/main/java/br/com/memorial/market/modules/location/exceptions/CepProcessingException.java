package br.com.memorial.market.modules.location.exceptions;

public class CepProcessingException extends RuntimeException {
    public CepProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
