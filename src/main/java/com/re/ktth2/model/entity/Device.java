package com.re.ktth2.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "devices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 5, max = 150, message = "Tên thiết bị phải từ 5 đến 150 ký tự")
    private String deviceName;

    @NotBlank(message = "Mã model không được để trống")
    @Column(nullable = false)
    private String modelCode;

    @NotNull(message = "Giá không được để trống")
    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    @PastOrPresent(message = "Ngày sản xuất không được là ngày trong tương lai")
    private LocalDate manufactureDate;

    @Column(length = 500)
    private String productImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    @Column(nullable = false)
    private Boolean isAvailable;
}
