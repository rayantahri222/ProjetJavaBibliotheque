package com.bibliotheque;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Emprunt {
   private static DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private int id;
    private Livre livre;
    private Adherent adherent;
    private LocalDate dateEmprunt;
    private LocalDate dateRetour;
    private boolean retourne;

    // Crée un nouvel emprunt (date d'emprunt = aujourd'hui).
    public Emprunt(int id, Livre livre, Adherent adherent) {
        // Étape 1 : enregistrer l'ID de l'emprunt
        this.id = id;
        // Étape 2 : enregistrer le livre concerné
        this.livre = livre;
        // Étape 3 : enregistrer l'adhérent concerné
        this.adherent = adherent;
        // Étape 4 : définir la date d'emprunt (aujourd'hui)
        this.dateEmprunt = LocalDate.now();
        // Étape 5 : au début, il n'y a pas de date de retour
        this.dateRetour = null;
        // Étape 6 : au début, le livre n'est pas encore retourné
        this.retourne = false;
    }
// Marque le livre comme emprunté (donc non disponible).
    public void emprunter() {
        // Étape 1 : vérifier que le livre existe
        if (livre == null) return;
        // Étape 2 : vérifier que le livre est disponible
        if (!livre.isDisponible()) return;
        // Étape 3 : rendre le livre indisponible (car il est emprunté)
        livre.setDisponible(false);
        // Étape 4 : marquer l'emprunt comme "en cours"
        retourne = false;
    }

    // Retourne le livre : le rend disponible et fixe la date de retour.
    public void retourner() {
        // Étape 1 : vérifier que le livre existe
        if (livre == null) return;
        // Étape 2 : vérifier que le livre n'est pas déjà retourné
        if (retourne) return;
        // Étape 3 : rendre le livre disponible (car il revient à la bibliothèque)
        livre.setDisponible(true);
        // Étape 4 : enregistrer la date de retour (aujourd'hui)
        dateRetour = LocalDate.now();
        // Étape 5 : marquer l'emprunt comme terminé
        retourne = true;
    }

    // Renvoie l'identifiant de l'emprunt.
    public int getId() { return id; }
    // Renvoie le livre concerné.
    public Livre getLivre() { return livre; }
    
    // Renvoie l'adhérent concerné.
    
    public Adherent getAdherent() { return adherent; }
    // Renvoie la date d'emprunt.
    public LocalDate getDateEmprunt() { return dateEmprunt; }
    // Renvoie la date de retour (ou null si pas encore retourné).
    public LocalDate getDateRetour() { return dateRetour; }
    // Indique si l'emprunt est déjà retourné.
    public boolean isRetourne() { return retourne;}

    @Override
    // Affiche un résumé simple de l'emprunt (livre, adhérent, dates, statut).
    public String toString() {
        // Étape 1 : récupérer le titre du livre (ou ? si absent)
    	
        String titreLivre = (livre == null) ? "?" : livre.getTitre();
        // Étape 2 : récupérer le prénom et le nom de l'adhérent (ou ? si absent) 
        
        String prenomAdherent = (adherent == null) ? "?" : adherent.getPrenom();
        String nomAdherent = (adherent == null) ? "?" : adherent.getNom();

        // Étape 3 : formater la date d'emprunt
        
        String dateEmpruntStr = dateEmprunt.format(FORMAT_DATE);
        // Étape 4 : formater la date de retour (ou "Non retourné" si pas encore retourné)
        String dateRetourStr = (dateRetour == null) ? "Non retourné" : dateRetour.format(FORMAT_DATE);
        // Étape 5 : définir le statut (en cours / retourné)
        String statut = retourne ? "Retourné" : "En cours";

        // Étape 6 : construire le texte final
        return "Emprunt #" + id +
              " | Livre: " + titreLivre +
              " | Adhérent: " + prenomAdherent + " " + nomAdherent +
                
               " | Emprunté le: " + dateEmpruntStr +
                " | Retourné le: " + dateRetourStr +
                " | Statut: " + statut;
    }
   
    
}
