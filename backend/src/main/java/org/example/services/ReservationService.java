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

        // Vérification réservation
        if (reservationRepository.findById(id).isPresent()) {
            throw new IllegalArgumentException("Reservation already exists: " + id);
        }

        // Vérification user
        User user = userRepository.findById(id.getUserId())
                .orElseThrow(() -> new UnexistingObjectException("User not found: " + id.getUserId()));

        // Vérification box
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
        reservationRepository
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

        // Update quantity if provided
        if (newReservation.getQuantityReserved() != null) {
            reservation.setQuantityReserved(newReservation.getQuantityReserved());
        }

        Integer targetUserId = reservation.getId().getUserId();
        Integer targetBoxId = reservation.getId().getBoxId();

        if (newReservation.getUser() != null && newReservation.getUser().getId() != null) {
            targetUserId = newReservation.getUser().getId();
        }

        if (newReservation.getBox() != null && newReservation.getBox().getId() != null) {
            targetBoxId = newReservation.getBox().getId();
        }

        // If user or box id changed, recreate the reservation (delete + create) to avoid PK mutation problems
        if (!targetUserId.equals(reservation.getId().getUserId()) || !targetBoxId.equals(reservation.getId().getBoxId())) {
            ReservationId newId = new ReservationId(targetUserId, targetBoxId);

            // ensure no existing reservation with target id
            if (reservationRepository.findById(newId).isPresent()) {
                throw new IllegalArgumentException("A reservation with the target id already exists: " + newId);
            }

                // load managed user/box
                final Integer userIdToLoad = targetUserId;
                final Integer boxIdToLoad = targetBoxId;
                User user = userRepository.findById(userIdToLoad)
                    .orElseThrow(() -> new UnexistingObjectException("User not found: " + userIdToLoad));
                Box box = boxRepository.findById(boxIdToLoad)
                    .orElseThrow(() -> new UnexistingObjectException("Box not found: " + boxIdToLoad));

            // prepare new reservation
            Reservation newRes = new Reservation();
            newRes.setId(newId);
            Integer qty = newReservation.getQuantityReserved() != null ? newReservation.getQuantityReserved() : reservation.getQuantityReserved();
            newRes.setQuantityReserved(qty);
            newRes.setUser(user);
            newRes.setBox(box);

            // remove old one and persist the new one
            reservationRepository.delete(reservation);
            reservationRepository.save(newRes);

            log.info("Reservation was moved from id {} to {}", id, newId);
        }
        else {
            // no PK change, just update associations if provided (load managed entities)
            if (newReservation.getUser() != null && newReservation.getUser().getId() != null) {
                User user = userRepository.findById(newReservation.getUser().getId())
                        .orElseThrow(() -> new UnexistingObjectException("User not found: " + newReservation.getUser().getId()));
                reservation.setUser(user);
            }

            if (newReservation.getBox() != null && newReservation.getBox().getId() != null) {
                Box box = boxRepository.findById(newReservation.getBox().getId())
                        .orElseThrow(() -> new UnexistingObjectException("Box not found: " + newReservation.getBox().getId()));
                reservation.setBox(box);
            }

            reservationRepository.save(reservation);
            log.info("Reservation (id: {}) was modified successfully", id);
        }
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
