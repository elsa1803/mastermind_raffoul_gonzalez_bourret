package mastermind.ihm;

// Importation des outils nécessaires à l'interface graphique
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.*;
import mastermind.modele.*;

// Classe permettant de créer et de gérer la fenêtre du jeu
public class FenetreJeu extends JFrame {

    // Déclaration des attributs nécessaires au déroulement de la partie
    private final boolean demonstration;
    private Partie partie;
    private final StringBuilder brouillon = new StringBuilder();
    private final LigneGraphique[] lignes = new LigneGraphique[Partie.MAX_ESSAIS];
    private final PionGraphique[] apercu = new PionGraphique[4];
    private final JButton[] boutonsCouleur = new JButton[Combinaison.COULEURS.length()];

    // Déclaration des différents composants de la fenêtre
    private JPanel zonePlateau;
    private JPanel zoneCouleurs;
    private JPanel zoneBrouillon;
    private JLabel lblEtat;
    private JLabel lblSecret;
    private JButton btnRetirer;
    private JButton btnValider;
    private JButton btnRejouer;

    // Constructeur permettant de lancer le jeu en mode normal
    public FenetreJeu() {
        this(false);
    }

    // Constructeur permettant de choisir le mode de jeu
    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;

        // Initialisation de la fenêtre et lancement d'une partie
        initComponents();
        construireComposants();
        nouvellePartie();

