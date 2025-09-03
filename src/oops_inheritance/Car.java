package oops_inheritance;

public class Car extends Vehicle {
	//Parent class cannot be final prevent the inheritance
	final int speed = 100;
	public void start() {
		System.out.println("Car started by manually");
	}
	public void engine() {
		System.out.println("Car Engine started");
	}
	public void stop() {
		System.out.println("Car stopped");
		
	}
	@Override
	public void wheels() {
		System.out.println("5 wheels");
		
	}
	//final method -- can not be overridden but can be inherited: prevent method overridding e.g logo of app
	public final void restart() {
		System.out.println("car -- restart");
	}
	//static method: can not be overridden
	//If we have same static method in parent and class then its called method hiding
	public static void billing() {
			System.out.println("car -- billing");
		}
	 //private method: can not be overridden and inherited
	private void locking() {
				System.out.println("car -- locking");
			}
	public final void carLocking() {
		locking();
	}

	

}
