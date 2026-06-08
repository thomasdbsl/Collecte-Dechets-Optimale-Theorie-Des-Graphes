package theme3;

public class Secteurs {
    private int id;
    private String code;
    private String nom;
    // ajout de la quantite de dechets pour l hypothese 2
    private int quantiteDechets;

    // constructeur pour initialiser un secteur
    public Secteurs(int id, String code, String nom) {
        this.id = id;
        this.code = code;
        this.nom = nom;
        // par defaut la quantite est a zero
        this.quantiteDechets = 0;
    }

    public int getId() {
        return this.id;
    }

    public String getCode() {
        return this.code;
    }

    public String getNom() {
        return this.nom;
    }

    // accesseur pour recuperer la quantite de dechets
    public int getQuantiteDechets() {
        return this.quantiteDechets;
    }

    // mutateur pour modifier la quantite de dechets lors de la simulation
    public void setQuantiteDechets(int quantiteDechets) {
        this.quantiteDechets = quantiteDechets;
    }

    // methode pour afficher les informations du secteur
    public String toString() {
        char lettre = (char) ('A' + this.id);  // conversion 0->A, 1->B…
        return lettre + " : " + this.code + " - " + this.nom +
                " (" + this.quantiteDechets + " tonnes)";
    }

}
