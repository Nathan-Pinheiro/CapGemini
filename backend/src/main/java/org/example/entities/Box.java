package org.example.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Table(name = "boite")
public class Box
{
    public Box(String name, Integer quantity, String description, Coordinate coordinate)
    {
        this.name = name;
        this.quantity = quantity;
        this.description = description;
        this.coordinate = coordinate;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(name = "nom", nullable = false, length = 100)
    private String name;

    @Setter
    @Column(name = "quantite", nullable = false)
    private Integer quantity;

    @Setter
    @Column(name = "description", length = 200)
    private String description;

    @Setter
    @ManyToOne
    @JoinColumn(name = "coordonnees_id", nullable = false)
    private Coordinate coordinate;

}
