package org.personalproject.springbootcrud.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    private Long id;

    @NotBlank(message = "First name is required")
    private String fname;

    @NotBlank(message = "Last name is required")
    private String lname;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Contact is required")
    private String contact;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Email must have a valid domain")
    private String email;

    @Min(value = 0, message = "Age must be positive")
    private Integer age;

    public UserDto() {}

    public UserDto(Long id, String fName, String lName, String address, String contact, Integer age, String email) {
        this.id = id;
        this.fname = fName;
        this.lname = lName;
        this.address = address;
        this.contact = contact;
        this.age = age;
        this.email = email;
    }
}
