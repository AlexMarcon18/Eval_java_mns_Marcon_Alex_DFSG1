package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.service;

import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Genre;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Jeu;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.GenreRepository;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.JeuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DataInitializationService implements CommandLineRunner {

        @Autowired
        private GenreRepository genreRepository;

        @Autowired
        private JeuRepository jeuRepository;

        @Override
        public void run(String... args) throws Exception {
                if (genreRepository.count() == 0) {
                        initializeGenres();
                }

                if (jeuRepository.count() == 0) {
                        initializeJeux();
                }
        }

        private void initializeGenres() {
                Genre[] genres = {
                                new Genre("Action", "Jeux d'action avec des combats intenses"),
                                new Genre("RPG", "Jeux de rôle avec progression de personnage"),
                                new Genre("Aventure", "Jeux d'exploration et de découverte"),
                                new Genre("Stratégie", "Jeux de planification et de tactique"),
                                new Genre("Simulation", "Jeux de simulation de la vie réelle"),
                                new Genre("Sport", "Jeux de sport et de compétition"),
                                new Genre("Course", "Jeux de course automobile"),
                                new Genre("Horreur", "Jeux d'horreur et de survie")
                };

                genreRepository.saveAll(Arrays.asList(genres));
        }

        private void initializeJeux() {
                // Récupérer tous les genres
                List<Genre> allGenres = genreRepository.findAll();
                Map<String, Genre> genreMap = allGenres.stream()
                                .collect(Collectors.toMap(Genre::getNom, genre -> genre));

                // Créer les jeux sans les genres d'abord
                Jeu[] jeux = {
                                new Jeu("The Witcher 3: Wild Hunt",
                                                "Un RPG épique dans un monde ouvert fantastique",
                                                "CD Projekt RED", "CD Projekt",
                                                LocalDate.of(2015, 5, 19), "PC/PS4/Xbox One", "Terminé"),

                                new Jeu("Cyberpunk 2077",
                                                "Un RPG futuriste dans la ville de Night City",
                                                "CD Projekt RED", "CD Projekt",
                                                LocalDate.of(2020, 12, 10), "PC/PS4/Xbox One", "En cours"),

                                new Jeu("Elden Ring",
                                                "Un RPG d'action dans un monde ouvert sombre",
                                                "FromSoftware", "Bandai Namco",
                                                LocalDate.of(2022, 2, 25), "PC/PS4/PS5/Xbox One/Xbox Series",
                                                "À jouer"),

                                new Jeu("The Legend of Zelda: Breath of the Wild",
                                                "Une aventure épique dans le royaume d'Hyrule",
                                                "Nintendo EPD", "Nintendo",
                                                LocalDate.of(2017, 3, 3), "Nintendo Switch", "Terminé"),

                                new Jeu("Civilization VI",
                                                "Un jeu de stratégie au tour par tour",
                                                "Firaxis Games", "2K Games",
                                                LocalDate.of(2016, 10, 21), "PC/Mac/Linux", "En cours"),

                                new Jeu("FIFA 24",
                                                "Le simulateur de football le plus réaliste",
                                                "EA Vancouver", "EA Sports",
                                                LocalDate.of(2023, 9, 29), "PC/PS4/PS5/Xbox One/Xbox Series",
                                                "À jouer"),

                                new Jeu("Forza Horizon 5",
                                                "Un jeu de course en monde ouvert au Mexique",
                                                "Playground Games", "Xbox Game Studios",
                                                LocalDate.of(2021, 11, 9), "PC/Xbox One/Xbox Series", "En cours"),

                                new Jeu("Resident Evil 4 Remake",
                                                "Un remake du classique de l'horreur",
                                                "Capcom", "Capcom",
                                                LocalDate.of(2023, 3, 24), "PC/PS4/PS5/Xbox Series", "Terminé")
                };

                // Ajouter les notes et temps de jeu
                jeux[0].setNote(9.5);
                jeux[0].setTempsJeu(120);

                jeux[1].setNote(8.0);
                jeux[1].setTempsJeu(45);

                jeux[2].setNote(9.0);

                jeux[3].setNote(10.0);
                jeux[3].setTempsJeu(150);

                jeux[4].setNote(8.5);
                jeux[4].setTempsJeu(200);

                jeux[5].setNote(7.5);

                jeux[6].setNote(9.0);
                jeux[6].setTempsJeu(80);

                jeux[7].setNote(9.2);
                jeux[7].setTempsJeu(25);

                // Sauvegarder les jeux d'abord
                List<Jeu> savedJeux = jeuRepository.saveAll(Arrays.asList(jeux));

                // Maintenant associer les genres
                savedJeux.get(0).setGenres(Arrays.asList(genreMap.get("RPG"), genreMap.get("Aventure")));
                savedJeux.get(1).setGenres(Arrays.asList(genreMap.get("RPG"), genreMap.get("Action")));
                savedJeux.get(2).setGenres(Arrays.asList(genreMap.get("RPG"), genreMap.get("Action")));
                savedJeux.get(3).setGenres(Arrays.asList(genreMap.get("Aventure"), genreMap.get("Action")));
                savedJeux.get(4).setGenres(Arrays.asList(genreMap.get("Stratégie")));
                savedJeux.get(5).setGenres(Arrays.asList(genreMap.get("Sport"), genreMap.get("Simulation")));
                savedJeux.get(6).setGenres(Arrays.asList(genreMap.get("Course"), genreMap.get("Simulation")));
                savedJeux.get(7).setGenres(Arrays.asList(genreMap.get("Horreur"), genreMap.get("Action")));

                // Sauvegarder à nouveau avec les genres
                jeuRepository.saveAll(savedJeux);
        }
}