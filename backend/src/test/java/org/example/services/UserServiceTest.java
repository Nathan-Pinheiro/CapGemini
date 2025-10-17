package org.example.services;


import org.example.entities.User;
import org.example.exceptions.UnexistingObjectException;
import org.example.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest
{
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp()
    {
        MockitoAnnotations.openMocks(this);
        user = new User(1L, "Sarra", "Boukraa", "sarra.boukraa@gmail.com", "yeehaw", "chikakoule");
    }

    @Test
    void testAddStudent_ShouldSaveUser()
    {
        when(userRepository.save(any(User.class))).thenReturn(user);

          userRepository.addUser(User user);

        verify(userRepository, times(1)).save(user);
    }

    @Test
    void testDeleteStudent_ShouldDelete() throws UnexistingObjectException
    {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        userService.deleteUser(1L);

        verify(userRepository, times(1)).findById(1L);
        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void testModifyMail_ShouldThrowIfBoxNotFound()
    {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UnexistingObjectException.class, () ->
                userService.modifyUserMail(1L, user, "nathan.pinhiero@gmail.com")
        );

        verify(userRepository, never()).save(any());
    }

    @Test
    void testModifyPassword_ShouldThrowIfBoxNotFound()
    {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UnexistingObjectException.class, () ->
                userService.modifyUserPassword(1L, user, "lalala")
        );

        verify(userRepository, never()).save(any());
    }

    @Test
    void testModifyUserName_ShouldThrowIfBoxNotFound()
    {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UnexistingObjectException.class, () ->
                userService.modifyUserPassword(1L, user, "chikaMarrante")
        );

        verify(userRepository, never()).save(any());
    }


    @Test
    void testListAll_ShouldReturnAllUsers()
    {
        when(userRepository.findAll()).thenReturn(List.of(user));

        List<User> result = userService.listAll();

        assertEquals(1, result.size());
        assertEquals("Test Box", result.get(0).getUsername());
        verify(userRepository, times(1)).findAll();
    }
}
