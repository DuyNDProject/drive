package com.domain.drive.service.user;

import org.springframework.stereotype.Service;

import com.domain.drive.entity.user.UserEntity;
import com.domain.drive.repository.user.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserUpdateService {
    private UserRepository userRepository;

    public UserEntity updateUser(Integer userId, UserEntity userEntity) {
        UserEntity hasUser = userRepository.findById(userId).orElse(null);

        hasUser.setEmail(userEntity.getEmail());
        hasUser.setFirstName(userEntity.getFirstName());
        hasUser.setLastName(userEntity.getLastName());
        hasUser.setAge(userEntity.getAge());
        hasUser.setPassword(userEntity.getPassword());

        hasUser.getUser_addresses().setStreet(userEntity.getUser_addresses().getStreet());
        hasUser.getUser_addresses().setCity(userEntity.getUser_addresses().getCity());
        hasUser.getUser_addresses().setZipCode(userEntity.getUser_addresses().getZipCode());

        return userRepository.save(hasUser);
    }
}
