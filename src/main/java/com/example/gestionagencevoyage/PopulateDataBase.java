package com.example.gestionagencevoyage;

import com.example.gestionagencevoyage.entity.ClientEntity;
import com.example.gestionagencevoyage.repository.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PopulateDataBase implements CommandLineRunner {
    private final ClientRepository clientRepository;

    public PopulateDataBase(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        for (int i = 1; i <= 30; i++) {
            ClientEntity user = new ClientEntity();
            user.setNom("Nom" + i);
            user.setPrenom("Prenom" + i);
            user.setAdresse("Address" + i);
            user.setNumeroTelephone("Phone" + i);
            user.setEmail("user" + i + "@example.com");
            clientRepository.save(user);
        }
    }
}