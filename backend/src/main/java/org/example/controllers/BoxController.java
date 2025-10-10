package org.example.controllers;

import org.example.entities.Box;
import org.example.exceptions.UnexistingObjectException;
import org.example.services.BoxService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/box")
@Transactional
public class BoxController
{
    private final BoxService boxService;

    public BoxController(BoxService boxService)
    {
        this.boxService = boxService;
    }

    /**
     * Adds a new {@link Box} to the database.
     *
     * <p>Example JSON request body:</p>
     * <pre>
     * {
     *   "name": "Wonderful box",
     *   "quantity": 5,
     *   "description": "Contains various tools",
     *   "coordinate": {
     *     "x": 10.5,
     *     "y": 7.2
     *   }
     * }
     * </pre>
     *
     * @param box the {@link Box} object to create, provided as a JSON body
     * @return a {@link ResponseEntity} containing a success message and HTTP status {@code 201 (Created)}
     *         if successful, or {@code 500 (Internal Server Error)} otherwise
     */
    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody Box box)
    {
        try
        {
            boxService.addStudent(box);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Box '" + box.getName() + "' was added successfully.");
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error while adding box: " + e.getMessage());
        }
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> remove(@PathVariable Long id)
    {
        try
        {
            boxService.deleteStudent(id);
            return ResponseEntity.ok("Box with id " + id + " was deleted successfully.");
        }
        catch (UnexistingObjectException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error while deleting box: " + e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Box>> getAll()
    {
        List<Box> boxes = boxService.listAll();
        return ResponseEntity.ok(boxes);
    }
}
