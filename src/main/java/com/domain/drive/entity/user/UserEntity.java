package com.domain.drive.entity.user;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Entity // Ánh xạ với một bảng trong database
@Table(name = "users") // Đặt tên bảng cụ thể
@Getter // Tự động tạo getter cho toàn bộ biến trong class
@Setter // Tự động tạo setter cho toàn bộ biến trong class
public class UserEntity {
    @Id // Đánh dấu là khoá chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự động tăng ID
    private int user_id;

    /**
     * @Column: Đánh dấu là cột
     * @nullable=false: Không cho phép null
     * @unique=true: Không cho phép trùng dữ liệu
     */

    @Column(nullable = false, unique = true)
    @NotBlank(message = "Username không được để trống")
    @Size(min = 3, message = "Username phải có ít nhất 3 ký tự")
    @Pattern(regexp = "\\S+", message = "Username không được chứa dấu cách")
    private String username;

    @Column(unique = true) // Đánh dấu là cột và không cho phép trùng dữ liệu
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @Column // Đánh dấu là cột
    private String firstName;

    @Column
    private String lastName;

    @Column
    @Min(value = 1, message = "Tuổi phải lớn hơn hoặc bằng 1")
    @Max(value = 100, message = "Tuổi phải nhỏ hơn hoặc bằng 100")
    private byte age;

    @Column(nullable = false)
    private boolean isActive;

    @Column(nullable = false)
    @NotBlank(message = "Password không được để trống")
    @Size(min = 6, message = "Password phải có ít nhất 6 ký tự")
    private String password;

    /**
     * Mối quan hệ 1-1 giữa User và UserAddress
     *
     * @OneToOne: Xác định quan hệ 1-1 giữa User và UserAddress.
     * 
     * @mappedBy = "users": user là tên field trong UserAddressEntity, UserEntity là
     *           phía inverse, không sở hữu khóa ngoại
     * 
     * @cascade=CascadeType.ALL: Tất cả các thao tác (persist, merge, remove,
     *                           refresh) thực hiện trên User cũng sẽ được tự động
     *                           áp dụng cho UserAddress. Điều này đảm bảo tính đồng
     *                           bộ giữa 2 entity.
     * 
     * @fetch=FetchType.LAZY: UserAddressEntity chỉ được load khi cần, không tự động
     *                        load cùng UserEntity.
     * 
     * @JsonManagedReference: Giữ lại trường user_addresses khi convert sang JSON.
     */

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private UserAddressEntity user_addresses;
}
