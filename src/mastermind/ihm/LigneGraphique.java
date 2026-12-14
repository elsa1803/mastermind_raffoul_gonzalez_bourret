package mastermind.ihm;

// Importation des outils nécessaires à l'affichage graphique
import java.awt.GridLayout;
import javax.swing.*;
import mastermind.modele.Essai;

// Classe permettant de représenter une ligne du plateau de jeu
public class LigneGraphique extends JPanel {

    // Création des quatre pions et des indicateurs bien et mal placés
    private final PionGraphique[] pions = new PionGraphique[4];
    private final JLabel bp = new JLabel("-", SwingConstants.CENTER);
    private final JLabel mp = new JLabel("-", SwingConstants.CENTER);

    // Constructeur permettant de créer une ligne du plateau
    public LigneGraphique(int numero) {

        // Organisation de la ligne en sept colonnes
        setLayout(new GridLayout(1, 7, 4, 0));

        // Affichage du numéro de l'essai
        add(new JLabel(String.valueOf(numero), SwingConstants.CENTER));

        // Création et ajout des quatre pions dans la ligne
        for (int i = 0; i < pions.length; i++) {
            pions[i] = new PionGraphique();
            add(pions[i]);
        }

        // Ajout des indicateurs de pions bien et mal placés
        add(bp);
        add(mp);
    }

    // Permet de mettre à jour l'affichage d'une ligne
    public void afficher(Essai essai) {

        // Affichage des couleurs proposées par le joueur
        // Si aucun essai n'a été réalisé, les pions restent vides
        for (int i = 0; i < pions.length; i++) {
            String code = essai == null ? "" : essai.getProposition().couleurA(i);
            pions[i].afficher(code);
        }

        // Affichage du nombre de pions bien placés
        bp.setText(essai == null ? "-"
                : String.valueOf(essai.getResultat().getBienPlaces()));

        // Affichage du nombre de pions mal placés
        mp.setText(essai == null ? "-"
                : String.valueOf(essai.getResultat().getMalPlaces()));
    }
}