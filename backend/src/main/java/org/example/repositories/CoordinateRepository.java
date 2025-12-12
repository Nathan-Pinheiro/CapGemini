package org.example.repositories;

import org.example.entities.Coordinate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CoordinateRepository extends JpaRepository<Coordinate, Long>
{
    Optional<Coordinate> findByLatitudeAndLongitude(String latitude, String longitude);
}