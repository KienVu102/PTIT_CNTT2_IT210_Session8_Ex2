package org.example.session8_ex2.dto;

import jakarta.validation.constraints.*;

public class EmployeeDto {
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @Min(value = 18, message = "Nhân viên phải từ 18 tuổi trở lên")
    @Max(value = 60, message = "Nhân viên không được quá 60 tuổi")
    private int age;

    public EmployeeDto() {}
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}