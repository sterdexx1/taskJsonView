package com.project.taskJsonView;

import com.project.taskJsonView.entity.User;
import com.project.taskJsonView.exception.UserNotFoundException;
import com.project.taskJsonView.repository.UserRepository;
import com.project.taskJsonView.service.UserService;
import com.project.taskJsonView.service.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService = new UserServiceImpl();

    @BeforeEach
    public void setUp() {

    }

    @Test
    public void testFindExistUserById() {
        User user = new User(1, "Ivan", "Ivanov", "iv-ivanov@mail.ru", null);
        when(userRepository.findUserById(1)).thenReturn(Optional.of(user));

        User result = userService.getUserById(1).get();
        assertEquals("Ivan", result.getName());
    }

    @Test
    public void testFindNonExistingUserById(){
        when(userRepository.findUserById(1)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getUserById(1));
        verify(userRepository, times(1)).findUserById(1);
    }

    @Test
    public void testSaveUser() {
        User user = new User(1, "Ivan", "Ivanov", "iv-ivanov@mail.ru", null);
        userService.addNewUser(user);

        verify(userRepository, times(1)).save(user);
    }

    @Test
    public void testDeleteExistUser() {
        when(userRepository.existsById(1)).thenReturn(true);

        userService.deleteUserById(1);
        verify(userRepository, times(1)).deleteById(1);
    }

    @Test
    public void testDeleteNonExistingUser(){
        when(userRepository.existsById(1)).thenReturn(false);

        assertThrows(UserNotFoundException.class, () -> userService.deleteUserById(1));
        verify(userRepository, never()).deleteById(1);
    }

    @Test
    public void testUpdateExistUser(){
        when(userRepository.existsById(1)).thenReturn(true);

        User newUser = new User(1, "Oleg", "Ivanov", "ivanov@mail.ru", null);

        userService.updateUser(newUser);
        verify(userRepository, times(1)).save(newUser);
    }

    @Test
    public void testUpdateNonExistingUser(){
        when(userRepository.existsById(1)).thenReturn(false);
        assertThrows(UserNotFoundException.class, () ->
                userService.updateUser(new User(1, "Oleg", "Ivanov",
                        "ivanov@mail.ru", null)));
        verify(userRepository, never()).save(any(User.class));
    }

}


