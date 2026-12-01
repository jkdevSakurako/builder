package builder;

public class Client {
    public static void main(String[] args) {
        afficher(new MonteurPizzaReine());
        afficher(new MonteurPizzaPiquante());
        afficher(new MonteurPizzaVegetarienne());
    }

    private static void afficher(MonteurPizza monteur) {
        Directeur directeur = new Directeur(monteur);
        directeur.construire();
        System.out.println(monteur.getPizza());
    }
}
