package com.auth_service.service;


import com.auth_service.dto.AuthRequest;
import com.auth_service.dto.ChangePasswordRequest;
import com.auth_service.dto.ExpiredPasswordResetRequest;
import com.auth_service.dto.ResetPasswordRequest;

/**
 * Created by Rama Gopal
 * Project Name - authentication-cart-ms-service-for-redis
 */
public interface AuthService {
    String register(AuthRequest request);
    String login(AuthRequest request);
    String logout(String authHeader);
    String refreshToken(String authHeader);
    String changePassword(ChangePasswordRequest request);
    String resetPassword(ResetPasswordRequest request);
    String getCurrentUser(String authHeader);

    String resetExpiredPassword(ExpiredPasswordResetRequest request);
}
