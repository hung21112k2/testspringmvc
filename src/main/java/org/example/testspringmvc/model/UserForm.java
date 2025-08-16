package org.example.testspringmvc.model;

import jakarta.validation.constraints.*;

public class UserForm {
    @NotBlank(message = "Tên không được để trống")
    @Size(max = 50, message = "Tên tối đa 50 ký tự")
    private String name;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    @NotNull(message = "Tuổi không được để trống")
    @Min(value = 1, message = "Tuổi tối thiểu là 1")
    @Max(value = 120, message = "Tuổi tối đa là 120")
    private Integer age;

    @Size(max = 200, message = "Ghi chú tối đa 200 ký tự")
    private String note;

    // getters/setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
