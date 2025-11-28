package org.example.controllers;

import org.example.entities.User;
import org.example.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    public static final String USER_JSON = """
        {
          "surName": "Sarra",
          "firstName": "Boukraa",
          "mail": "sarra.boukraa@gmail.com",
          "username": "namasta",
          "password": "capgemini"
        }
        """;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User(1, "Sarra", "Boukraa", "sarra.boukraa@gmail.com", "capgemini", "namasta");
    }


    @Test
    void testAddUser_ShouldReturnSuccessMessage() throws Exception {
        when(userService.addUser(any(User.class))).thenReturn(true);

        mockMvc.perform(post("/api/users/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(USER_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("Utilisateur ajouté avec succès !"));

        verify(userService, times(1)).addUser(any(User.class));
    }


    @Test
    void testDeleteUserByIdSuccess() throws Exception {
        Mockito.when(userService.deleteUserById(1)).thenReturn(true);

        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Utilisateur supprimé avec succès"));
    }

    @Test
    void testDeleteUserByUsernameSuccess() throws Exception {
        Mockito.when(userService.deleteUserByUsername("namasta")).thenReturn(true);

        mockMvc.perform(delete("/api/users/username/namasta"))
                .andExpect(status().isOk())
                .andExpect(content().string("Utilisateur supprimé avec succès"));
    }

    @Test
    void testUpdateUserSuccess() throws Exception {
        Mockito.when(userService.updateUser(1, "newName", "new@mail.com", "newPass")).thenReturn(true);

        mockMvc.perform(put("/api/users/1")
                        .param("username", "newName")
                        .param("mail", "new@mail.com")
                        .param("password", "newPass"))
                .andExpect(status().isOk())
                .andExpect(content().string("Utilisateur mis à jour avec succès"));
    }

    @Test
    void testListAllUsers() throws Exception {
        List<User> users = List.of(user);
        Mockito.when(userService.listAll()).thenReturn(users);

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value("namasta"))
                .andExpect(jsonPath("$[0].mail").value("sarra.boukraa@gmail.com"));
    }


}