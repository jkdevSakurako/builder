package builder;

public class MonteurPizzaReine extends MonteurPizza {
    public MonteurPizzaReine() {
        pizza = new Pizza();
    }

    @Override
    public void monterPate() {
        pizza.setPate("croisee");
    }

    @Override
    public void monterSauce() {
        pizza.setSauce("douce");
    }

    @Override
    public void monterGarniture() {
        pizza.setGarniture("jambon et champignon");
    }
}
