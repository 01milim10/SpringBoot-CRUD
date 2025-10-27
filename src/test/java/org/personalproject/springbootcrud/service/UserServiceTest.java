package org.personalproject.springbootcrud.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.personalproject.springbootcrud.entity.User;
import org.personalproject.springbootcrud.repository.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void getUserById_WhenUserExists_ReturnUser() {
     User user = new User();
     user.setId(4L);
     user.setFname("Asmit");

     Mockito.when(userRepository.findById(4L)).thenReturn(Optional.of(user));

     User result = userService.getUserById(4L);
     assertEquals("Asmit", result.getFname());
     Mockito.verify(userRepository).findById(4L);
    }

}
