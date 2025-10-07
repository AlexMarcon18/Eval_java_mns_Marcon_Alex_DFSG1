package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.controller;

import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.JeuRepository;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private JeuRepository jeuRepository;

    @Autowired
    private GenreRepository genreRepository;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalJeux", jeuRepository.count());
        model.addAttribute("totalGenres", genreRepository.count());
        model.addAttribute("jeuxRecents", jeuRepository.findAll().stream()
                .sorted((j1, j2) -> j2.getDateSortie().compareTo(j1.getDateSortie()))
                .limit(3)
                .toList());
        return "index";
    }
}
