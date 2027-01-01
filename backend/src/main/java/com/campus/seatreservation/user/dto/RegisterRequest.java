package com.campus.seatreservation.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "学号不能为空")
        @Pattern(regexp = "^[A-Za-z0-9]{4,20}$", message = "学号需为4-20位字母或者数字")
        String studentNo,

        @NotBlank(message = "姓名不能为空")
        @Size(min = 2, max = 50)
        String name,

        @NotBlank(message = "邮箱不能为空")
        @Email(message = "邮箱格式不能为空")
        @Size(max = 100, message = "邮箱长度不能超过100")
        String email,

        @NotBlank(message = "密码不能为空")
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{8,64}$",
                 message = "至少8个字符，至少1个大写字母，1个小写字母和1个数字")
        String password
) {

}
