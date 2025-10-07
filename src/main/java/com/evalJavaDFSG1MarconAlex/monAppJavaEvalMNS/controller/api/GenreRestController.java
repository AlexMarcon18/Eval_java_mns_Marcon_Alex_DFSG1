package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.controller.api;

import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Genre;
import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreRestController {

    @Autowired
    private GenreRepository genreRepository;

    @GetMapping
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    @GetMapping("/{id}")
    public Genre getGenreById(@PathVariable Long id) {
        return genreRepository.findById(id).orElse(null);
    }
}
