package builder1;

public class TestBuilder1 {

	public static void main(String[] args) {
		PizzaChef chef = new PizzaChef(new SeafoodPizzaBuilder());
		chef.makePizza();
		Pizza pizza = chef.getPizza();
		
		System.out.println("We made: " + pizza);

	}

}
