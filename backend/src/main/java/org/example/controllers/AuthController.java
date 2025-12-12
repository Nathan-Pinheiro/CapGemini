package org.example.controllers;

import org.example.entities.User;
import org.example.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//faire exceptions appropriées


@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;


    //gérer avec un if si le mec n'entre pas tout le nécessaire pr créer un utilisateur dire impossible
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

        boolean updated = userService.updateUser(id, username, mail, password);

        if (updated) {
            return "Utilisateur mis à jour avec succès";
        } else {
            return "Utilisateur introuvable";
        }
    }
}

