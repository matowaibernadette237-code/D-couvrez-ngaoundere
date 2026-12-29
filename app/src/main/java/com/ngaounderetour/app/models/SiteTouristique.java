package com.ngaounderetour.app.models;

public class SiteTouristique {

    // Attributs
    private int id;
    private String nom;
    private String description;
    private String localisation;
    private int image;
    private String activites;
    private String horaires;

    // Constructeur
    public SiteTouristique(int id, String nom, String description,
                           String localisation, int image,
                           String activites, String horaires) {

        this.id = id;
        this.nom = nom;
        this.description = description;
        this.localisation = localisation;
        this.image = image;
        this.activites = activites;
        this.horaires = horaires;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getActivites() {
        return activites;
    }

    public void setActivites(String activites) {
        this.activites = activites;
    }

    public String getHoraires() {
        return horaires;
    }

    public void setHoraires(String horaires) {
        this.horaires = horaires;
    }
}