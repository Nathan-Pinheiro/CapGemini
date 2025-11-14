package org.example.controllers;

import org.example.entities.Box;
import org.example.exceptions.UnexistingObjectException;
import org.example.services.BoxService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/box")
@CrossOrigin(origins = "http://localhost:4200")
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
    @PostMapping()
    public ResponseEntity<?> add(@RequestBody Box box)
    {
        try
        {
            boxService.addBox(box);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Box '" + box.getName() + "' was added successfully.");
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error while adding box: " + e.getMessage());
        }
    }

    /**
     * Modify a {@link Box} in the database.
     *
     * <p>Example JSON request body:</p>
     * <pre>
     * {
     *   "id" : 5
     *   "box" : {
     *      "name": "Wonderful box",
     *          "quantity": 5,
     *          "description": "Contains various tools",
     *          "coordinate": {
     *              "x": 10.5,
     *              "y": 7.2
     *          }
     *      }
     * }
     * </pre>
     *
     * @param box the {@link Box} object to create, provided as a JSON body
     * @return a {@link ResponseEntity} containing a success message and HTTP status {@code 201 (Created)}
     *         if successful, or {@code 500 (Internal Server Error)} otherwise
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> modify(@PathVariable Integer id, @RequestBody Box box)
    {
        try
        {
            boxService.modifyBox(id, box);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Box '" + box.getName() + "' was added successfully.");
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while adding box: " + e.getMessage());
        }
    }

    /**
     * Delete a {@link Box} in the database.
     *
     * @param id The id of the {@link Box} object to delete
     * @return a {@link ResponseEntity} containing a success message and HTTP status {@code 201 (Created)}
     *         if successful, or {@code 500 (Internal Server Error)} otherwise
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove(@PathVariable Integer id)
    {
        try
        {
            boxService.deleteBox(id);
            return ResponseEntity.ok("Box with id " + id + " was deleted successfully.");
        }
        catch (UnexistingObjectException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * List all existing {@link Box} entities in the database.
     *
     * @return a {@link ResponseEntity} containing the list of all {@link Box} objects
     *         and the HTTP status {@code 200 (OK)} if successful.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Integer id)
    {
        Optional<Box> box = boxService.search(id);
        if(box.isPresent()) return ResponseEntity.ok(box.get());
        else return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Box was not found");
    }

    /**
     * List all existing {@link Box} entities in the database.
     *
     * @return a {@link ResponseEntity} containing the list of all {@link Box} objects
     *         and the HTTP status {@code 200 (OK)} if successful.
     */
    @GetMapping()
    public ResponseEntity<List<Box>> getAll()
    {
        List<Box> boxes = boxService.listAll();
        return ResponseEntity.ok(boxes);
    }
}
