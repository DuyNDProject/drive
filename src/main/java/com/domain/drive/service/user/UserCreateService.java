package com.domain.drive.service.user;

import org.springframework.stereotype.Service;

import com.domain.drive.entity.user.UserEntity;
import com.domain.drive.repository.user.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserCreateService {
    private UserRepository userRepository;

    public UserEntity createUser(UserEntity userEntity) {
        return userRepository.save(userEntity);
    }
}
