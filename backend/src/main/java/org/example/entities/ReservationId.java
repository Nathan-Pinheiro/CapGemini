package org.example.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ReservationId implements Serializable
{
    @Column(name = "utilisateur_id")
    private Long userId;

    @Column(name = "boite_id")
    private Long boxId;

    public ReservationId() {}

    public ReservationId(Long userId, Long boxId)
    {
        this.userId = userId;
        this.boxId = boxId;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (!(o instanceof ReservationId that)) return false;
        return Objects.equals(userId, that.userId) &&
                Objects.equals(boxId, that.boxId);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(userId, boxId);
    }
}
