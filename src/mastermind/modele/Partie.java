package mastermind.modele;

import java.util.ArrayList;

// Classe qui gère une partie de Mastermind : le code secret, les essais et l'état de la partie
public class Partie {

    // Nombre maximum d'essais autorisés pour trouver le code secret
    public static final int MAX_ESSAIS = 10;

    // Code secret à trouver pendant la partie
    private final Combinaison secret;

    // Liste qui conserve tous les essais du joueur
    private final ArrayList<Essai> essais;

    // État actuel de la partie : en cours, gagnée ou perdue
    private String etat;

    // Constructeur : initialise une nouvelle partie
    public Partie(Combinaison secret) {

        // Enregistre le code secret
        this.secret = secret;

        // Crée une liste vide pour enregistrer les essais
        this.essais = new ArrayList<>();

        // Définit l'état initial de la partie
        this.etat = "en cours";
    }

    // Permet au joueur de proposer une combinaison
    public boolean proposer(String saisie) {

        // Vérifie si la partie est terminée ou si la saisie n'est pas valide
        if (estTerminee() || !Combinaison.estValide(saisie)) {

            // Retourne faux si la proposition ne peut pas être acceptée
            return false;
        }

        // Nettoie et normalise la saisie du joueur puis crée une combinaison
        Combinaison proposition = new Combinaison(Combinaison.normaliser(saisie));

        // Compare la proposition du joueur avec le code secret
        Resultat resultat = Evaluateur.evaluer(secret, proposition);

        // Ajoute la proposition et son résultat dans l'historique des essais
        essais.add(new Essai(proposition, resultat));

        // Vérifie si le joueur a trouvé les 4 bonnes couleurs aux bonnes positions
        if (resultat.getBienPlaces() == 4) {

            // Si oui, la partie est gagnée
            etat = "gagnee";

        // Sinon, vérifie si le joueur a utilisé ses 10 essais
        } else if (getNombreEssais() == MAX_ESSAIS) {

            // Si oui, la partie est perdue
            etat = "perdue";
        }

        // Retourne vrai car la proposition a été acceptée
        return true;
    }

    // Retourne le nombre total d'essais effectués par le joueur
    public int getNombreEssais() {
        return essais.size();
    }

    // Retourne un essai précis dans l'historique grâce à son indice
    public Essai getEssai(int i) {
        return essais.get(i);
    }

    // Retourne l'état actuel de la partie
    public String getEtat() {
        return etat;
    }

    // Vérifie si la partie est terminée (gagnée ou perdue)
    public boolean estTerminee() {
        return "gagnee".equals(etat) || "perdue".equals(etat);
    }

    // Révèle le code secret uniquement lorsque la partie est terminée
    public String getSecretRevele() {

        // Si la partie est encore en cours, le code secret reste caché
        if (!estTerminee()) {
            return "? ? ? ?";
        }

        // Si la partie est terminée, retourne le véritable code secret
        return secret.getCode();
    }
}