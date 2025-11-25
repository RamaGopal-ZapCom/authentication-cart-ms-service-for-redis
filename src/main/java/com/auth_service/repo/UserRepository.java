package com.auth_service.repo;


import com.auth_service.schema.AppUser;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

/**
 * Created by Rama Gopal
 * Project Name - authentication-cart-ms-service-for-redis
 */
public interface UserRepository extends MongoRepository<AppUser, String> {
    Optional<AppUser> findByUsername(String username);
    boolean existsByUsername(String username);
}
