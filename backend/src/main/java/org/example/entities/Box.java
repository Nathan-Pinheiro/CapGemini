package org.example.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "boite")
public class Box {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, length = 100)
    private String name;

    @Column(name = "quantite", nullable = false)
    private Integer quantity;

    @Column(name = "description", length = 200)
    private String description;

    @ManyToOne
    @JoinColumn(name = "coordonnees_id", nullable = false)
    private Coordinate coordinate;

    public Long getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public Integer getQuantity()
    {
        return quantity;
    }

    public String getDescription()
    {
        return description;
    }

    public Coordinate getCoordinate()
    {
        return coordinate;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setQuantity(Integer quantity)
    {
        this.quantity = quantity;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public void setCoordinate(Coordinate coordinate)
    {
        this.coordinate = coordinate;
    }
}
