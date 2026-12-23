package com.arlindolazaro.newsmanagement.services;

import com.arlindolazaro.newsmanagement.domain.auth.RegisterRequest;
import com.arlindolazaro.newsmanagement.domain.auth.User;
import com.arlindolazaro.newsmanagement.domain.auth.UserRole;
import com.arlindolazaro.newsmanagement.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTests {
    @Mock
    private UserRepository userRepository;

    private BCryptPasswordEncoder passwordEncoder;
    private UserService userService;

    @BeforeEach
    void setUp() {
        passwordEncoder = new BCryptPasswordEncoder();
        userService = new UserService(userRepository, passwordEncoder);
    }

    @Test
    void registerUserAlwaysAssignsReaderAndHashesPassword() {
        RegisterRequest request = new RegisterRequest(
                "writer-request", UserRole.WRITER, "writer@example.com", "password123");
        when(userRepository.existsByEmail(request.email())).thenReturn(false);
        when(userRepository.existsByUsername(request.username())).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User saved = userService.registerUser(request);

        assertEquals(UserRole.READER, saved.getRole());
        assertNotEquals(request.password(), saved.getPassword());
        assertTrue(passwordEncoder.matches(request.password(), saved.getPassword()));
        verify(userRepository).save(any(User.class));
    }

    @Test
    void registerUserRejectsAnEmailAlreadyInUse() {
        RegisterRequest request = new RegisterRequest(
                "reader", UserRole.READER, "reader@example.com", "password123");
        when(userRepository.existsByEmail(request.email())).thenReturn(true);

        org.junit.jupiter.api.Assertions.assertThrows(
                RuntimeException.class, () -> userService.registerUser(request));
        verify(userRepository, never()).save(any(User.class));
        verify(userRepository, never()).existsByUsername(request.username());
    }
}
