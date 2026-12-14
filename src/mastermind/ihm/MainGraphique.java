package mastermind.ihm;

// Classe permettant de lancer la version graphique du Mastermind
public class MainGraphique {

    // Méthode principale du programme
    public static void main(String[] args) {

        // Vérification si le joueur souhaite lancer le mode démonstration
        boolean demo = args.length > 0
                && ("-demo".equals(args[0]) || "--demo".equals(args[0]) || "\u2013demo".equals(args[0]));

        // Création et affichage de la fenêtre dans le thread graphique de Swing
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(demo).setVisible(true));
    }
}