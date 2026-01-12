package com.project.taskJsonView;

import com.project.taskJsonView.entity.User;
import com.project.taskJsonView.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    public void testAddNewUser() throws Exception {
        String jsonContent = """
                {
                    "id": 1,
                    "name": "Ivan",
                    "surname": "Ivanov",
                    "email": "iv-ivanov@mail.ru"
                }
                """;
        doNothing().when(userService).addNewUser(any(User.class));

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonContent))
                .andExpect(status().isOk())
                .andExpect(content().string("User with id 1 is added"));
    }

    @Test
    public void testGetAllUsers() throws Exception {
        List<User> users = Arrays.asList(
                new User(1, "Ivan", "Ivanov", "iv-ivanov@mail.ru", null),
                new User(2, "Gleb", "Glebov", "gl-glebov@mail.ru", null)
        );
        when(userService.getAllUsers()).thenReturn(users);

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Ivan"))
                .andExpect(jsonPath("$[0].surname").value("Ivanov"))
                .andExpect(jsonPath("$[0].email").value("iv-ivanov@mail.ru"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("Gleb"))
                .andExpect(jsonPath("$[1].surname").value("Glebov"))
                .andExpect(jsonPath("$[1].email").value("gl-glebov@mail.ru"));
    }

    @Test
    public void testGetUserById() throws Exception {
        User user = new User(1, "Ivan", "Ivanov", "iv-ivanov@mail.ru", null);
        when(userService.getUserById(1)).thenReturn(Optional.of(user));

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Ivan"))
                .andExpect(jsonPath("$.surname").value("Ivanov"))
                .andExpect(jsonPath("$.email").value("iv-ivanov@mail.ru"));
    }

    @Test
    public void testUpdateUser() throws Exception {
        String jsonContent = """
                {
                    "id": 1,
                    "name": "Ivan",
                    "surname": "Ivanov",
                    "email": "iv-ivanov@mail.ru"
                }
                """;
        doNothing().when(userService).addNewUser(any(User.class));

        mockMvc.perform(put("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonContent))
                .andExpect(status().isOk())
                .andExpect(content().string("User with id 1 is updated"));
    }

    @Test
    public void testDeleteUser() throws Exception {
        doNothing().when(userService).deleteUserById(any(Integer.class));

        mockMvc.perform(delete("/users/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("User with id 1 is deleted"));
    }
}
