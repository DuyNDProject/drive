package com.domain.drive.entity.user;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user_addresses")
@Getter
@Setter
public class UserAddressEntity {
    @Id
    private int user_id;

    @Column
    private String street;

    @Column
    private String city;

    @Column
    private String zipCode;

    /**
     * Mối quan hệ 1-1 với entity User, sử dụng khóa chính chung
     *
     * @OneToOne: Xác định quan hệ 1-1 giữa UserAddress và User.
     * 
     * @MapsId: UserAddressEntity sử dụng cùng khoá chính với UserEntity.
     * 
     * @JoinColumn (name = "user_id"): Ánh xạ cột user_id trong bảng user_addresses
     *             là khóa ngoại liên kết đến bảng users.
     * 
     * @JsonBackReference: Bỏ qua user để tránh vòng lặp khi serialize sang JSON
     */

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private UserEntity user;
}
