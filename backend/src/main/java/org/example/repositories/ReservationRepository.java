package org.example.repositories;

import org.example.entities.Reservation;
import org.example.entities.ReservationId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, ReservationId> {



}
