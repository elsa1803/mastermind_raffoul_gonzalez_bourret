package mastermind.modele; // La classe est dans le package "modele"


/** Une ligne du plateau : proposition + résultat d'origine. Immuable. */
public class Essai {

    private final Combinaison proposition; // Les 4 couleurs jouées par le joueur
    private final Resultat resultat; // La réponse obtenue pour ces couleurs
    
    // private : accessible seulement dans cette classe
    // final : la valeur ne change plus après la création

    
// Constructeur : crée un essai avec la proposition et son résultat
    public Essai(Combinaison proposition, Resultat resultat) { 
        this.proposition = proposition; // this.proposition = l'attribut, proposition = le paramètre
        this.resultat = resultat;
    }
// Getter : permet de lire la proposition
    public Combinaison getProposition() {
        return proposition;
    }
// Getter : permet de lire le résultat
    public Resultat getResultat() {
        return resultat;
    }
     // Pas de "setters" : on ne peut pas modifier un essai déjà joué
}
