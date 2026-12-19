package com.order_managemnt_system.user_service.repository;

import com.order_managemnt_system.user_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>
{
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email,Long id);
}
