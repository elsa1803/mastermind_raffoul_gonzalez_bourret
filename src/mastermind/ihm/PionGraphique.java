package mastermind.ihm;  // La classe appartient au package de l'interface graphique


import javax.swing.*; // Composants Swing (JLabel, BorderFactory, SwingConstants...)
import java.awt.*;         // Outils graphiques (Color, Dimension...)

// Un PionGraphique est un JLabel (héritage) : une petite case colorée avec une lettre
public class PionGraphique extends JLabel {


// Constructeur : prépare un pion vide
    public PionGraphique() {
        super("", SwingConstants.CENTER);
        setOpaque(true);
        setPreferredSize(new Dimension(42, 30));
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        afficher("");
    }
// Renvoie la couleur de fond qui correspond au code
   // static : la méthode appartient à la classe, pas besoin de créer un pion pour l'appeler
    public static Color fond(String code) {
        switch (code) {
            
            // new Color(rouge, vert, bleu), chaque valeur allant de 0 à 255
            
            case "R": return new Color(159, 55, 68);
            case "B": return new Color(40, 86, 139);
            case "V": return new Color(40, 113, 89);
            case "J": return new Color(255, 219, 114);
            case "O": return new Color(255, 192, 138);
            case "M": return new Color(114, 78, 135);
            default: return Color.WHITE;
        }
    } // Pas besoin de "break" : "return" quitte directement la méthode
// Renvoie la couleur du texte, choisie pour rester lisible sur le fond
    public static Color encre(String code) {
        // Condition ? valeurSiVrai : valeurSiFaux  (opérateur ternaire)
        // || signifie "ou"
        return code.isEmpty() || "J".equals(code) || "O".equals(code)
                ? Color.BLACK : Color.WHITE;
    }
// Met à jour l'apparence du pion selon le code reçu
    public void afficher(String code) {
        setText(code.isEmpty() ? "." : code); // Affiche un point si vide, sinon la lettre
        setForeground(encre(code)); // Couleur du texte
        setBackground(fond(code)); // Couleur de fond
    }
}
