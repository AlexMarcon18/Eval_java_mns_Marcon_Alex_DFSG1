package com.evalJavaDFSG1MarconAlex.monAppJavaEvalMNS.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jeux")
public class Jeu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(length = 1000)
    private String description;

    private String developpeur;
    private String editeur;
    private LocalDate dateSortie;
    private String plateforme;
    private Double note;
    private String statut; // "À jouer", "En cours", "Terminé", "Abandonné"
    private Integer tempsJeu; // en heures

    @ManyToMany
    @JoinTable(name = "jeu_genre", joinColumns = @JoinColumn(name = "jeu_id"), inverseJoinColumns = @JoinColumn(name = "genre_id"))
    private List<Genre> genres = new ArrayList<>();

    public Jeu() {
    }

    public Jeu(String titre, String description, String developpeur, String editeur,
            LocalDate dateSortie, String plateforme, String statut) {
        this.titre = titre;
        this.description = description;
        this.developpeur = developpeur;
        this.editeur = editeur;
        this.dateSortie = dateSortie;
        this.plateforme = plateforme;
        this.statut = statut;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDeveloppeur() {
        return developpeur;
    }

    public void setDeveloppeur(String developpeur) {
        this.developpeur = developpeur;
    }

    public String getEditeur() {
        return editeur;
    }

    public void setEditeur(String editeur) {
        this.editeur = editeur;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }

    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
    }

    public String getPlateforme() {
        return plateforme;
    }

    public void setPlateforme(String plateforme) {
        this.plateforme = plateforme;
    }

    public Double getNote() {
        return note;
    }

    public void setNote(Double note) {
        this.note = note;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Integer getTempsJeu() {
        return tempsJeu;
    }

    public void setTempsJeu(Integer tempsJeu) {
        this.tempsJeu = tempsJeu;
    }

    public List<Genre> getGenres() {
        return genres;
    }

    public void setGenres(List<Genre> genres) {
        this.genres = genres;
    }
}
