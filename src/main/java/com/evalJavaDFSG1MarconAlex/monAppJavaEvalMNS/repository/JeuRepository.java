package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.repository;

import com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model.Jeu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JeuRepository extends JpaRepository<Jeu, Long> {

    List<Jeu> findByStatut(String statut);

    List<Jeu> findByPlateforme(String plateforme);

    @Query("SELECT j FROM Jeu j JOIN j.genres g WHERE g.nom = :genreNom")
    List<Jeu> findByGenreNom(@Param("genreNom") String genreNom);

    @Query("SELECT j FROM Jeu j WHERE j.titre LIKE %:titre%")
    List<Jeu> findByTitreContaining(@Param("titre") String titre);
}
