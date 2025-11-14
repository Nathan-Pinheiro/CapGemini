package org.example.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Embeddable
public class ReservationId implements Serializable
{
    @Column(name = "utilisateur_id")
    private Integer userId;

    @Column(name = "boite_id")
    private Integer boxId;

    public ReservationId(int i, int i1) {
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
