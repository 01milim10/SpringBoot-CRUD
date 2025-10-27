package org.personalproject.springbootcrud.service;

import jakarta.validation.constraints.NotNull;
import org.personalproject.springbootcrud.dto.UserDto;
import org.personalproject.springbootcrud.entity.User;
import org.personalproject.springbootcrud.exception.ResourceNotFoundException;
import org.personalproject.springbootcrud.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.module.ResolutionException;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    @Transactional
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Transactional
    public User updateUser(Long id, @NotNull User updateUser) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id: " + id));

        if (updateUser.getLname() != null) existingUser.setLname(updateUser.getLname());
        if (updateUser.getFname() != null) existingUser.setFname(updateUser.getFname());
        if (updateUser.getAge() != null) existingUser.setAge(updateUser.getAge());
        if (updateUser.getEmail() != null) existingUser.setEmail(updateUser.getEmail());
        if (updateUser.getAddress() != null) existingUser.setAddress(updateUser.getAddress());
        if (updateUser.getContact() != null) existingUser.setContact(updateUser.getContact());

        return userRepository.save(existingUser);
    }

    @Transactional
    public void deleteUser(Long id) {
        if(!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<User> searchUsersByEmail(String email, Pageable pageable) {
        return userRepository.searchUsersByEmail(email, pageable);
    }
}
