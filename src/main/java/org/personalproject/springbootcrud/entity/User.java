package org.personalproject.springbootcrud.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Setter
@Getter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fname;


    private String lname;

    @Column(unique = true, nullable = false)
    private String email;

    private Integer age;

    private String address;

    private String contact;

    public User() {}

    public User(Long id,
                String fname,
                String lname,
                String address,
                String contact,
                Integer age,
                String email) {
        this.fname = fname;
        this.lname = lname;
        this.address = address;
        this.contact = contact;
        this.age = age;
        this.email = email;
    }

}
