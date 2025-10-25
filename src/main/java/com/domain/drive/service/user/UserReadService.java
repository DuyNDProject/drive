package com.domain.drive.service.user;

import java.util.List;

import org.springframework.stereotype.Service;

import com.domain.drive.entity.user.UserEntity;
import com.domain.drive.repository.user.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserReadService {
    private UserRepository userRepository;

    public List<UserEntity> readAllUser() {
        return userRepository.findAll();
    }

    public UserEntity readUserById(Integer userId) {
        return userRepository.findById(userId).orElse(null);
    }
}
