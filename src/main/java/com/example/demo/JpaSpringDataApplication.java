package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.demo.entities.Produit;
import com.example.demo.repositories.ProduitsRepository;

@SpringBootApplication
public class JpaSpringDataApplication implements CommandLineRunner {

    @Autowired
    private ProduitsRepository produitsRepository;

    public static void main(String[] args) {
        SpringApplication.run(JpaSpringDataApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Ajouter des produits
        produitsRepository.save(new Produit(null, "TCL", 23.00));
        produitsRepository.save(new Produit(null, "Samsung", 23.00));

        // Afficher tous les produits
        System.out.println("Tous les produits :");
        produitsRepository.findAll().forEach(p -> System.out.println(p));

        // Recherche par ID
        Produit produit = produitsRepository.findById(5).orElse(null);
        if(produit != null) {
            System.out.println("Produit trouvé: " + produit);
        }

        // Recherche par nom
        System.out.println("Recherche par nom:");
        produitsRepository.findByNomContains("de").forEach(p -> System.out.println(p));

        // Recherche par prix
        System.out.println("Recherche par prix:");
        produitsRepository.findByPrix(10.00).forEach(p -> System.out.println(p));

        // Recherche double critères
        System.out.println("Recherche par double critères:");
        produitsRepository.findByNomContainsAndPrix("p", 10.00).forEach(p -> System.out.println(p));

        // Supprimer produit avec ID 9
        produitsRepository.deleteById(9);
    }
}