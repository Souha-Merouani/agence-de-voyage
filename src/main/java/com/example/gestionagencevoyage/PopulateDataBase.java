package com.example.gestionagencevoyage;

import com.example.gestionagencevoyage.entity.UserEntity;
import com.example.gestionagencevoyage.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PopulateDataBase implements CommandLineRunner {
    private final UserRepository userRepository;

    public PopulateDataBase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        for (int i = 1; i <= 30; i++) {
            UserEntity user = new UserEntity();
            user.setNom("User" + i);
            user.setPrenom("LastName" + i);
            user.setAdresse("Address" + i);
            user.setNumeroTelephone("Phone" + i);
            user.setEmail("user" + i + "@example.com");
            userRepository.save(user);
        }
    }
}