package org.example.repositories;

import org.example.entities.Box;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoxRepository extends JpaRepository<Box, Integer>
{
    
}