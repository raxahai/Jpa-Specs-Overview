package org.example.service;

import jakarta.persistence.EntityManager;
import org.example.entity.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private EntityManager em;

    @InjectMocks
    private UserService userService;

    @Test
    public void test_whenAnnotation_onCreateThanFail_throwsException() {
        User mockUser = new User("test@gmail.com", "Test", "Test_City");
        assertThrows(IllegalStateException.class, () -> userService.createThanFail(mockUser));
    }
}
