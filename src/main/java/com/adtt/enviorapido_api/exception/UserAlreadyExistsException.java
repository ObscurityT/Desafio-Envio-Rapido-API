package com.adtt.enviorapido_api.exception;

public class UserAlreadyExistsException extends RuntimeException{

    public UserAlreadyExistsException(String username) {
        super("Usuário '" + username + "' já existe.");
    }
}
