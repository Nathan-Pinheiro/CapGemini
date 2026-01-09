package org.example.services;

import org.example.entities.Box;
import org.example.entities.Coordinate;
import org.example.exceptions.UnexistingObjectException;
import org.example.repositories.BoxRepository;
import org.example.repositories.CoordinateRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BoxService
{
    private static final Logger log = LoggerFactory.getLogger(BoxService.class);

    @Autowired
    private BoxRepository boxRepository;

    @Autowired
    private CoordinateRepository coordinateRepository;

    public void addBox(Box box)
    {
        Optional<Coordinate> coordinate = coordinateRepository.findByLatitudeAndLongitude(box.getCoordinate().getLatitude(), box.getCoordinate().getLongitude());
        if(coordinate.isEmpty()) coordinateRepository.save(box.getCoordinate());
        else box.setCoordinate(coordinate.get());

        boxRepository.save(box);

        log.info("Box '{}' (id: {}) was added successfully", box.getName(), box.getId());
    }

    public void deleteBox(Integer id) throws UnexistingObjectException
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
    public void modifyBox(Integer id, Box newBox) throws UnexistingObjectException
    {
        Box box = boxRepository
            .findById(id)
            .orElseThrow(
                () -> new UnexistingObjectException("No box with id: '" + id + "' was found")
            );

        box.setName(newBox.getName());
        box.setQuantity(newBox.getQuantity());
        box.setDescription(newBox.getDescription());

        Optional<Coordinate> coordinate = coordinateRepository.findByLatitudeAndLongitude(box.getCoordinate().getLatitude(), box.getCoordinate().getLongitude());
        if(coordinate.isEmpty())coordinateRepository.save(box.getCoordinate());

        box.setCoordinate(coordinate.orElseGet(newBox::getCoordinate));

        boxRepository.save(box);

        log.info("Box '{}' (id: {}) was modified successfully", box.getName(), id);
    }

    public Optional<Box> search(Integer id)
    {
        return boxRepository.findById(id);
    }

    public List<Box> listAll()
    {
        return boxRepository.findAll();
    }
}