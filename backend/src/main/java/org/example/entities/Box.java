package org.example.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity
@Table(name = "boite")
public class Box
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Setter
    @NotBlank(message = "Name cannot be empty")
    @Column(name = "nom", nullable = false, length = 100)
    private String name;

    @Setter
    @NotNull(message = "Quantity cannot be empty")
    @Column(name = "quantite", nullable = false)
    private Integer quantity;

    @Setter
    @Column(name = "description", length = 200)
    private String description;

    @Setter
    @ManyToOne
    @NotNull(message = "Coordinate cannot be empty")
    @JoinColumn(name = "coordonnees_id", nullable = false)
    private Coordinate coordinate;
}