        // Adaptation de la taille et centrage de la fenêtre
        pack();
        setLocationRelativeTo(null);
    }

    // Initialisation des composants de l'interface graphique
    private void initComponents() {
        setTitle("Mastermind");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 0));

        // Création de la zone du plateau à gauche
        zonePlateau = new JPanel();
        zonePlateau.setPreferredSize(new Dimension(470, 450));
        add(zonePlateau, BorderLayout.WEST);

        // Création de la partie droite de la fenêtre
        JPanel droite = new JPanel();
        droite.setLayout(new BoxLayout(droite, BoxLayout.Y_AXIS));
        droite.setPreferredSize(new Dimension(290, 450));

        // Création des textes, des zones et des boutons du jeu
        lblEtat = new JLabel("Essai 1 sur 10");
        lblSecret = new JLabel("Secret : ? ? ? ?");
        zoneCouleurs = new JPanel();
        zoneCouleurs.setMaximumSize(new Dimension(280, 80));
        zoneBrouillon = new JPanel();
        zoneBrouillon.setMaximumSize(new Dimension(280, 40));
        btnRetirer = new JButton("Retirer le dernier");
        btnValider = new JButton("Valider");
        btnRejouer = new JButton("Rejouer");

        // Organisation des différents composants dans la partie droite
        droite.add(lblEtat);
        droite.add(lblSecret);
        droite.add(Box.createVerticalStrut(15));
        droite.add(new JLabel("Couleurs"));
        droite.add(zoneCouleurs);
        droite.add(Box.createVerticalStrut(15));
        droite.add(new JLabel("Proposition en préparation"));
        droite.add(zoneBrouillon);
        droite.add(Box.createVerticalStrut(15));
        droite.add(btnRetirer);
        droite.add(btnValider);
        droite.add(btnRejouer);
        add(droite, BorderLayout.CENTER);

        // Association de chaque bouton à une action
        btnRetirer.addActionListener(e -> retirer());
        btnValider.addActionListener(e -> valider());
        btnRejouer.addActionListener(e -> nouvellePartie());
    }

    // Construction des différents éléments graphiques du jeu
    private void construireComposants() {

        // Création du plateau et des titres des colonnes
        zonePlateau.setLayout(new GridLayout(lignes.length + 1, 1, 0, 3));
        JPanel entete = new JPanel(new GridLayout(1, 7, 4, 0));
        for (String titre : new String[]{"Essai", "P1", "P2", "P3", "P4", "BP", "MP"})
            entete.add(new JLabel(titre, SwingConstants.CENTER));
        zonePlateau.add(entete);

        // Création des lignes correspondant aux différents essais
        for (int i = 0; i < lignes.length; i++) {
            lignes[i] = new LigneGraphique(i + 1);
            zonePlateau.add(lignes[i]);
        }

        // Création des quatre pions de la proposition en préparation
        zoneBrouillon.setLayout(new GridLayout(1, 4, 3, 0));
        for (int i = 0; i < apercu.length; i++) {
            apercu[i] = new PionGraphique();
            zoneBrouillon.add(apercu[i]);
        }

        // Création des six boutons permettant de choisir les couleurs
        zoneCouleurs.setLayout(new GridLayout(2, 3, 3, 3));
        for (int i = 0; i < boutonsCouleur.length; i++) {
            final String code = String.valueOf(Combinaison.COULEURS.charAt(i));
            JButton bouton = new JButton(code);

            // Personnalisation de la couleur du bouton
            bouton.setBackground(PionGraphique.fond(code));
            bouton.setForeground(PionGraphique.encre(code));
            bouton.setOpaque(true);

            // Ajout de la couleur à la proposition lors d'un clic
            bouton.addActionListener(e -> ajouter(code));
            boutonsCouleur[i] = bouton;
            zoneCouleurs.add(bouton);
        }
    }

    // Mise à jour de l'affichage en fonction de l'état de la partie
    private void actualiser() {
        int n = partie.getNombreEssais();
        boolean fini = partie.estTerminee();

        // Mise à jour des lignes du plateau avec les essais réalisés
        for (int i = 0; i < lignes.length; i++) {
            lignes[i].afficher(i < n ? partie.getEssai(i) : null);
        }

        // Affichage des couleurs sélectionnées par le joueur
        for (int i = 0; i < apercu.length; i++) {
            String code = i < brouillon.length() ? brouillon.substring(i, i + 1) : "";
            apercu[i].afficher(code);
        }

        // Activation ou désactivation des boutons selon la situation
        for (JButton bouton : boutonsCouleur)
            bouton.setEnabled(!fini && brouillon.length() < 4);
        btnRetirer.setEnabled(!fini && brouillon.length() > 0);
        btnValider.setEnabled(!fini && brouillon.length() == 4);
        btnRejouer.setEnabled(fini);

        // Mise à jour de l'affichage du secret
        lblSecret.setText("Secret : " + partie.getSecretRevele());

        // Affichage du numéro de l'essai ou du résultat final
        if (!fini)
            lblEtat.setText("Essai " + (n + 1) + " sur " + Partie.MAX_ESSAIS);
        else if ("gagnee".equals(partie.getEtat()))
            lblEtat.setText("Victoire en " + n + " essai(s)");
        else
            lblEtat.setText("Perdu en " + n + " essais");
    }

    // Permet d'ajouter une couleur à la proposition du joueur
    private void ajouter(String code) {

        // Vérification que la partie est en cours et que la proposition n'est pas pleine
        if (partie.estTerminee() || brouillon.length() >= 4) return;
        brouillon.append(code);
        actualiser();
    }

    // Permet de retirer la dernière couleur sélectionnée
    private void retirer() {
        if (partie.estTerminee() || brouillon.length() == 0) return;
        brouillon.deleteCharAt(brouillon.length() - 1);
        actualiser();
    }

    // Permet de valider la proposition du joueur
    private void valider() {

        // Si la proposition est acceptée, on vide le brouillon
        if (partie.proposer(brouillon.toString())) brouillon.setLength(0);
        actualiser();
    }

    // Permet de lancer une nouvelle partie
    private void nouvellePartie() {

        // Création d'un secret fixe en mode démo ou aléatoire en mode normal
        Combinaison secret = demonstration ? new Combinaison("RBRV")
                : Combinaison.tirer(new java.util.Random());

        // Réinitialisation de la partie et de la proposition
        partie = new Partie(secret);
        brouillon.setLength(0);
        actualiser();
    }
}