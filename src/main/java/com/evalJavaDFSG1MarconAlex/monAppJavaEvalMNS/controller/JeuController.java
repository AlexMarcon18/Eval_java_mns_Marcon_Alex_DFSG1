package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.controller;

import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Jeu;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.JeuRepository;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/jeux")
public class JeuController {

    @Autowired
    private JeuRepository jeuRepository;

    @Autowired
    private GenreRepository genreRepository;

    @GetMapping
    public String listJeux(Model model,
            @RequestParam(required = false) String statut,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String search) {
        List<Jeu> jeux;

        if (search != null && !search.isEmpty()) {
            jeux = jeuRepository.findByTitreContaining(search);
        } else if (genre != null && !genre.isEmpty()) {
            jeux = jeuRepository.findByGenreNom(genre);
        } else if (statut != null && !statut.isEmpty()) {
            jeux = jeuRepository.findByStatut(statut);
        } else {
            jeux = jeuRepository.findAll();
        }

        model.addAttribute("jeux", jeux);
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("statuts", List.of("À jouer", "En cours", "Terminé", "Abandonné"));
        return "jeux/list";
    }

    @GetMapping("/{id}")
    public String detailJeu(@PathVariable Long id, Model model) {
        Optional<Jeu> jeu = jeuRepository.findById(id);
        if (jeu.isPresent()) {
            model.addAttribute("jeu", jeu.get());
            return "jeux/detail";
        } else {
            return "redirect:/jeux";
        }
    }

    @GetMapping("/nouveau")
    public String nouveauJeu(Model model) {
        model.addAttribute("jeu", new Jeu());
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("statuts", List.of("À jouer", "En cours", "Terminé", "Abandonné"));
        return "jeux/form";
    }

    @PostMapping("/nouveau")
    public String creerJeu(@ModelAttribute Jeu jeu, @RequestParam List<Long> genreIds) {
        List<com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Genre> genres = genreRepository.findAllById(genreIds);
        jeu.setGenres(genres);
        jeuRepository.save(jeu);
        return "redirect:/jeux";
    }

    @GetMapping("/{id}/modifier")
    public String modifierJeu(@PathVariable Long id, Model model) {
        Optional<Jeu> jeu = jeuRepository.findById(id);
        if (jeu.isPresent()) {
            model.addAttribute("jeu", jeu.get());
            model.addAttribute("genres", genreRepository.findAll());
            model.addAttribute("statuts", List.of("À jouer", "En cours", "Terminé", "Abandonné"));
            return "jeux/form";
        } else {
            return "redirect:/jeux";
        }
    }

    @PostMapping("/{id}/modifier")
    public String sauvegarderJeu(@PathVariable Long id, @ModelAttribute Jeu jeu,
            @RequestParam List<Long> genreIds) {
        jeu.setId(id);
        List<com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Genre> genres = genreRepository.findAllById(genreIds);
        jeu.setGenres(genres);
        jeuRepository.save(jeu);
        return "redirect:/jeux/" + id;
    }

    @PostMapping("/{id}/supprimer")
    public String supprimerJeu(@PathVariable Long id) {
        jeuRepository.deleteById(id);
        return "redirect:/jeux";
    }
}
