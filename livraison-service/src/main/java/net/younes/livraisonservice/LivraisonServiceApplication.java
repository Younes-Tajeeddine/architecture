
package net.younes.livraisonservice;


import net.younes.livraisonservice.entite.Livraison;
import net.younes.livraisonservice.enumm.StatutLivraison;
import net.younes.livraisonservice.repository.LivraisonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
@EnableFeignClients
public class LivraisonServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(LivraisonServiceApplication.class, args);
    }

    // Pas de données de test au démarrage
    /*
    @Bean
    CommandLineRunner init(LivraisonRepository livraisonRepository) {
        return args -> {
            // ... (Données de test supprimées)
        };
    }
    */
}