package com.domain.drive.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.domain.drive.entity.user.UserAddressEntity;

@Repository // Đánh dấu một class là tầng truy xuất dữ liệu (Data Access Object - DAO)
public interface UserAddressRepository extends JpaRepository<UserAddressEntity, Integer> {

}
