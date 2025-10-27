package org.personalproject.springbootcrud.controller;

import jakarta.validation.Valid;
import org.personalproject.springbootcrud.UserMapper.UserMapper;
import org.personalproject.springbootcrud.dto.UserDto;
import org.personalproject.springbootcrud.entity.User;
import org.personalproject.springbootcrud.exception.ResourceNotFoundException;
import org.personalproject.springbootcrud.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @GetMapping
    public ResponseEntity<Page<UserDto>> getAllUsers(Pageable pageable) {
        Page<User> userPage = userService.getAllUsers(pageable);
        Page<UserDto> userDtoPage = userPage.map(userMapper::mapToDto);

        return ResponseEntity.ok(userDtoPage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(userMapper.mapToDto(user));
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserDto user) {
        User createdUser = userService.createUser(userMapper.mapToEntity(user));
        return ResponseEntity.ok(userMapper.mapToDto(createdUser));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody @Valid UserDto updateUser) {
        User updatedUser = userService.updateUser(id, userMapper.mapToEntity(updateUser));
        return ResponseEntity.ok(userMapper.mapToDto(updatedUser));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("Deleted user with id: "+ id);
    }

    @GetMapping("/user")
    public ResponseEntity<Page <UserDto>> getUsersByEmail(@Param("email") String email, Pageable pageable){
        Page<User> usersByEmail = userService.searchUsersByEmail(email, pageable);
        Page<UserDto> userDtoPage = usersByEmail.map(userMapper::mapToDto);
        return ResponseEntity.ok(userDtoPage);
    }

}
