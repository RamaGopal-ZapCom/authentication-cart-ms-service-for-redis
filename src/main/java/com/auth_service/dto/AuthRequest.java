package com.auth_service.dto;

import lombok.Data;

/**
 * Created by Rama Gopal
 * Project Name - authentication-cart-ms-service-for-redis
 */
@Data
public class AuthRequest {
    private String username;
    private String password;

}
