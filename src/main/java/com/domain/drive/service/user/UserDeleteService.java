package com.domain.drive.service.user;

import org.springframework.stereotype.Service;

import com.domain.drive.repository.user.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserDeleteService {
    private UserRepository userRepository;

    public void deleteUser(Integer userId) {
        userRepository.deleteById(userId);
    }
}
