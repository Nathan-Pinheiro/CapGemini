package org.example.services;

import org.example.entities.User;
import org.example.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    public boolean addUser(User user) {
        userRepository.save(user);
        log.info("L'utilisateur {} a été ajouté avec succès !", user.getUsername());
        return true;
    }

    public boolean deleteUserById(Integer id)
    {
        Optional<User> result = userRepository.findById(id);

        if (result.isEmpty())
        {
            log.warn("L'utilisateur d'id : '{}' n'à pas été trouvé", id); // faire exception
            return false;
        }
        else
        {
            userRepository.deleteById(id);
            log.info("L'utilisateur d'id : '{}' à été supprimé avec succès !", id);
            return true;
        }
    }

    public boolean deleteUserByUsername(String usernameToDelete)
    {
        Optional<User> result = userRepository.findByUsername(usernameToDelete);

        if (result.isEmpty())
        {
            log.warn("L'utilisateur {} n'à pas été trouvé", usernameToDelete); // faire exception
            return false;
        }
        else
        {
            userRepository.delete(result.get());
            log.info("L'utilisateur {} à été supprimé avec succès !", usernameToDelete);
            return true;
        }
    }

    public List<User> listAll()
    {
        return userRepository.findAll();
    }



    public boolean modifyUserUsername(Integer id, String newUserName )
    {

        Optional <User> result = userRepository.findById(id);

        if (result.isEmpty())
        {
            log.warn("L'utilisateur correspondant à l'identifiant : '{}'  n'à pas été trouvé", id); // faire exception
            return false;
        }
        else{
            User changingUser = result.get();
            changingUser.setUsername(newUserName);
            userRepository.save(changingUser);
            log.info("Le username de l'utilisateur '{}' correspondant à l'identifiant : '{}' a été modifié avec succès", changingUser.getSurName(), id);
            return true;
        }
    }

    public boolean modifyUserPassword(Integer id, String newPassword )
    {

        Optional <User> result = userRepository.findById(id);

        if (result.isEmpty())
        {
            log.warn("L'utilisateur correspondant à l'identifiant : '{}'  n'à pas été trouvé", id); // faire exception
            return false;
        }
        else{
            User changingUser = result.get();
            changingUser.setPassword(newPassword);
            userRepository.save(changingUser);
            log.info("Le mot de passe de l'utilisateur '{}' correspondant à l'identifiant : '{}' a été modifié avec succès", changingUser.getSurName(), id);
            return true;
        }
    }

    public boolean modifyUserMail(Integer id, String newMail )
    {

        Optional <User> result = userRepository.findById(id);

        if (result.isEmpty())
        {
            log.warn("L'utilisateur correspondant à l'identifiant : '{}'  n'à pas été trouvé", id); // faire exception
            return false;
        }
        else{
            User changingUser = result.get();
            changingUser.setMail(newMail);
            userRepository.save(changingUser);
            log.info("Le mail de l'utilisateur '{}' correspondant à l'identifiant : '{}' a été modifié avec succès", changingUser.getSurName(), id);
            return true;
        }
    }

    public boolean updateUser(Integer id, String newUsername, String newMail, String newPassword) {

        Optional<User> result = userRepository.findById(id);

        if (result.isEmpty()) {
            log.warn("L'utilisateur avec l'id '{}' n'a pas été trouvé", id);
            return false;
        } else {
            User user = result.get();

            if (newUsername != null) {
                user.setUsername(newUsername);
                log.info("Username modifié pour '{}'", user.getSurName());
            }
            if (newMail != null) {
                user.setMail(newMail);
                log.info("Email modifié pour '{}'", user.getSurName());
            }
            if (newPassword != null) {
                user.setPassword(newPassword);
                log.info("Mot de passe modifié pour '{}'", user.getSurName());
            }

            userRepository.save(user);
            log.info("Utilisateur '{}' (id:{}) mis à jour avec succès", user.getSurName(), id);

            return true;
        }
    }


}
