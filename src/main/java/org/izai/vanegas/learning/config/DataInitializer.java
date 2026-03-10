package org.izai.vanegas.learning.config;

import org.izai.vanegas.learning.model.UserAccount;
import org.izai.vanegas.learning.model.VideoEntity;
import org.izai.vanegas.learning.repository.UserRepository;
import org.izai.vanegas.learning.repository.VideoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository repository, VideoRepository videoRepository){ 
        return args -> {
            // Crear usuario de prueba
            // Usuario: admin, Password: password, Rol: ROLE_USER
            UserAccount admin = new UserAccount("admin", "{noop}password", "ROLE_ADMIN");
            repository.save(admin);

            repository.save(new UserAccount("alice","{noop}password","ROLE_USER"));
            repository.save(new UserAccount("bob","{noop}password","ROLE_USER"));
            
            
              // Crear videos de prueba
      
videoRepository.save(new VideoEntity("alice", "Need HELP with your SPRING BOOT 3 App?",
    "SPRING BOOT 3 will only speed things up and make it super SIMPLE to serve templates and raw data."));
  videoRepository.save(new VideoEntity("alice", "Don't do THIS to your own CODE!",
    "As a pro developer, never ever EVER do this to your code. Because you'll ultimately be doing it to YOURSELF!"));
  videoRepository.save(new VideoEntity("bob", "SECRETS to fix BROKEN CODE!",
    "Discover ways to not only debug your code, but to regain your confidence and get back in the game as a software developer."));

            System.out.println(">>> Usuario creado: admin / password");
        };
    }
}
