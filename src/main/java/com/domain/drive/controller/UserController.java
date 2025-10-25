package com.domain.drive.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.domain.drive.entity.user.UserEntity;
import com.domain.drive.service.user.UserConnectService;
import com.domain.drive.service.user.UserCreateService;
import com.domain.drive.service.user.UserDeleteService;
import com.domain.drive.service.user.UserReadService;
import com.domain.drive.service.user.UserUpdateService;

import lombok.AllArgsConstructor;

// @RestController là sự kết hợp giữa @Controller và @ResponseBody
@RestController
// @RequestMapping khai báo đường dẫn URL
@RequestMapping("/api/users")
@AllArgsConstructor // Tự động tạo constructor với tất cả tham số trong class
public class UserController {
    private UserConnectService userConnectService;
    private UserCreateService userCreateService;
    private UserReadService userReadService;
    private UserUpdateService userUpdateService;
    private UserDeleteService userDeleteService;

    /**
     * Phương thức gọi service kiểm tra kết nối database
     * 
     * @GetMapping: Khai báo đường dẫn URL xử lý request gửi với phương thức GET
     */
    @GetMapping("/test-db")
    public String testDatabaseConnection() {
        if (userConnectService.testConnection()) {
            return "Kết nối đến database thành công!";
        } else {
            return "Kết nối đến database thất bại!";
        }
    }

    /**
     * Phươg thức truyền dữ liệu cho service sau đó trả thông báo cho client
     * 
     * @PostMapping: Đánh dấu phương thức nhận request POST gửi đến @RequestMapping
     * @RequestBody: Dữ liệu JSON gửi từ client ánh xạ vào UserEntity
     * @createUserEntity: Nhận entity từ service
     * @ResponseEntity.status.body: Trả về mã 201 và body json postUser từ service
     *                              cho client
     */
    @PostMapping
    public ResponseEntity<UserEntity> createUser(@RequestBody UserEntity userEntity) {
        UserEntity postUser = userCreateService.createUser(userEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(postUser);
    }

    @GetMapping
    public ResponseEntity<List<UserEntity>> readUser() {
        List<UserEntity> getAllUser = userReadService.readAllUser();
        return ResponseEntity.ok(getAllUser);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserEntity> readUserById(@PathVariable Integer userId) {
        UserEntity getUserById = userReadService.readUserById(userId);
        return ResponseEntity.ok(getUserById);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserEntity> updateUser(@PathVariable Integer userId, @RequestBody UserEntity userEntity) {
        UserEntity putUser = userUpdateService.updateUser(userId, userEntity);
        return ResponseEntity.ok(putUser);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer userId) {
        userDeleteService.deleteUser(userId);
        return ResponseEntity.ok("Đã xoá thành công");
    }
}
