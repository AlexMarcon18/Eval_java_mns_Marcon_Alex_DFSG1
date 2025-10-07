package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.controller;

import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Genre;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/genres")
public class GenreController {

    @Autowired
    private GenreRepository genreRepository;

    @GetMapping
    public String listGenres(Model model) {
        model.addAttribute("genres", genreRepository.findAll());
        return "genres/list";
    }

    @GetMapping("/{id}")
    public String detailGenre(@PathVariable Long id, Model model) {
        Optional<Genre> genre = genreRepository.findById(id);
        if (genre.isPresent()) {
            model.addAttribute("genre", genre.get());
            return "genres/detail";
        } else {
            return "redirect:/genres";
        }
    }

    @GetMapping("/nouveau")
    public String nouveauGenre(Model model) {
        model.addAttribute("genre", new Genre());
        return "genres/form";
    }

    @PostMapping("/nouveau")
    public String creerGenre(@ModelAttribute Genre genre) {
        genreRepository.save(genre);
        return "redirect:/genres";
    }

    @GetMapping("/{id}/modifier")
    public String modifierGenre(@PathVariable Long id, Model model) {
        Optional<Genre> genre = genreRepository.findById(id);
        if (genre.isPresent()) {
            model.addAttribute("genre", genre.get());
            return "genres/form";
        } else {
            return "redirect:/genres";
        }
    }

    @PostMapping("/{id}/modifier")
    public String sauvegarderGenre(@PathVariable Long id, @ModelAttribute Genre genre) {
        genre.setId(id);
        genreRepository.save(genre);
        return "redirect:/genres/" + id;
    }

    @PostMapping("/{id}/supprimer")
    public String supprimerGenre(@PathVariable Long id) {
        genreRepository.deleteById(id);
        return "redirect:/genres";
    }
}
