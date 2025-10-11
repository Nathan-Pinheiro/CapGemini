package org.example.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "boite")
public class Box {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @Column(name = "nom", nullable = false, length = 100)
    private String name;

    @Getter
    @Setter
    @Column(name = "quantite", nullable = false)
    private Integer quantity;

    @Getter
    @Setter
    @Column(name = "description", length = 200)
    private String description;

    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "coordonnees_id", nullable = false)
    private Coordinate coordinate;
}
