package org.example.controllers;

import org.example.entities.Box;
import org.example.entities.Coordinate;
import org.example.exceptions.UnexistingObjectException;
import org.example.services.BoxService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BoxController.class)
class BoxControllerTest
{
    public static final String BOX_JSON = """
        {
          "name": "Test Box",
          "quantity": 3,
          "description": "Some description",
          "coordinate": {
            "x": 10.5,
            "y": 7.2
          }
        }
        """;

    public static final String WRONG_JSON_BOX = """
        { "name": "Fail Box", "quantity": 1 }
        """;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BoxService boxService;

    private Box box;

    @BeforeEach
    void setUp()
    {
        box = new Box(
            "Test Box",
            3,
            "Some description",
            new Coordinate("10.5", "7.2")
        );
    }

    @Test
    void testAddBoxSuccess() throws Exception
    {
        Mockito.doNothing().when(boxService).addStudent(any(Box.class));

        mockMvc.perform(
            post("/box/add")
            .contentType(MediaType.APPLICATION_JSON)
            .content(BOX_JSON)
        )
        .andExpect(status().isCreated())
        .andExpect(content().string(org.hamcrest.Matchers.containsString("Box 'Test Box' was added successfully.")));
    }

    @Test
    void testAddBoxFailure() throws Exception
    {
        Mockito.doThrow(new RuntimeException("DB error")).when(boxService).addStudent(any(Box.class));

        mockMvc.perform(
            post("/box/add")
            .contentType(MediaType.APPLICATION_JSON)
            .content(WRONG_JSON_BOX)
        )
        .andExpect(status().isInternalServerError())
        .andExpect(content().string(org.hamcrest.Matchers.containsString("Error while adding box")));
    }

    @Test
    void testDeleteBoxSuccess() throws Exception
    {
        Mockito.doNothing().when(boxService).deleteStudent(1L);

        mockMvc.perform(
            delete("/box/delete/1")
        )
        .andExpect(status().isOk())
        .andExpect(content().string(org.hamcrest.Matchers.containsString("Box with id 1 was deleted successfully.")));
    }

    @Test
    void testDeleteBoxNotFound() throws Exception
    {
        Mockito.doThrow(new UnexistingObjectException("Box not found")).when(boxService).deleteStudent(anyLong());

        mockMvc.perform(
            delete("/box/delete/99")
        )
        .andExpect(status().isNotFound())
        .andExpect(content().string(org.hamcrest.Matchers.containsString("Box not found")));
    }

    @Test
    void testGetAllBoxes() throws Exception
    {
        List<Box> boxes = List.of(box);
        Mockito.when(boxService.listAll()).thenReturn(boxes);

        mockMvc.perform(
            get("/box/all")
        )
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].name").value("Test Box"))
        .andExpect(jsonPath("$[0].quantity").value(3));
    }
}
