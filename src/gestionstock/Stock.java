package gestionstock;

public class Stock {
    private Ordinateur[] stock;
    private int nbOrdinateurs;

    // Constructeur( initialise le tableau avec une taille donnée)
    public Stock(int tailleMax) {
        stock = new Ordinateur[tailleMax];
        nbOrdinateurs = 0;
    }

    // Methode ajouterOrdinateur
    public void ajouterOrdinateur(Ordinateur o) {
        if (nbOrdinateurs < stock.length) {
            stock[nbOrdinateurs++] = o;
        } else {
            System.out.println("Stock plein, impossible d'ajouter.");
        }
    }

    // Afficher tous les ordinateurs du stock
    public void afficherStock() {
        if (nbOrdinateurs == 0) {
            System.out.println("Le stock est vide.");
        } else {
            for (int i = 0; i < nbOrdinateurs; i++) {
                stock[i].afficherInfo();
            }
        }
    }

    // Rechercher un ordinateur par marque et modèle
    public Ordinateur rechercherOrdinateur(String marque, String modele) {
        for (int i = 0; i < nbOrdinateurs; i++) {
            if (stock[i].getMarque().equalsIgnoreCase(marque) &&
                stock[i].getModele().equalsIgnoreCase(modele)) {
                return stock[i];
            }
        }
        return null;
    }

    // Supprimer un ordinateur du stock
    public void supprimerOrdinateur(String marque, String modele) {
        for (int i = 0; i < nbOrdinateurs; i++) {
            if (stock[i].getMarque().equalsIgnoreCase(marque) &&
                stock[i].getModele().equalsIgnoreCase(modele)) {

                // Décalage des éléments
                for (int j = i; j < nbOrdinateurs - 1; j++) {
                    stock[j] = stock[j + 1];
                }
                stock[--nbOrdinateurs] = null;
                System.out.println(" Ordinateur supprimé.");
                return;
            }
        }
        System.out.println(" Ordinateur introuvable.");
    }
}

