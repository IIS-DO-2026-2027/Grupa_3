package state;

public class Car implements CarBehaviour {
	private TurnedOffState turnedOffState;
	private TurnedOnState turnedOnState;
	private IdleState idleState;
	private MovingState movingState;
	
	public CarBehaviour currentState;
	
	public Car() {
		turnedOffState = new TurnedOffState(this);
		turnedOnState = new TurnedOnState(this);
		idleState = new IdleState(this);
		movingState = new MovingState(this);
		
		currentState = turnedOffState;
	}

	@Override
	public void turnOn() {
		currentState.turnOn();
	}

	@Override
	public void turnOff() {
		currentState.turnOff();
	}

	@Override
	public void goIdle() {
		currentState.goIdle();
	}

	@Override
	public void move() {
		currentState.move();
	}

	public TurnedOffState getTurnedOffState() {
		return turnedOffState;
	}

	public TurnedOnState getTurnedOnState() {
		return turnedOnState;
	}

	public IdleState getIdleState() {
		return idleState;
	}

	public MovingState getMovingState() {
		return movingState;
	}

	public void setCurrentState(CarBehaviour currentState) {
		this.currentState = currentState;
	}
	
	
	
	/*private State state;
	
	public void turnOn() {
		if(state.instanceOf(turnedOn)) {
			System.out.println("Car is already turned on...");
		} else (state.instanceOf(idle)) {
			System.out.println("Car is already turned on...");
		} else (state.instanceOf(moving)) {
			System.out.println("Car is already turned on...");
		} else (state.instanceOf(turnedOff)) {
			state = turnedOn;
			System.out.println("Car is now turned on...");
		}
	}
	
	public void turnOff() {
		if(state.instanceOf(turnedOn)) {
			System.out.println("Car is already turned on...");
		} else (state.instanceOf(idle)) {
			System.out.println("Car is already turned on...");
		} else (state.instanceOf(moving)) {
			System.out.println("Car is already turned on...");
		} else (state.instanceOf(turnedOff)) {
			state = turnedOn;
			System.out.println("Car is now turned on...");
		}
	}*/

}
