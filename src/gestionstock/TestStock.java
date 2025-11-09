package gestionstock;

public class TestStock {
    public static void main(String[] args) {
//je sature le stock a une capaciter de 5 ordinateurs
        Stock stock = new Stock(5);

// Je cree plusieurs ordinateurs
        Ordinateur o1 = new Ordinateur("Samsung", " A30 ", " Intel i7 ", 16, 512);
        Ordinateur o2 = new Ordinateur("HP", " Envy ", " AMD Ryzen 5 ", 8, 256);
        Ordinateur o3 = new Ordinateur("Apple", " MacBook Air ", "M2", 8, 256);

// Ajout des ordinateurs au stock
        stock.ajouterOrdinateur(o1);
        stock.ajouterOrdinateur(o2);
        stock.ajouterOrdinateur(o3);

// Affichage du stock
        System.out.println("Stock initial :");
        stock.afficherStock();

// Recherche d'un ordinateur
        System.out.println("\n Recherche de HP Envy :");
        Ordinateur result = stock.rechercherOrdinateur("HP", "Envy");
        if (result != null) {
            result.afficherInfo();
        } else {
            System.out.println("Ordinateur non trouvé.");
        }

// Suppression d'un ordinateur
        System.out.println("\n Suppression de Dell XPS13 :");
        stock.supprimerOrdinateur("Dell", "XPS13");

// Affichage du stock mis à jour
        System.out.println("\n Stock après suppression :");
        stock.afficherStock();
    }
}



