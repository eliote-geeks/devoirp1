package exemple.model;

public class Client {
    public static void main(String[] args) {
        Directeur directeur = new Directeur();
        System.out.println("Pizza Reine fabriquee");
        directeur.construirePizzaReine().print();
        System.out.println("Pizza Piquante fabriquee");
        directeur.construirePizzaPiquante().print();
        System.out.println("Pizza Vegetarienne fabriquee");
        directeur.construirePizzaVegetarienne().print();
    }
}
