package org.example.services;

import org.example.entities.Box;
import org.example.entities.Coordinate;
import org.example.entities.User;
import org.example.exceptions.UnexistingObjectException;
import org.example.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    public void addUser(User user) {
        userRepository.save(user);
        log.info("L'utilisateur {} a été ajouté avec succès !", user.getSurName(),  user.getFirstName());
    }

    public boolean deleteUser(Integer id)
    {
        Optional<User> result = userRepository.findById(id);

        if (result.isEmpty())
        {
            log.warn("Le user d'id : '{}' n'à pas été trouvé", id); // faire exception
            return false;
        }
        else
        {
            userRepository.deleteById(id);
            log.info("Le user d'id : '{}' à été supprimé avec succès !", id);
            return true;
        }
    }

    public List<User> listAll()
    {
        return userRepository.findAll();
    }

    public void modifyUserUsername(Long id, User changingUser, String newUserName )
    {

        changingUser.setUsername(newUserName);
        userRepository.save(changingUser);

        log.info("User '{}' (id: {}) was modified successfully", changingUser.getSurName(), id);
    }

    public void modifyUserPassword(Long id, User changingUser, String newPassword )
    {

        changingUser.setPassword(newPassword);
        userRepository.save(changingUser);

        log.info("User '{}' (id: {}) was modified successfully", changingUser.getSurName(), id);
    }

    public void modifyUserMail(Long id, User changingUser, String newMail )
    {

        changingUser.setPassword(newMail);
        userRepository.save(changingUser);

        log.info("User '{}' (id: {}) was modified successfully", changingUser.getSurName(), id);
    }



}
