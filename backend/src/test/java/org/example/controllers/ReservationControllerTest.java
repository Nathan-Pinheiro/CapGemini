package org.example.controllers;

import org.example.entities.*;
import org.example.exceptions.UnexistingObjectException;
import org.example.services.ReservationService;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BoxController.class)
class ReservationControllerTest
{
    public static final String RESERVATION_JSON = """
        {
          "id": (1, 1),
          "quantity": 5,
          "User": { 
             "surName" : Donpont,
             "firstName" : Kevin,
             "mail" : exemple@gmail.com,
             "username" : toto
             }
          "Box" : {
             "name" : test,
             "quantity" : 3,
             "description" : test,
             "coordinate" : {
                 "x": 10.5,
            "y": 7.2
            }
        }
        """;

    public static final String WRONG_JSON_RESERVATION = """
        { "id": "(1, 0)", "quantity": 1 }
        """;

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReservationService reservationService;

    private Reservation reservation;

    @BeforeEach
    void setUp()
    {
        reservation = new Reservation(
                 new ReservationId( 1, 1),
                5,
                 new User( 1, "Donpont", "Kevin", "exemple@gmail.com", "password", "toto"),
                 new Box( 1, "test", 3, "un test", new Coordinate(0, "10.5", "7.2") )
        );
    }

    @Test
    void testAddStudentSuccess() throws Exception
    {
        Mockito.doNothing().when(reservationService).addReservation(any(Reservation.class));

        mockMvc.perform(
                        post("/reservation/add")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(RESERVATION_JSON)
                )
                .andExpect(status().isCreated())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Reservation (1, 1) was added successfully.")));
    }

    @Test
    void testAddStudentFailure() throws Exception
    {
        Mockito.doThrow(new RuntimeException("DB error")).when(reservationService).addReservation(any(Reservation.class));

        mockMvc.perform(
                        post("/reservation/add")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(WRONG_JSON_RESERVATION)
                )
                .andExpect(status().isInternalServerError())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Error while adding reservation")));
    }

    @Test
    void testDeleteStudentSuccess() throws Exception
    {
        Mockito.doNothing().when(reservationService).deleteReservation( 1, 1);

        mockMvc.perform(
                        delete("/reservation/delete/1")
                )
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Reservation with id 1 was deleted successfully.")));
    }

    @Test
    void testDeleteStudentNotFound() throws Exception
    {
        Mockito.doThrow(new UnexistingObjectException("Student not found")).when(reservationService).deleteReservation(anyInt(), anyInt());

        mockMvc.perform(
                        delete("/reservation/delete/99")
                )
                .andExpect(status().isNotFound())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Student not found")));
    }

    @Test
    void testGetAllBoxes() throws Exception
    {
        List<Reservation> reservations = List.of(reservation);
        Mockito.when(reservationService.listAll()).thenReturn(reservations);

        mockMvc.perform(
                        get("/reservation/all")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Test Reservation"))
                .andExpect(jsonPath("$[0].quantity").value(3));
    }
}
