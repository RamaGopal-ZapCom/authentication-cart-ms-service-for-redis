package com.auth_service.exception;

/**
 * Created by Rama Gopal
 * Project Name - authentication-cart-ms-service-for-redis
 */
public class CustomAuthenticationException extends RuntimeException {
    public CustomAuthenticationException(String message) {
        super(message);
    }
}
