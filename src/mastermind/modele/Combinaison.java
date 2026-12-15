package mastermind.modele;  // La classe est dans le package "modele" (la logique du jeu)

import java.util.Random; // Pour tirer des nombres au hasard

/** Quatre pions ordonnés. Valeur immuable : attributs private final. */

public class Combinaison {

public static final String COULEURS = "RBVJOM"; // Les 6 couleurs possibles (constante)
   private final String code; // Les 4 couleurs de cette combinaison, ex : "RBVJ"
// final : on ne peut plus la changer
   
// Constructeur : enregistre le code reçu (supposé déjà correct)
   public Combinaison(String code) {
        this.code = code;
    }

    // Getter : permet de lire le code
    public String getCode() {
        return code;
    }
    // Renvoie la couleur à une position (0, 1, 2 ou 3)
    public String couleurA(int position) {
        return String.valueOf(code.charAt(position));
    }

   // Nettoie ce que le joueur a tapé : " r b v j " devient "RBVJ"
    public static String normaliser(String saisie) {
        if (saisie == null) { // Rien du tout : on renvoie un texte vide
            return "";
        }
        return saisie.replace(" ", "").toUpperCase(); // Enlève les espaces et met en majuscules
    }

    // Vérifie que la saisie est correcte
    public static boolean estValide(String saisie) {
        String s = normaliser(saisie); // On nettoie d'abord
        if (s.length() != 4) {          // Il faut exactement 4 lettres
            return false;
        }
        for (int i = 0; i < 4; i++) { // On regarde chaque lettre
            if (COULEURS.indexOf(s.charAt(i)) == -1) {
                return false;
            }
        }
        return true;   // Toutes les vérifications sont passées
    
    }

 // Crée une combinaison secrète au hasard
    public static Combinaison tirer(Random hasard) {
        StringBuilder sb = new StringBuilder(); // Pour construire le texte lettre par lettre
        for (int i = 0; i < 4; i++) { // 4 tirages (une couleur peut revenir)
            sb.append(COULEURS.charAt(hasard.nextInt(COULEURS.length()))); // nextInt(6) donne 0 à 5
       
        }
        return new Combinaison(sb.toString()); // Crée l'objet avec les 4 lettres
    }
}
