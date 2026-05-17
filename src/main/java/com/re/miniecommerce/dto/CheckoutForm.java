package com.re.miniecommerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CheckoutForm {
    @NotBlank(message = "Vui lòng nhập họ tên")
    private String customerName;

    @NotBlank(message = "Vui lòng nhập email")
    @Email(message = "Email không hợp lệ")
    private String customerEmail;

    @NotBlank(message = "Vui lòng nhập số điện thoại")
    @Pattern(regexp = "^[0-9]{9,15}$", message = "Số điện thoại phải có 9-15 chữ số")
    private String customerPhone;

    @NotBlank(message = "Vui lòng nhập địa chỉ nhận hàng")
    private String shippingAddress;

    private String note;
}

