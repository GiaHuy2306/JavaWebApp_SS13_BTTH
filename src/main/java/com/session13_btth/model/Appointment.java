package com.session13_btth.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên bệnh nhân không được để trống")
    @Size(min = 5, message = "Tên bệnh nhân phải từ 5 ký tự trở lên")
    private String patientName;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^[0-9]{10}$", message = "Số điện thoại phải đúng 10 số")
    private String phoneNumber;

    @NotNull(message = "Thời gian khám không được để trống")
    @Future(message = "Thời gian khám bệnh phải ở trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime appointmentTime;

    @NotBlank(message = "Lý do khám không được để trống")
    private String reason;

    private int status = 0;
}
