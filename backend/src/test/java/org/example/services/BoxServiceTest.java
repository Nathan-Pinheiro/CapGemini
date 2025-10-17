package org.example.services;

import org.example.entities.Box;
import org.example.entities.Coordinate;
import org.example.exceptions.UnexistingObjectException;
import org.example.repositories.BoxRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BoxServiceTest
{
    @Mock
    private BoxRepository boxRepository;

    @InjectMocks
    private BoxService boxService;

    private Box box;

    @BeforeEach
    void setUp()
    {
        MockitoAnnotations.openMocks(this);
        box = new Box("Test Box", 3, "Description", new Coordinate("10.5", "7.2"));
    }

    @Test
    void testAddStudent_ShouldSaveBox()
    {
        when(boxRepository.save(any(Box.class))).thenReturn(box);

        boxService.addStudent(box);

        verify(boxRepository, times(1)).save(box);
    }

    @Test
    void testDeleteStudent_ShouldDeleteExistingBox() throws UnexistingObjectException
    {
        when(boxRepository.findById(1L)).thenReturn(Optional.of(box));

        boxService.deleteStudent(1L);

        verify(boxRepository, times(1)).findById(1L);
        verify(boxRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteStudent_ShouldThrowIfBoxNotFound()
    {
        when(boxRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UnexistingObjectException.class, () -> boxService.deleteStudent(99L));

        verify(boxRepository, times(1)).findById(99L);
        verify(boxRepository, never()).deleteById(anyLong());
    }

    @Test
    void testModify_ShouldUpdateAndSaveBox() throws UnexistingObjectException
    {
        Coordinate newCoordinate = new Coordinate("20.0", "30.0");
        when(boxRepository.findById(1L)).thenReturn(Optional.of(box));

        boxService.modify(1L, box, newCoordinate);

        verify(boxRepository, times(1)).findById(1L);
        verify(boxRepository, times(1)).save(box);
        assertEquals(newCoordinate, box.getCoordinate());
    }

    @Test
    void testModify_ShouldThrowIfBoxNotFound()
    {
        when(boxRepository.findById(42L)).thenReturn(Optional.empty());

        assertThrows(UnexistingObjectException.class, () ->
                boxService.modify(42L, box, new Coordinate("1", "2"))
        );

        verify(boxRepository, never()).save(any());
    }

    @Test
    void testListAll_ShouldReturnAllBoxes()
    {
        when(boxRepository.findAll()).thenReturn(List.of(box));

        List<Box> result = boxService.listAll();

        assertEquals(1, result.size());
        assertEquals("Test Box", result.get(0).getName());
        verify(boxRepository, times(1)).findAll();
    }
}
