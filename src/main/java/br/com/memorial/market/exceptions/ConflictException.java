package br.com.memorial.market.exceptions;

public class ConflictException extends RuntimeException {

    public ConflictException(String entity, String data, String additionalDetails) {
        super(String.format("%s %s já existe.\n%s", entity, data, additionalDetails));
    }

}
