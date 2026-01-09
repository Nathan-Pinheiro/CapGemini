package org.example.controllers;

import org.example.entities.User;
import org.example.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public String addUser(@RequestBody User user) {
        userService.addUser(user);
        return "Utilisateur ajouté avec succès !";
    }

    @DeleteMapping("/username/{username}")
    public String deleteUserByUsername(@PathVariable String username) {
        boolean deleted = userService.deleteUserByUsername(username);
        if (deleted) {
            return "Utilisateur supprimé avec succès";
        } else {
            return "Utilisateur introuvable";
        }
    }

    @DeleteMapping("/{id}")
    public String deleteUserById(@PathVariable Integer id) {
        boolean deleted = userService.deleteUserById(id);
        if (deleted) {
            return "Utilisateur supprimé avec succès";
        } else {
            return "Utilisateur introuvable";
        }
    }

    @GetMapping
    public List<User> listAllUsers() {
        return userService.listAll();
    }

    @PutMapping("/{id}")
    public String updateUser(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> body){
        String username = (String) body.get("username");
        String mail = (String) body.get("mail");
        String password = (String) body.get("password");
        String firstName = (String) body.get("firstName");
        String surName = (String) body.get("surName");

        boolean updated = userService.updateUser(id, username, mail, password, firstName, surName);

        if (updated) {
            return "Utilisateur mis à jour avec succès";
        } else {
            return "Utilisateur introuvable";
        }
    }
}

