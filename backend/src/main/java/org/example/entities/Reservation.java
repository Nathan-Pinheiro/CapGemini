package org.example.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "reservation")
public class Reservation {

    @Getter
    @Setter
    @EmbeddedId
    private ReservationId id;

    @Getter
    @Setter
    @Column(name = "reservation", nullable = false)
    private Integer quantityReserved;

    @Getter
    @Setter
    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private User user;

    @Getter
    @Setter
    @ManyToOne
    @MapsId("boxId")
    @JoinColumn(name = "boite_id", nullable = false)
    private Box box;
}