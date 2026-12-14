package mastermind.modele;

/** Calcul des bien placés (BP) et mal placés (MP). Aucun état conservé. */
public class Evaluateur {

    // Méthode qui compare la combinaison secrète avec la proposition du joueur
    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {

        // Initialise le nombre de bien placés à 0
        int bienPlaces = 0;

        // Initialise le nombre de mal placés à 0
        int malPlaces = 0;

        // Tableau qui compte le nombre de couleurs restantes dans le secret
        int[] resteSecret = new int[Combinaison.COULEURS.length()];

        // Tableau qui compte le nombre de couleurs restantes dans la proposition
        int[] resteProposition = new int[Combinaison.COULEURS.length()];

        // Première étape : on compare les couleurs position par position
        for (int i = 0; i < 4; i++) {

            // Récupère la couleur du secret à la position i
            String s = secret.couleurA(i);

            // Récupère la couleur proposée à la position i
            String p = proposition.couleurA(i);

            // Vérifie si les deux couleurs sont identiques
            if (s.equals(p)) {

                // Si elles sont identiques, on ajoute un bien placé
                bienPlaces++;

            } else {

                // Sinon, on ajoute la couleur aux couleurs restantes du secret
                resteSecret[Combinaison.COULEURS.indexOf(s)]++;

                // On ajoute également la couleur aux couleurs restantes de la proposition
                resteProposition[Combinaison.COULEURS.indexOf(p)]++;
            }
        }

        // Deuxième étape : on compare les couleurs restantes pour trouver les mal placés
        for (int c = 0; c < resteSecret.length; c++) {

            // On prend le plus petit nombre entre les deux tableaux
            // Cela évite de compter plusieurs fois une même couleur
            malPlaces += Math.min(resteSecret[c], resteProposition[c]);
        }

        // Retourne le résultat avec le nombre de bien placés et de mal placés
        return new Resultat(bienPlaces, malPlaces);
    }
}