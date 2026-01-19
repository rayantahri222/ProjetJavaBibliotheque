package com.bibliotheque;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        // Étape 1 : créer les gestionnaires (données en mémoire)
        GestionLivres gestionLivres = new GestionLivres();
        GestionAdherents gestionAdherents = new GestionAdherents();
        GestionEmprunts gestionEmprunts = new GestionEmprunts(gestionLivres, gestionAdherents);

        // Étape 2 : ouvrir le scanner pour lire au clavier
        Scanner scanner = new Scanner(System.in);
        try {
            // Étape 3 : ajouter quelques données d'exemple (livres + adhérents)
            initialiserDonneesExemple(gestionLivres, gestionAdherents); // initialiserDonneesExemple() (classe: Main)

            // Étape 4 : message d'accueil
            System.out.println("=== SYSTÈME DE GESTION DE BIBLIOTHÈQUE ===");

            // Étape 5 : boucle principale (menu)
            while (true) {
                // Étape 6 : afficher le menu principal
                afficherMenuPrincipal(); // afficherMenuPrincipal() (classe: Main)

                // Étape 7 : lire le choix de l'utilisateur
                int choix = lireChoix(scanner); // lireChoix() (classe: Main) + scanner (créé dans main: new Scanner(System.in))

                // Étape 8 : exécuter l'action correspondant au choix
                switch (choix) {
                    case 1:
                        menuGestionLivres(scanner, gestionLivres); // menuGestionLivres() (classe: Main) + gestionLivres (créé dans main: new GestionLivres())
                        break;
                    case 2:
                        menuGestionAdherents(scanner, gestionAdherents); // menuGestionAdherents() (classe: Main) + gestionAdherents (créé dans main: new GestionAdherents())
                        break;
                    case 3:
                        menuGestionEmprunts(scanner, gestionEmprunts); // menuGestionEmprunts() (classe: Main) + gestionEmprunts (créé dans main: new GestionEmprunts(...))
                        break;
                    case 4:
                        afficherStatistiques(gestionLivres, gestionAdherents, gestionEmprunts); // afficherStatistiques() (classe: Main)
                        break;
                    case 0:
                        // Étape 9 : quitter le programme
                        System.out.println("\nMerci d'avoir utilisé le système !");
                        return;
                    default:
                        System.out.println("✗ Choix invalide.");
                }

                // Étape 10 : petite pause avant de réafficher le menu principal
                pause(scanner); // pause() (classe: Main) + scanner (créé dans main: new Scanner(System.in))
            }
        } finally {
            // Étape finale : fermer le scanner proprement
            scanner.close(); // Scanner.close() (objet scanner créé dans main: new Scanner(System.in))
        }
    }

    // ===================== INITIALISATION =====================

    // Ajoute quelques livres et adhérents de test (pour démarrer rapidement).
    private static void initialiserDonneesExemple(GestionLivres gestionLivres, GestionAdherents gestionAdherents) {
        // Étape 1 : ajouter des livres
        gestionLivres.ajouterLivre(new Livre(1, "Le Petit Prince", "Antoine de Saint-Exupéry", 1943)); // GestionLivres.ajouterLivre() (classe: GestionLivres) - objet gestionLivres créé dans main
        gestionLivres.ajouterLivre(new Livre(2, "1984", "George Orwell", 1949)); // GestionLivres.ajouterLivre() (classe: GestionLivres) - objet gestionLivres créé dans main
        gestionLivres.ajouterLivre(new Livre(3, "L'Étranger", "Albert Camus", 1942)); // GestionLivres.ajouterLivre() (classe: GestionLivres) - objet gestionLivres créé dans main

        // Étape 2 : ajouter des adhérents
        gestionAdherents.ajouterAdherent(new Adherent(1, "Rayan", "Tahri", "rayan@email.com")); 
        gestionAdherents.ajouterAdherent(new Adherent(2, "Yassin", "Elafia", "yassinn@email.com")); 
        gestionAdherents.ajouterAdherent(new Adherent(3, "Imane", "Tahri", "imane@email.com")); 
    
    }

    // ===================== MENUS =====================

    // Affiche le menu principal.
    private static void afficherMenuPrincipal() {
        // Étape 1 : afficher les options
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Gestion des Livres");
        System.out.println("2. Gestion des Adhérents");
        System.out.println("3. Gestion des Emprunts");
        System.out.println("4. Statistiques");
        System.out.println("0. Quitter");

        // Étape 2 : demander le choix
        System.out.print("Votre choix : ");
    }

    // Menu "Livres" : ajouter, modifier, supprimer, afficher.
    private static void menuGestionLivres(Scanner scanner, GestionLivres gestionLivres) {
        // Étape 1 : boucle du sous-menu
        while (true) {
            // Étape 2 : afficher le sous-menu
            System.out.println("\n--- GESTION DES LIVRES ---");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Modifier un livre");
            System.out.println("3. Supprimer un livre");
            System.out.println("4. Afficher tous les livres");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            // Étape 3 : lire le choix
            int choix = lireChoix(scanner); // lireChoix() (classe: Main) + scanner (créé dans main)

            // Étape 4 : exécuter l'action
            switch (choix) {
                case 1:
                    gestionLivres.ajouterLivreInteractif(scanner); // GestionLivres.ajouterLivreInteractif() (classe: GestionLivres) - objet gestionLivres créé dans main
                    break;
                case 2:
                    gestionLivres.modifierLivreInteractif(scanner); // GestionLivres.modifierLivreInteractif() (classe: GestionLivres) - objet gestionLivres créé dans main
                    break;
                case 3:
                    gestionLivres.supprimerLivreInteractif(scanner); // GestionLivres.supprimerLivreInteractif() (classe: GestionLivres) - objet gestionLivres créé dans main
                    break;
                case 4:
                    gestionLivres.afficherLivres(); // GestionLivres.afficherLivres() (classe: GestionLivres) - objet gestionLivres créé dans main
                    break;
                case 0:
                    // Étape 5 : retour au menu principal
                    return;
                default:
                    System.out.println("✗ Choix invalide.");
            }
        }
    }

    // Menu "Adhérents" : ajouter, supprimer, afficher.
    private static void menuGestionAdherents(Scanner scanner, GestionAdherents gestionAdherents) {
        // Étape 1 : boucle du sous-menu
        while (true) {
            // Étape 2 : afficher le sous-menu
            System.out.println("\n--- GESTION DES ADHÉRENTS ---");
            System.out.println("1. Ajouter un adhérent");
            System.out.println("2. Supprimer un adhérent");
            System.out.println("3. Afficher tous les adhérents");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            // Étape 3 : lire le choix
            int choix = lireChoix(scanner); // lireChoix() (classe: Main) + scanner (créé dans main)

            // Étape 4 : exécuter l'action
            switch (choix) {
                case 1:
                    gestionAdherents.ajouterAdherentInteractif(scanner); // GestionAdherents.ajouterAdherentInteractif() (classe: GestionAdherents) - objet gestionAdherents créé dans main
                    break;
                case 2:
                    gestionAdherents.supprimerAdherentInteractif(scanner); // GestionAdherents.supprimerAdherentInteractif() (classe: GestionAdherents) - objet gestionAdherents créé dans main
                    break;
                case 3:
                    gestionAdherents.afficherAdherents(); // GestionAdherents.afficherAdherents() (classe: GestionAdherents) - objet gestionAdherents créé dans main
                    break;
                case 0:
                    // Étape 5 : retour au menu principal
                    return;
                default:
                    System.out.println("✗ Choix invalide.");
            }
        }
    }

    // Menu "Emprunts" : emprunter, retourner, afficher.
    private static void menuGestionEmprunts(Scanner scanner, GestionEmprunts gestionEmprunts) {
        // Étape 1 : boucle du sous-menu
        while (true) {
            // Étape 2 : afficher le sous-menu
            System.out.println("\n--- GESTION DES EMPRUNTS ---");
            System.out.println("1. Emprunter un livre");
            System.out.println("2. Retourner un livre");
            System.out.println("3. Afficher tous les emprunts");
            System.out.println("4. Afficher les emprunts en cours");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            // Étape 3 : lire le choix
            int choix = lireChoix(scanner); // lireChoix() (classe: Main) + scanner (créé dans main)

            // Étape 4 : exécuter l'action
            switch (choix) {
                case 1:
                    gestionEmprunts.emprunterLivreInteractif(scanner); // GestionEmprunts.emprunterLivreInteractif() (classe: GestionEmprunts) - objet gestionEmprunts créé dans main
                    break;
                case 2:
                    gestionEmprunts.retournerLivreInteractif(scanner); // GestionEmprunts.retournerLivreInteractif() (classe: GestionEmprunts) - objet gestionEmprunts créé dans main
                    break;
                case 3:
                    gestionEmprunts.afficherEmprunts(); // GestionEmprunts.afficherEmprunts() (classe: GestionEmprunts) - objet gestionEmprunts créé dans main
                    break;
                case 4:
                    gestionEmprunts.afficherEmpruntsEnCours(); // GestionEmprunts.afficherEmpruntsEnCours() (classe: GestionEmprunts) - objet gestionEmprunts créé dans main
                    break;
                case 0:
                    // Étape 5 : retour au menu principal
                    return;
                default:
                    System.out.println("✗ Choix invalide.");
            }
        }
    }

    // ===================== STATISTIQUES =====================

    // Affiche quelques statistiques simples sur la bibliothèque.
    private static void afficherStatistiques(
            GestionLivres gestionLivres,
            GestionAdherents gestionAdherents,
            GestionEmprunts gestionEmprunts
    ) {
        // Étape 1 : afficher le titre
        System.out.println("\n--- STATISTIQUES ---");

        // Étape 2 : stats livres
        System.out.println("\nLIVRES :");
        System.out.println("Total : " + gestionLivres.getNombreLivres()); // GestionLivres.getNombreLivres() (classe: GestionLivres) - objet gestionLivres créé dans main
        System.out.println("Disponibles : " + gestionLivres.getNombreLivresDisponibles()); // GestionLivres.getNombreLivresDisponibles() (classe: GestionLivres) - objet gestionLivres créé dans main
        System.out.println("Empruntés : " + gestionLivres.getNombreLivresEmpruntes()); // GestionLivres.getNombreLivresEmpruntes() (classe: GestionLivres) - objet gestionLivres créé dans main

        // Étape 3 : stats adhérents
        System.out.println("\nADHÉRENTS :");
        System.out.println("Total : " + gestionAdherents.getNombreAdherents()); // GestionAdherents.getNombreAdherents() (classe: GestionAdherents) - objet gestionAdherents créé dans main

        // Étape 4 : stats emprunts
        int totalEmprunts = gestionEmprunts.getNombreEmprunts(); // GestionEmprunts.getNombreEmprunts() (classe: GestionEmprunts) - objet gestionEmprunts créé dans main
        int empruntsEnCours = gestionEmprunts.getNombreEmpruntsEnCours(); // GestionEmprunts.getNombreEmpruntsEnCours() (classe: GestionEmprunts) - objet gestionEmprunts créé dans main
        System.out.println("\nEMPRUNTS :");
        System.out.println("Total : " + totalEmprunts);
        System.out.println("En cours : " + empruntsEnCours);
        System.out.println("Retournés : " + (totalEmprunts - empruntsEnCours));
    }

    // ===================== UTILITAIRES =====================

    // Lit un entier (choix menu). Si la saisie est invalide, renvoie -1
    private static int lireChoix(Scanner scanner) {
        // Étape 1 : lire la ligne
        String ligne = scanner.nextLine();

        // Étape 2 : convertir en nombre
        try {
            return Integer.parseInt(ligne);
        } catch (Exception e) {
            return -1;
        }
    }

    // Fait une pause pour laisser l'utilisateur lire l'écran
    private static void pause(Scanner scanner) {
        // Étape 1 : afficher le message
        System.out.println("\nAppuyez sur Entrée pour continuer...");
        // Étape 2 : attendre Entrée
        scanner.nextLine(); // Scanner.nextLine() (objet scanner créé dans main: new Scanner(System.in))
    }
}
