package org.example.controllers;

import org.example.entities.User;
import org.example.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public ResponseEntity<String> addUser(@RequestBody User user) {
        userService.addUser(user);
        log.info("Utilisateur ajouté : {} {}", user.getFirstName(), user.getSurName());
        return ResponseEntity.ok("Utilisateur ajouté avec succès !");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ResponseEntity.ok("Utilisateur supprimé avec succès !");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/list")
    public ResponseEntity<List<User>> listAll() {
        List<User> users = userService.listAll();
        return ResponseEntity.ok(users);
    }

    @PutMapping("/{id}/username")
    public ResponseEntity<String> modifyUsername(@PathVariable Long id,
                                                 @RequestParam String newUsername) {
        User user = userService.listAll().stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (user == null)
            return ResponseEntity.notFound().build();

        userService.modifyUserUsername(id, user, newUsername);
        return ResponseEntity.ok("Username modifié avec succès !");
    }

    @PutMapping("/{id}/password")
    public ResponseEntity<String> modifyPassword(@PathVariable Long id,
                                                 @RequestParam String newPassword) {
        User user = userService.listAll().stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (user == null)
            return ResponseEntity.notFound().build();

        userService.modifyUserPassword(id, user, newPassword);
        return ResponseEntity.ok("Mot de passe modifié avec succès !");
    }

    @PutMapping("/{id}/mail")
    public ResponseEntity<String> modifyMail(@PathVariable Long id,
                                             @RequestParam String newMail) {
        User user = userService.listAll().stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (user == null)
            return ResponseEntity.notFound().build();

        userService.modifyUserMail(id, user, newMail);
        return ResponseEntity.ok("Email modifié avec succès !");
    }
}
