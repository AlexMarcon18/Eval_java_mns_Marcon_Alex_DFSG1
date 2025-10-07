package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository;

import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {

    Genre findByNom(String nom);
}
