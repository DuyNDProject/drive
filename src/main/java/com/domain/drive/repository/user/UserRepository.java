package com.domain.drive.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.domain.drive.entity.user.UserEntity;

@Repository // Đánh dấu một class là tầng truy xuất dữ liệu (Data Access Object - DAO)
public interface UserRepository extends JpaRepository<UserEntity, Integer> {

}
