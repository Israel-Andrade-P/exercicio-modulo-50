package com.module_50.demo.util;

import com.module_50.demo.model.UserEntity;

public class UserUtils {

    public static UserEntity toEntity(String email, String password) {
        return UserEntity.builder()
                .email(email)
                .password(password)
                .build();
    }
}
