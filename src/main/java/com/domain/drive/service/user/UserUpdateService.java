package com.domain.drive.service.user;

import org.springframework.stereotype.Service;

import com.domain.drive.entity.user.UserAddressEntity;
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

        // TODO: Sửa đoạn này
        // hasUser.setUser_addresses(userEntity.getUser_addresses());

        UserAddressEntity oldAddress = hasUser.getUser_addresses();
        UserAddressEntity newAddress = userEntity.getUser_addresses();

        oldAddress.setStreet(newAddress.getStreet());
        oldAddress.setCity(newAddress.getCity());
        oldAddress.setZipCode(newAddress.getZipCode());

        return userRepository.save(hasUser);
    }
}
