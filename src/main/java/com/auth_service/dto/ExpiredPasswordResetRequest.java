package com.auth_service.dto;

/**
 * Created by Rama Gopal
 * Project Name - authentication-cart-ms-service-for-redis
 */

public record ExpiredPasswordResetRequest(String email, String oldPassword, String newPassword) {

}

