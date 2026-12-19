package com.order_managemnt_system.user_service.dto;

public record UserResponse(
        Long id,
        String name,
        String email,
        String phone
){
}
