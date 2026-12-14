package mastermind.modele;

import java.util.Random;

// Classe qui permet de tester le fonctionnement des différents jalons du projet
public class Verification {

    // Méthode qui compare deux combinaisons et affiche le nombre de BP et de MP
    private static void eval(String s, String p) {

        // Calcule le résultat de la comparaison entre le secret et la proposition
        Resultat r = Evaluateur.evaluer(new Combinaison(s), new Combinaison(p));

        // Affiche les deux combinaisons ainsi que le nombre de bien placés et de mal placés
        System.out.println(s + " / " + p + " -> " + r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }

    // Méthode principale qui lance tous les tests
    public static void main(String[] args) {

        // Affiche le début des tests du premier jalon
        System.out.println("--- Jalon 1 ---");

        // Teste l'accès aux couleurs et leur position dans la liste des couleurs
        System.out.println(Combinaison.COULEURS.charAt(0) + ", " + Combinaison.COULEURS.charAt(5) + ", "
                + Combinaison.COULEURS.indexOf('B') + ", " + Combinaison.COULEURS.indexOf('M') + ", "
                + Combinaison.COULEURS.indexOf('X'));

        // Teste plusieurs saisies pour vérifier si elles sont valides ou non
        for (String s : new String[]{"r b r v", "RRRR", "RBR", "RBRVX", "R ?RV", ""}) {
            System.out.println("estValide(\"" + s + "\") = " + Combinaison.estValide(s));
        }

        // Crée une combinaison à partir d'une saisie normalisée
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));

        // Affiche chaque couleur de la combinaison séparément
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " " + c.couleurA(2) + " " + c.couleurA(3));

        // Tire deux combinaisons avec la même valeur de départ aléatoire
        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));

        // Vérifie que les deux combinaisons sont identiques et que le code est valide
        System.out.println(t1.getCode().equals(t2.getCode()) + " / " + Combinaison.estValide(t1.getCode()));

        // Affiche le début des tests du deuxième jalon
        System.out.println("--- Jalon 2 (régression) ---");

        // Teste plusieurs situations pour vérifier le calcul des bien placés et mal placés
        eval("RBRV", "RBRV");  // 4 0 : toutes les couleurs sont bien placées
        eval("RBRV", "JJOO");  // 0 0 : aucune couleur en commun
        eval("RBRV", "RRRR");  // 2 0 : deux couleurs bien placées
        eval("RBRV", "BRRR");  // 1 2 : un bien placé et deux mal placés
        eval("RBRV", "BRVR");  // 0 4 : quatre couleurs mal placées
        eval("RBVJ", "BBOO");  // 1 0 : une couleur bien placée
        eval("RRBB", "BBRR");  // 0 4 : quatre couleurs mal placées
        eval("RRRR", "RBBB");  // 1 0 : une couleur bien placée
        eval("RBVJ", "RBVM");  // 3 0 : trois couleurs bien placées
        eval("RBVJ", "OBOO");  // 1 0 : une couleur bien placée

        // Vérifie que plusieurs évaluations successives ne mélangent pas leurs résultats
        eval("RBRV", "BRRR");  // Enchaînement : 1 2, 0 0, 1 2
        eval("RBRV", "JJOO");
        eval("RBRV", "BRRR");

        // Affiche le début des tests du quatrième jalon
        System.out.println("--- Jalon 4 ---");

        // Crée une nouvelle partie avec RBRV comme combinaison secrète
        Partie p = new Partie(new Combinaison("RBRV"));

        // Vérifie que le code secret reste caché au début de la partie
        System.out.println(p.getSecretRevele());

        // Vérifie qu'une proposition invalide est refusée et ne compte pas comme un essai
        System.out.println(p.proposer("XYZ") + " / " + p.getNombreEssais());

        // Propose une combinaison valide et affiche son résultat
        System.out.println(p.proposer("b r r r") + " / " + p.getNombreEssais() + " / "
                + p.getEssai(0).getProposition().getCode() + " "
                + p.getEssai(0).getResultat().getBienPlaces() + " "
                + p.getEssai(0).getResultat().getMalPlaces());

        // Crée une nouvelle partie pour tester une victoire
        Partie g = new Partie(new Combinaison("RBRV"));

        // Effectue neuf essais incorrects
        for (int i = 0; i < 9; i++) g.proposer("JJOO");

        // Propose la bonne combinaison au dixième essai
        g.proposer("RBRV");

        // Affiche l'état de la partie, le nombre d'essais et le code secret
        // Vérifie également qu'il est impossible de continuer après une victoire
        System.out.println(g.getEtat() + " / " + g.getNombreEssais() + " / " + g.getSecretRevele()
                + " / encore JJOO : " + g.proposer("JJOO") + " / " + g.getNombreEssais());

        // Crée une nouvelle partie pour tester une défaite
        Partie d = new Partie(new Combinaison("RBRV"));

        // Effectue dix propositions incorrectes pour atteindre la limite d'essais
        for (int i = 0; i < 10; i++) d.proposer("JJOO");

        // Affiche l'état de la partie, le nombre d'essais et le code secret révélé
        System.out.println(d.getEtat() + " / " + d.getNombreEssais() + " / " + d.getSecretRevele());
    }
}