package com.domain.drive.service.user;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import com.domain.drive.repository.user.UserRepository;

import lombok.AllArgsConstructor;

@Service // Đánh dấu một lớp chứa business logic
@AllArgsConstructor
public class UserConnectService {
    private static final Logger logger = LoggerFactory.getLogger(UserConnectService.class);

    private UserRepository userRepository;

    // Phương thức kiếm tra kết nối đến database
    public boolean testConnection() {
        try {
            userRepository.count();
            return true;
        } catch (Exception e) {
            logger.error("Lỗi kết nối database: ", e); // Ghi lỗi vào log
            return false;
        }
    }
}
