package com.bibliotheque;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class GestionLivres {
    private ArrayList<Livre> livres;
    private int dernierId;

    
    public GestionLivres() {
        this.livres = new ArrayList<>();
        this.dernierId = 1;
    }

   
    
    
    public void ajouterLivre(Livre livre) {
        livres.add(livre);
        System.out.println("livre ajouter avec succee");
    }

   
    public void supprimerLivre(int id) {
        livres.removeIf(l -> l.getid() == id);
        System.out.println("livre supprimer !");
    }

   
    public void modifierLivre(int id, String titre, String auteur, int annee, boolean disponibilite) {
        for (Livre l : livres) {
            if (l.getid() == id) {
                l.settitre(titre);
                l.setauteur(auteur);
                l.setannee(annee);
                l.setdisponible(disponibilite);
                System.out.println("livres a ete modifier !");
                return;
            }
        }
    }

   
    public void afficherLivre() {
        for (Livre l : livres) {
            l.afficherLivres();
        }
    }

    public void modifierLivre(int id, String titre, String auteur, int annee) {
        for (Livre livre : livres) {
            if (livre.getId() == id) {
                livre.setTitre(titre);
                livre.setAuteur(auteur);
                livre.setAnnee(annee);
                System.out.println("✓ Livre modifié avec succès : " + livre);
                return;
            }
        }
        System.out.println("✗ Livre non trouvé avec l'ID : " + id);
    }

    
    public void afficherLivres() {
        if (livres.isEmpty()) {
            System.out.println("Aucun livre dans la bibliothèque.");
            return;
        }
        System.out.println("\n=== LISTE DES LIVRES ===");
        for (Livre livre : livres) {
            System.out.println(livre);
        }
    }

  
    public Livre rechercherLivre(int id) {
        for (Livre livre : livres) {
            if (livre.getId() == id) {
                return livre;
            }
        }
        return null;
    }

  
    public List<Livre> getLivres() {
        return livres;
    }

   
    public int getNombreLivres() {
        return livres.size();
    }

   
    public int getNombreLivresDisponibles() {
        int count = 0;
        for (Livre livre : livres) {
            if (livre.isDisponible()) {
                count++;
            }
        }
        return count;
    }

  
    public int getNombreLivresEmpruntes() {
        return getNombreLivres() - getNombreLivresDisponibles();
    }

   
    public void ajouterLivreInteractif(Scanner scanner) {
        System.out.print("Titre du livre : ");
        String titre = scanner.nextLine();
        System.out.print("Auteur : ");
        String auteur = scanner.nextLine();
        System.out.print("Année de publication : ");
        int annee = lireEntier(scanner);
        Livre livre = new Livre(dernierId++, titre, auteur, annee);
        ajouterLivre(livre);
    }

  
    public void modifierLivreInteractif(Scanner scanner) {
        afficherLivres();
        System.out.print("\nID du livre à modifier : ");
        int id = lireEntier(scanner);
        System.out.print("Nouveau titre : ");
        String titre = scanner.nextLine();
        System.out.print("Nouvel auteur : ");
        String auteur = scanner.nextLine();
        System.out.print("Nouvelle année : ");
        int annee = lireEntier(scanner);
        modifierLivre(id, titre, auteur, annee);
    }

   
    public void supprimerLivreInteractif(Scanner scanner) {
        afficherLivres();
        System.out.print("\nID du livre à supprimer : ");
        int id = lireEntier(scanner);
        supprimerLivre(id);
    }

   
    private int lireEntier(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("✗ Veuillez entrer un nombre valide.");
            return lireEntier(scanner);
        }
    }
}
