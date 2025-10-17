package org.example.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "reservation")
public class Reservation
{
    @EmbeddedId
    private ReservationId id;

    @Column(name = "reservation", nullable = false)
    private Integer quantityReserved;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private User user;

    @ManyToOne
    @MapsId("boxId")
    @JoinColumn(name = "boite_id", nullable = false)
    private Box box;
}