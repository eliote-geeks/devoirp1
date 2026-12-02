package exemple.model;

public class Directeur {
    public Pizza construirePizzaReine() {
        MonteurPizza monteur = new MonteurPizzaReine();
        return monteur.getPizza();
    }
    public Pizza construirePizzaPiquante() {
        MonteurPizza monteur = new MonteurPizzaPiquante();
        return monteur.getPizza();
    }
    public Pizza construirePizzaVegetarienne() {
        MonteurPizza monteur = new MonteurPizzaVegetarienne();
        return monteur.getPizza();
    }
}
