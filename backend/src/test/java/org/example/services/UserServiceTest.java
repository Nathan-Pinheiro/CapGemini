package org.example.services;


import org.example.entities.User;
import org.example.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

class UserServiceTest
{
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        user = new User(1, "Sarra", "Boukraa", "sarra.boukraa@gmail.com", "capgemini", "namasta");
    }

    @Test
    void testAddUser_ShouldSaveUser(){
        when(userRepository.save(any(User.class))).thenReturn(user);

        userService.addUser(user);

        verify(userRepository, times(1)).save(user);
    }

    @Test
    void testDeleteUserById_ShouldDeleteExistingUser() {
        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        userService.deleteUserById(1);

        verify(userRepository, times(1)).findById(1);
        verify(userRepository, times(1)).deleteById(1);
    }

    @Test
    void testDeleteUserById_ShouldDoNothingIfNotFound() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        userService.deleteUserById(99);

        verify(userRepository, times(1)).findById(99);
        verify(userRepository, never()).deleteById(anyInt());
    }

    @Test
    void testDeleteUserByUsername_ShouldDeleteExistingUser() {
        when(userRepository.findByUsername("namasta")).thenReturn(Optional.of(user));

        userService.deleteUserByUsername("namasta");

        verify(userRepository, times(1)).findByUsername("namasta");
        verify(userRepository, times(1)).delete(user);
    }

    @Test
    void testDeleteUserByUsername_ShouldDoNothingIfNotFound() {
        when(userRepository.findByUsername("lalaland")).thenReturn(Optional.empty());

        userService.deleteUserByUsername("lalaland");

        verify(userRepository, times(1)).findByUsername("lalaland");
        verify(userRepository, never()).delete(any());
    }

    @Test
    void testUpdateUser_ShouldUpdateExistingUser() {
        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        userService.updateUser(1, "projet", "namasta.capgemini@gmail.com", "capgemini");

        verify(userRepository, times(1)).findById(1);
        verify(userRepository, times(1)).save(user);
    }

    @Test
    void testUpdateUser_ShouldDoNothingIfNotFound() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        userService.updateUser(99, "notfound", "notfound@gmail.com", "no");

        verify(userRepository, times(1)).findById(99);
        verify(userRepository, never()).save(any());
    }

    @Test
    void testListAll_ShouldCallFindAll() {
        when(userRepository.findAll()).thenReturn(List.of(user));

        userService.listAll();

        verify(userRepository, times(1)).findAll();
    }
}
