package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.controller.api;

import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Jeu;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.JeuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jeux")
public class JeuRestController {

    @Autowired
    private JeuRepository jeuRepository;

    @GetMapping
    public List<Jeu> getAllJeux() {
        return jeuRepository.findAll();
    }

    @GetMapping("/{id}")
    public Jeu getJeuById(@PathVariable Long id) {
        return jeuRepository.findById(id).orElse(null);
    }

    @GetMapping("/statut/{statut}")
    public List<Jeu> getJeuxByStatut(@PathVariable String statut) {
        return jeuRepository.findByStatut(statut);
    }

    @GetMapping("/genre/{genreNom}")
    public List<Jeu> getJeuxByGenre(@PathVariable String genreNom) {
        return jeuRepository.findByGenreNom(genreNom);
    }
}
