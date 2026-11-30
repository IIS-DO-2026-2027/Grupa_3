package facade;

public class TestFacade {

	public static void main(String[] args) {
		Car car = new Car();
		
		CarFacade carFacade = new CarFacade(car, 1234, "key");
		
		System.out.println(carFacade.startTheCar());

	}

}
