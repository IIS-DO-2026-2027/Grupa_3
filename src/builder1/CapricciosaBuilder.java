package builder1;

public class CapricciosaBuilder implements PizzaBuilder {
	private Pizza pizza = new Pizza();
	
	@Override
	public void putDough() {
		pizza.setDough("Klasično testo");
	}

	@Override
	public void putSauce() {
		pizza.setSauce("Paradajz sos");
	}

	@Override
	public void putCheese() {
		pizza.setCheese("Gauda");
	}

	@Override
	public void putMeat() {
		pizza.setMeat("Šunka");
	}

	@Override
	public Pizza getPizza() {
		return this.pizza;
	}

}
