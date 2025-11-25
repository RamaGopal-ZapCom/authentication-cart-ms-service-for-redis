package com.auth_service.dto;

/**
 * Created by Rama Gopal
 * Project Name - authentication-cart-ms-service-for-redis
 */
public record ChangePasswordRequest(String oldPassword, String newPassword) {
}
