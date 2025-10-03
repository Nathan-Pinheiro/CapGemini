package org.example.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ReservationId implements Serializable
{
    private Integer utilisateurId;
    private Integer boiteId;

    public ReservationId() {}

    public ReservationId(Integer utilisateurId, Integer boiteId)
    {
        this.utilisateurId = utilisateurId;
        this.boiteId = boiteId;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (!(o instanceof ReservationId that)) return false;
        return Objects.equals(utilisateurId, that.utilisateurId) &&
                Objects.equals(boiteId, that.boiteId);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(utilisateurId, boiteId);
    }
}
