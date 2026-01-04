package org.example.seeders;

import lombok.RequiredArgsConstructor;
import org.example.entities.User;
import org.example.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;

@Order(1)
@Configuration
@RequiredArgsConstructor
public class TestUserSeeder implements ApplicationRunner
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private static final Logger log = LoggerFactory.getLogger(TestUserSeeder.class);

    @Override
    public void run(ApplicationArguments args) throws Exception
    {
        if(args.getOptionValues("seeder") != null)
        {
            List<String> seeder = Arrays.asList(args.getOptionValues("seeder").get(0).split(","));
            if(seeder.contains("TestUserSeeder"))
            {
                seedTestUser();
                log.info("Success run UserTestSeeder seeder");
            }
        }
    }

    private void seedTestUser()
    {
        if(userRepository.findByMail("user@example.com").isPresent())
        {
            log.info("User 'user@example.com' already seeded. Skipping.");
            return;
        }

        User user = User.builder()
            .mail("user@example.com")
            .password(passwordEncoder.encode("password"))
            .username("name")
            .firstName("firstName")
            .surName("surName")
            .build();

        userRepository.save(user);
    }
}
