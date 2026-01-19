package com.bibliotheque;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class GestionEmprunts {

    private List<Emprunt> emprunts = new ArrayList<>();
    private GestionLivres gestionLivres;
    private GestionAdherents gestionAdherents;
    private int prochainId = 1;

    // Initialise la gestion des emprunts (avec accès aux livres et aux adhérents).
    public GestionEmprunts(GestionLivres gestionLivres, GestionAdherents gestionAdherents) {
        // Étape 1 : garder un accès à la gestion des livres
        this.gestionLivres = gestionLivres;
        // Étape 2 : garder un accès à la gestion des adhérents
        this.gestionAdherents = gestionAdherents;
    }

    // Emprunte un livre si le livre et l'adhérent existent et si le livre est disponible.
    public void emprunterLivre(int idLivre, int idAdherent) {
        // Étape 1 : chercher le livre par son ID
        Livre livre = gestionLivres.rechercherLivre(idLivre);
        // Étape 2 : chercher l'adhérent par son ID
        Adherent adherent = gestionAdherents.rechercherAdherent(idAdherent);

        // Étape 3 : vérifier que le livre existe
        if (livre == null) {
            System.out.println("✗ Livre introuvable.");
            return;
        }

        // Étape 4 : vérifier que l'adhérent existe
        if (adherent == null) {
            System.out.println("✗ Adhérent introuvable.");
            return;
        }

        // Étape 5 : vérifier que le livre est disponible
        if (!livre.isDisponible()) {
            System.out.println("✗ Livre déjà emprunté.");
            return;
        }

        // Étape 6 : créer un nouvel emprunt (avec un ID automatique)
        Emprunt emprunt = new Emprunt(prochainId++, livre, adherent);
        // Étape 7 : appliquer l'emprunt (le livre devient indisponible)
        emprunt.emprunter();
        // Étape 8 : enregistrer l'emprunt dans la liste
        emprunts.add(emprunt);

        // Étape 9 : afficher un message de confirmation
        System.out.println("✓ " + adherent.getPrenom() + " a emprunté \"" + livre.getTitre() + "\".");
    }

    // Version interactive : demande les IDs puis lance l'emprunt.
    public void emprunterLivreInteractif(Scanner scanner) {
        // Étape 1 : afficher la liste des livres
        gestionLivres.afficherLivres();
        // Étape 2 : demander l'ID du livre
        System.out.print("ID du livre à emprunter : ");
        // Étape 3 : lire l'ID du livre
        int idLivre = lireInt(scanner);

        // Étape 4 : afficher la liste des adhérents
        gestionAdherents.afficherAdherents();
        // Étape 5 : demander l'ID de l'adhérent
        System.out.print("ID de l'adhérent : ");
        // Étape 6 : lire l'ID de l'adhérent
        int idAdherent = lireInt(scanner);

        // Étape 7 : lancer l'emprunt avec les IDs choisis
        emprunterLivre(idLivre, idAdherent);
    }

    // Retourne un livre à partir de l'ID de l'emprunt.
    public void retournerLivre(int idEmprunt) {
        // Étape 1 : retrouver l'emprunt dans la liste
        Emprunt emprunt = trouverEmprunt(idEmprunt);

        // Étape 2 : vérifier que l'emprunt existe
        if (emprunt == null) {
            System.out.println("✗ Emprunt introuvable.");
            return;
        }

        // Étape 3 : vérifier que l'emprunt n'est pas déjà retourné
        if (emprunt.isRetourne()) {
            System.out.println("✗ Livre déjà retourné.");
            return;
        }

        // Étape 4 : retourner le livre (il redevient disponible)
        emprunt.retourner();
        // Étape 5 : afficher un message de confirmation
        System.out.println(
                "✓ Livre \"" + emprunt.getLivre().getTitre() + "\" retourné par " + emprunt.getAdherent().getPrenom() + "."
        );
    }

    // Version interactive : affiche les emprunts en cours puis demande l'ID à retourner.
    public void retournerLivreInteractif(Scanner scanner) {
        // Étape 1 : afficher les emprunts en cours
        afficherEmpruntsEnCours();
        // Étape 2 : demander l'ID de l'emprunt à retourner
        System.out.print("ID de l'emprunt à retourner : ");
        // Étape 3 : lire l'ID saisi
        int id = lireInt(scanner);
        // Étape 4 : retourner le livre correspondant
        retournerLivre(id);
    }

    // Affiche tous les emprunts (retournés + en cours).
    public void afficherEmprunts() {
        // Étape 1 : vérifier si la liste est vide
        if (emprunts.isEmpty()) {
            System.out.println("Aucun emprunt.");
            return;
        }

        // Étape 2 : afficher chaque emprunt
        for (Emprunt e : emprunts) {
            System.out.println(e);
        }
    }

    // Affiche uniquement les emprunts qui ne sont pas encore retournés.
    public void afficherEmpruntsEnCours() {
        // Étape 1 : variable pour savoir si on a affiché au moins un emprunt
        boolean auMoinsUn = false;

        // Étape 2 : parcourir tous les emprunts
        for (Emprunt e : emprunts) {
            // Étape 3 : ignorer ceux qui sont déjà retournés
            if (e.isRetourne()) {
                continue;
            }
            // Étape 4 : afficher l'emprunt en cours
            System.out.println(e);
            // Étape 5 : indiquer qu'on en a trouvé au moins un
            auMoinsUn = true;
        }

        // Étape 6 : si aucun emprunt en cours, afficher un message
        if (!auMoinsUn) {
            System.out.println("Aucun emprunt en cours.");
        }
    }

    // Renvoie le nombre total d'emprunts.
    public int getNombreEmprunts() {
        // Étape unique : retourner la taille de la liste
        return emprunts.size();
    }

    // Renvoie le nombre d'emprunts en cours (non retournés).
    public int getNombreEmpruntsEnCours() {
        // Étape 1 : compteur
        int count = 0;
        // Étape 2 : parcourir la liste
        for (Emprunt e : emprunts) {
            // Étape 3 : compter seulement ceux qui ne sont pas retournés
            if (!e.isRetourne()) {
                count++;
            }
        }
        // Étape 4 : renvoyer le résultat
        return count;
    }

    // Recherche un emprunt par son ID (ou null si introuvable).
    private Emprunt trouverEmprunt(int id) {
        // Étape 1 : parcourir les emprunts
        for (Emprunt e : emprunts) {
            // Étape 2 : si l'ID correspond, on le renvoie
            if (e.getId() == id) {
                return e;
            }
        }
        // Étape 3 : sinon, introuvable
        return null;
    }

    // Lit un entier au clavier, et redemande tant que la saisie est invalide.
    private int lireInt(Scanner scanner) {
        // Étape 1 : boucle infinie jusqu'à une saisie correcte
        while (true) {
            try {
                // Étape 2 : lire la ligne et la convertir en nombre
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                // Étape 3 : si erreur, redemander
                System.out.print("Nombre invalide, recommence : ");
            }
        }
    }
}
