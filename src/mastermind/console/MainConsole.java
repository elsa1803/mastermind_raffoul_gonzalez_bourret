// projet final réalisé par Elsa Gonzalez, Edmond Raffoul et Hortense Bourret

package mastermind.console;
 

// explication : importation des classes necessaires au fonctionnement du jeu 


import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;

public class MainConsole {

//permet d'afficher une ligne plateau du jeu 
    static void afficherLigne(int numero, Essai essai) {
        StringBuilder prop = new StringBuilder();
        String bp = "-";
        String mp = "-";
        
        // affichage des quatres couleurs de la propositions 
        // si aucun essai effectuée on affiche des points 
        
        for (int i = 0; i < 4; i++) {
            prop.append(essai == null ? "." : essai.getProposition().couleurA(i));
            if (i < 3) prop.append(' ');
        }
        // recuperation du nombre de pions bien placé et mal placé 
        if (essai != null) {
            bp = String.valueOf(essai.getResultat().getBienPlaces());
            mp = String.valueOf(essai.getResultat().getMalPlaces());
        }
        
        //affichage de la ligne avec les resultat de l'essai
        
        System.out.printf("%-6d %-12s %-3s %-3s%n", numero, prop, bp, mp);
    }
// permet d'afficher l'ensemble du plateau dans la console
    
    public static void afficherPlateau(Partie partie) {
        System.out.printf("%-6s %-12s %-3s %-3s%n", "Essai", "Proposition", "BP", "MP");
        
//parcours de toute les lignes du plateau 
        
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            afficherLigne(i + 1, i < partie.getNombreEssais() ? partie.getEssai(i) : null);
        }
    }

    //verification de l'activation du mode demonstration 
    private static boolean estDemo(String[] args) {
        if (args.length == 0) return false;
        String a = args[0];
        return a.equals("-demo") || a.equals("--demo") || a.equals("\u2013demo");
    }
    
// Méthode principale permettant de lancer le jeu
    public static void main(String[] args) {
        
// Création d'une combinaison secrète fixe en mode démo
 // Sinon, la combinaison est générée aléatoirement
        
        Combinaison secret = estDemo(args) ? new Combinaison("RBRV")
                : Combinaison.tirer(new Random());
        
// Création d'une nouvelle partie
        Partie partie = new Partie(secret);
        
// Permet de récupérer les saisies du joueur       
        Scanner clavier = new Scanner(System.in);
        
// Boucle principale du jeu

        while (true) {
            System.out.println();
            
// Affichage du plateau et du nombre d'essais utilisés
            afficherPlateau(partie);
            System.out.println("Essais utilisés : " + partie.getNombreEssais() + " / " + Partie.MAX_ESSAIS);

// Vérification si la partie est terminée

            if (partie.estTerminee()) {
                
 // Affichage du message de victoire ou de défaite
                if ("gagnee".equals(partie.getEtat())) {
                    System.out.println("Victoire en " + partie.getNombreEssais() + " essai(s) !");
                } else {
                    System.out.println("Perdu : les " + Partie.MAX_ESSAIS + " essais sont épuisés.");
                }
                
 // Révélation de la combinaison secrète
 
                System.out.println("Secret : " + partie.getSecretRevele());
 // Sortie de la boucle principale
                break;
            }
// Affichage des couleurs disponibles
            System.out.println("Couleurs : R B V J O M");
            System.out.print("Entrez quatre couleurs : ");
            
// Arrêt du jeu si l'entrée clavier est fermée
            if (!clavier.hasNextLine()) {      
                System.out.println();
                break;
            }
// Récupération de la proposition du joueur
            String saisie = clavier.nextLine();
           
// Vérification de la validité de la proposition
// Si elle est incorrecte, on affiche un message d'erreur
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
        clavier.close();
    }
}
