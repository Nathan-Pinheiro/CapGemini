package org.example.services;

import org.example.entities.Reservation;
import org.example.entities.ReservationId;
import org.example.entities.User;
import org.example.entities.Box;
import org.example.exceptions.UnexistingObjectException;
import org.example.repositories.ReservationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@Transactional
public class ReservationService
{
    private static final Logger log = LoggerFactory.getLogger(ReservationService.class);

    @Autowired
    private ReservationRepository reservationRepository;

    public void addStudent(Reservation reservation)
    {
        reservationRepository.save(reservation);
        log.info("Reservation (id: {}) was added successfully", reservation.getId());
    }

    public void deleteStudent(Integer idUser, Integer idBox) throws UnexistingObjectException
    {
        ReservationId id = new ReservationId(idUser, idBox);
        Reservation reservation = reservationRepository
                .findById(id)
                .orElseThrow(
                        () -> new UnexistingObjectException("No reservation with id: '" + id + "' was found")
                );

        reservationRepository.deleteById(id);
        log.info("Reservation (id: {}) was deleted successfully", id);
    }

    @Transactional
    public void modifyReservation(Integer  idUser, Integer  idBox, Reservation newReservation) throws UnexistingObjectException
    {
        ReservationId id = new ReservationId(idUser, idBox);
        Reservation reservation = reservationRepository
                .findById(id)
                .orElseThrow(
                        () -> new UnexistingObjectException("No reservation with id: '" + idUser + "' was found")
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
}
