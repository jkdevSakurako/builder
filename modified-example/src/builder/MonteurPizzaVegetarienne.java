package builder;

public class MonteurPizzaVegetarienne extends MonteurPizza {
    public MonteurPizzaVegetarienne() {
        pizza = new Pizza();
    }

    @Override
    public void monterPate() {
        pizza.setPate("complete");
    }

    @Override
    public void monterSauce() {
        pizza.setSauce("tomate aux herbes");
    }

    @Override
    public void monterGarniture() {
        pizza.setGarniture("poivrons, champignons et olives");
    }
}
