package org.example.services;

import org.example.entities.Box;
import org.example.entities.Coordinate;
import org.example.exceptions.UnexistingObjectException;
import org.example.repositories.BoxRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
        box = new Box(0, "Test Box", 3, "Description", new Coordinate(0, "10.5", "7.2"));
    }

    @Test
    void testAddStudent_ShouldSaveBox()
    {
        when(boxRepository.save(any(Box.class))).thenReturn(box);

        boxService.addBox(box);

        verify(boxRepository, times(1)).save(box);
    }

    @Test
    void testDeleteStudent_ShouldDeleteExistingBox() throws UnexistingObjectException
    {
        when(boxRepository.findById(1)).thenReturn(Optional.of(box));

        boxService.deleteBox(1);

        verify(boxRepository, times(1)).findById(1);
        verify(boxRepository, times(1)).deleteById(1);
    }

    @Test
    void testDeleteStudent_ShouldThrowIfBoxNotFound()
    {
        when(boxRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(UnexistingObjectException.class, () -> boxService.deleteBox(99));

        verify(boxRepository, times(1)).findById(99);
        verify(boxRepository, never()).deleteById(anyInt());
    }

    @Test
    void testModify_ShouldUpdateAndSaveBox() throws UnexistingObjectException
    {
        Coordinate newCoordinate = new Coordinate(1, "20.0", "30.0");
        box.setCoordinate(newCoordinate);

        when(boxRepository.findById(1)).thenReturn(Optional.of(box));

        boxService.modifyBox(1, box);

        verify(boxRepository, times(1)).findById(1);
        verify(boxRepository, times(1)).save(box);
        assertEquals(newCoordinate, box.getCoordinate());
    }

    @Test
    void testModify_ShouldThrowIfBoxNotFound()
    {
        box.setCoordinate(new Coordinate(1, "1", "2"));

        when(boxRepository.findById(42)).thenReturn(Optional.empty());

        assertThrows(UnexistingObjectException.class, () ->
                boxService.modifyBox(42, box)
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
