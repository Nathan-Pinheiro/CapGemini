package org.example.controllers;

import org.example.entities.Box;
import org.example.entities.Reservation;
import org.example.entities.ReservationId;
import org.example.entities.User;
import org.example.exceptions.UnexistingObjectException;
import org.example.services.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation")
@CrossOrigin(origins = "http://localhost:4200")
public class ReservationController
{
    private final ReservationService reservationService;

    public ReservationController(ReservationService boxService)
    {
        this.reservationService = boxService;
    }

    /**
     * Adds a new {@link Reservation} to the database.
     *
     * <p>Example JSON request body:</p>
     * <pre>
     * {
     *   "reservation": "10",
     *   "userId": "1",
     *   "boxId": "1",
     * }
     * </pre>
     *
     * @param reservation the {@link Reservation} object to create, provided as a JSON body
     * @return a {@link ResponseEntity} containing a success message and HTTP status {@code 201 (Created)}
     *         if successful, or {@code 500 (Internal Server Error)} otherwise
     */
    @PostMapping
    public ResponseEntity<?> add(@RequestBody Reservation reservation)
    {
        try
        {
            reservationService.addReservation(reservation);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Reservation '" + reservation.getId() + "' was added successfully.");
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while adding box: " + e.getMessage());
        }


    }


    @DeleteMapping("/{idUser}/{idBox}")
    public ResponseEntity<?> remove(@PathVariable Integer  idUser, @PathVariable Integer  idBox)
    {
        try
        {
            reservationService.deleteReservation(idUser, idBox);
            return ResponseEntity.ok("User with id " + idUser + " was deleted successfully.");
        }
        catch (UnexistingObjectException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while deleting reservation: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> getAll()
    {
        List<Reservation> reservations = reservationService.listAll();
        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/{idUser}/{idBox}")
    public ResponseEntity<Reservation> getReservation(@PathVariable Integer  idUser, @PathVariable Integer  idBox) throws UnexistingObjectException {
        Reservation reservation = reservationService.getReservation(idUser, idBox);
        return ResponseEntity.ok(reservation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> modifyReservation(@PathVariable ReservationId id, @RequestBody Reservation newReservation)
    {
        try
        {
            reservationService.modifyReservation(id, newReservation);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Reservation '" + newReservation.getId() + "' was added successfully.");
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while adding reservation: " + e.getMessage());
        }
    }

    @PutMapping("/{idUser}/{idBox}")
    public ResponseEntity<?> modifyReservationByIds(@PathVariable Integer idUser, @PathVariable Integer idBox, @RequestBody Reservation newReservation)
    {
        try
        {
            ReservationId id = new ReservationId(idUser, idBox);
            reservationService.modifyReservation(id, newReservation);
            return ResponseEntity.ok("Reservation was updated successfully.");
        }
        catch (UnexistingObjectException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e)
        {
            // For debugging: include stack trace in response body
            StringBuilder sb = new StringBuilder();
            sb.append("Error while updating reservation: ").append(e.toString()).append("\n");
            for (StackTraceElement el : e.getStackTrace()) {
                sb.append(el.toString()).append("\n");
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(sb.toString());
        }
    }
}
