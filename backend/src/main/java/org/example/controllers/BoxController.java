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
        boxService.addBox(box);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body("Box '" + box.getName() + "' was added successfully.");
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
    public ResponseEntity<?> modify(@PathVariable Integer id, @RequestBody Box box) throws UnexistingObjectException
    {
        boxService.modifyBox(id, box);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Box '" + box.getName() + "' was added successfully.");
    }

    /**
     * Delete a {@link Box} in the database.
     *
     * @param id The id of the {@link Box} object to delete
     * @return a {@link ResponseEntity} containing a success message and HTTP status {@code 201 (Created)}
     *         if successful, or {@code 500 (Internal Server Error)} otherwise
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove(@PathVariable Integer id) throws UnexistingObjectException
    {
        boxService.deleteBox(id);
        return ResponseEntity.ok("Box with id " + id + " was deleted successfully.");
    }

    /**
     * List all existing {@link Box} entities in the database.
     *
     * @return a {@link ResponseEntity} containing the list of all {@link Box} objects
     *         and the HTTP status {@code 200 (OK)} if successful.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Integer id) throws UnexistingObjectException
    {
        return boxService.search(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new UnexistingObjectException("Box not found"));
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
        return ResponseEntity.ok(boxService.listAll());
    }
}
