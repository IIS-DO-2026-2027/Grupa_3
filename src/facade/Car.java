package facade;

public class Car {
	private int remoteCode = 1234;
	private String carKey = "key";
	private boolean isRaning = true;
	private boolean previousState = false;
	
	public int getRemoteCode() {
		return remoteCode;
	}
	
	public String getCarKey() {
		return carKey;
	}
	
	public boolean isRaning() {
		return isRaning;
	}
	
	public boolean isPreviousState() {
		return previousState;
	}
	
	

}
