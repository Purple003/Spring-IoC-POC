package com.example.ioc_poc;

import com.example.ioc_poc.metier.MetierImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class IocPocApplication {

    public static void main(String[] args) {
        // Démarrage de Spring Boot et récupération du contexte
        ApplicationContext context = SpringApplication.run(IocPocApplication.class, args);

        // Récupération du bean MetierImpl depuis le contexte Spring
        MetierImpl metier = context.getBean(MetierImpl.class);

        // Appel de la méthode process() pour afficher la valeur du DAO
        metier.process();
    }
}
