package org.example.services;

import org.example.entities.Reservation;
import org.example.entities.ReservationId;
import org.example.entities.User;
import org.example.entities.Box;
import org.example.exceptions.UnexistingObjectException;
import org.example.repositories.BoxRepository;
import org.example.repositories.ReservationRepository;
import org.example.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ReservationService
{
    private static final Logger log = LoggerFactory.getLogger(ReservationService.class);

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BoxRepository boxRepository;

    public void addReservation(Reservation reservation) throws UnexistingObjectException {

        ReservationId id = reservation.getId();

        if (id == null) {
            throw new IllegalArgumentException("Reservation must contain an ID with userId and boxId");
        }

        // Vérification existence réservation
        if (reservationRepository.findById(id).isPresent()) {
            throw new IllegalArgumentException("Reservation already exists: " + id);
        }

        // Vérification existence user
        User user = userRepository.findById(id.getUserId())
                .orElseThrow(() -> new UnexistingObjectException("User not found: " + id.getUserId()));

        // Vérification existence box
        Box box = boxRepository.findById(id.getBoxId())
                .orElseThrow(() -> new UnexistingObjectException("Box not found: " + id.getBoxId()));

        reservation.setUser(user);
        reservation.setBox(box);

        reservationRepository.save(reservation);

        log.info("Reservation (id: {}) was added successfully", reservation.getId());
    }



    public void deleteReservation(Integer userId, Integer boxId) throws UnexistingObjectException
    {
        ReservationId id = new ReservationId(userId, boxId);
        Reservation reservation = reservationRepository
                .findById(id)
                .orElseThrow(
                        () -> new UnexistingObjectException("No reservation with id: '" + id + "' was found")
                );

        reservationRepository.deleteById(id);
        log.info("Reservation (id: {}) was deleted successfully", id);
    }

    @Transactional
    public void modifyReservation(ReservationId id, Reservation newReservation) throws UnexistingObjectException
    {
        Reservation reservation = reservationRepository
                .findById(id)
                .orElseThrow(
                        () -> new UnexistingObjectException("No reservation with id: '" + id + "' was found")
                );

        reservation.setQuantityReserved(newReservation.getQuantityReserved());
        reservation.setUser(newReservation.getUser());
        reservation.setUser(newReservation.getUser());
        reservation.setBox(newReservation.getBox());

        reservationRepository.save(reservation);

        log.info("Reservation (id: {}) was modified successfully", id);
    }

    public List<Reservation> listAll()
    {
        return reservationRepository.findAll();
    }

    public Reservation getReservation(Integer userId, Integer boxId) throws UnexistingObjectException {
        ReservationId id = new ReservationId(userId, boxId);
        Optional<Reservation> reservation = reservationRepository.findById(id);
        if (reservation.isEmpty()) {
            throw new UnexistingObjectException("The reservation doesn't exist");
        }
        return reservation.get();
    }
}
