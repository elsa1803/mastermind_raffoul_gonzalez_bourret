package mastermind.modele;

// Classe qui stocke le nombre de bien placés et de mal placés
public class Resultat {

    // Nombre de couleurs correctement placées
    private final int bienPlaces;

    // Nombre de bonnes couleurs mais placées au mauvais endroit
    private final int malPlaces;

    // Constructeur : crée un résultat avec le nombre de bien placés et de mal placés
    public Resultat(int bienPlaces, int malPlaces) {

        // Enregistre le nombre de bien placés
        this.bienPlaces = bienPlaces;

        // Enregistre le nombre de mal placés
        this.malPlaces = malPlaces;
    }

    // Accesseur en lecture : retourne le nombre de bien placés
    public int getBienPlaces() {
        return bienPlaces;
    }

    // Accesseur en lecture : retourne le nombre de mal placés
    public int getMalPlaces() {
        return malPlaces;
    }
}