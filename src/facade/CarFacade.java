package facade;

public class CarFacade {
	private Car car;
	
	private Unlock unlock;
	private Contact contact;
	private Radio radio;
	private Wippers wippers;
	
	public CarFacade (Car car, int remoteCode, String carKey) {
		this.car = car;
		
		unlock = new Unlock(car, remoteCode);
		contact = new Contact(car, carKey);
		radio = new Radio(car);
		wippers = new Wippers(car);
	}
	
	//facade
	public String startTheCar() {
		if(unlock.unlockTheCar() != null) {
			if(contact.giveContact() != null) {
				wippers.autoStartWippers();
				radio.autoTurnOnRadio();
				return unlock.unlockTheCar() + " " + contact.giveContact() + " " + radio.autoTurnOnRadio() + " " + wippers.autoStartWippers();
			}
			return unlock.unlockTheCar() + " " + contact.giveContact();
		}
		return null;
	}

}
