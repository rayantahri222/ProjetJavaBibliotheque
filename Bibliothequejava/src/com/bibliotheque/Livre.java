package com.bibliotheque;


public class Livre {
    private final int id;
    private String titre;
    private String auteur;
    private int annee;
    private boolean disponibilite;

    
    public Livre(int id, String titre, String auteur, int annee, boolean disponibilite) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponibilite = disponibilite;
    }

    
    public Livre(int id, String titre, String auteur, int annee) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponibilite = true; // Par défaut, un livre est disponible
    }

    
    public int getid() {
        return id;
    }

    public String gettitre() {
        return titre;
    }

    public String getauteur() {
        return auteur;
    }

    public int getannee() {
        return annee;
    }

    public boolean isdisponible() {
        return disponibilite;
    }

    public void settitre(String titre) {
        this.titre = titre;
    }

    public void setauteur(String auteur) {
        this.auteur = auteur;
    }

    public void setannee(int annee) {
        this.annee = annee;
    }

    public void setdisponible(boolean disponibilite) {
        this.disponibilite = disponibilite;
    }

    public void afficherLivres() {
        System.out.println("ID: " + id);
        System.out.println("Titre: " + titre);
        System.out.println("Auteur: " + auteur);
        System.out.println("Année: " + annee);
        System.out.println("Disponible: " + (disponibilite ? "Oui" : "Non"));
        System.out.println("----------------------");
    }

    
    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public boolean isDisponible() {
        return disponibilite;
    }

    public void setDisponible(boolean disponible) {
        this.disponibilite = disponible;
    }

    @Override
    public String toString() {
        String statut = disponibilite ? "Disponible" : "Emprunté";
        return String.format("ID: %d | %s - %s (%d) | %s", 
            id, titre, auteur, annee, statut);
    }
}
