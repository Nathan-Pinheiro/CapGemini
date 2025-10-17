package org.example.services;

import org.example.entities.Box;
import org.example.entities.Coordinate;
import org.example.exceptions.UnexistingObjectException;
import org.example.repositories.BoxRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BoxService
{
    private static final Logger log = LoggerFactory.getLogger(BoxService.class);

    @Autowired
    private BoxRepository boxRepository;

    public void addStudent(Box box)
    {
        boxRepository.save(box);
        log.info("Box '{}' (id: {}) was added successfully", box.getName(), box.getId());
    }

    public void deleteStudent(Integer id) throws UnexistingObjectException
    {
        Box box = boxRepository
            .findById(id)
            .orElseThrow(
                () -> new UnexistingObjectException("No box with id: '" + id + "' was found")
            );

        boxRepository.deleteById(id);
        log.info("Box '{}' (id: {}) was deleted successfully", box.getName(), id);
    }

    @Transactional
    public void modifyStudent(Integer id, Box newBox) throws UnexistingObjectException
    {
        Box box = boxRepository
            .findById(id)
            .orElseThrow(
                () -> new UnexistingObjectException("No box with id: '" + id + "' was found")
            );

        box.setName(newBox.getName());
        box.setQuantity(newBox.getQuantity());
        box.setDescription(newBox.getDescription());
        box.setCoordinate(newBox.getCoordinate());

        boxRepository.save(box);

        log.info("Box '{}' (id: {}) was modified successfully", box.getName(), id);
    }

    public List<Box> listAll()
    {
        return boxRepository.findAll();
    }
}
