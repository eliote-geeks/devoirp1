package exemple.model;

public class MonteurPizzaVegetarienne extends MonteurPizza {
    @Override
    public void monterPate() { pizza.setPate("fine"); }
    @Override
    public void monterSauce() { pizza.setSauce("tomate"); }
    @Override
    public void monterGarniture() {
        pizza.setGarniture("poivrons+champignons+olives");
    }
}
