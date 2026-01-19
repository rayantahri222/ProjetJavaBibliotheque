package com.bibliotheque;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class GestionAdherents {
    private List<Adherent> listeAdherents;
    private int dernierId = 1;

    public GestionAdherents() {
        this.listeAdherents = new ArrayList<>();
    }

    public void ajouterAdherent(Adherent a) {
        listeAdherents.add(a);
        // Garde un ID automatique cohérent même si on ajoute des adhérents "à la main" (ex: données d'exemple)
        if (a != null && a.getId() >= dernierId) {
            dernierId = a.getId() + 1;
        }
        System.out.println(" Adhérent ajouté avec succès !");
    }

    public void supprimerAdherent(int id) {
        boolean trouve = listeAdherents.removeIf(a -> a.getId() == id);
        if (trouve) {
            System.out.println(" Adhérent supprimé.");
        } else {
            System.out.println(" Aucun adhérent trouvé avec l'ID : " + id);
        }
    }

    public void afficherAdherents() {
        if (listeAdherents.isEmpty()) {
            System.out.println(" Aucun adhérent enregistré.");
        } else {
            System.out.println("\n--- LISTE DES ADHÉRENTS ---");
            for (Adherent a : listeAdherents) {
                System.out.println(a);
            }
        }
    }

    public Adherent trouverParId(int id) {
        for (Adherent a : listeAdherents) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    
    public Adherent rechercherAdherent(int id) {
        return trouverParId(id);
    }

    public List<Adherent> getAdherents() {
        return listeAdherents;
    }

    public int getNombreAdherents() {
        return listeAdherents.size();
    }

  
    public void ajouterAdherentInteractif(Scanner scanner) {
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();
        System.out.print("Email : ");
        String email = scanner.nextLine();
        Adherent a = new Adherent(dernierId++, nom, prenom, email);
        ajouterAdherent(a);
    }

   
    public void supprimerAdherentInteractif(Scanner scanner) {
        afficherAdherents();
        System.out.print("\nID de l'adhérent à supprimer : ");
        int id = lireEntier(scanner);
        supprimerAdherent(id);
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
