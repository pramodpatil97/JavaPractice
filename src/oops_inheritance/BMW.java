package oops_inheritance;

public class BMW extends Car  {
	//method overriding: poly+Morphism: dynamic (runtime)
		//when we have a method in the parent class and the same method in the child class:
		//1. with the same name
		//2. with the same number of parameters (with the same sequence)
		//3. with the same type of return
		//use @Override annotation for overridden methods
	
	int speed = 200;
	@Override
	public void start() {
		System.out.println("BMW Car started by clicking on start button");
	}
	/*final method -- can not be overridden but can be inherited: prevent method overridding
	public void restart() {
		
	}*/
	//static method: can not be overridden but can be inherited
	//@Override
	//p static -child static method hiding
	public static void billing() {
			System.out.println("BMW -- billing");
		}
	/*private method: can not be overridden and inherited
		private void locking() {
			System.out.println("BMW -- locking");
		}
		
		public final void carLocking() {
			locking();
		}*/


	public void fuel() {
		System.out.println("Diseal BMW car");
		
	}
	//has - a relationship: Composition to call the another class method by using object 
		public void myLoading() {
			System.out.println("BMW loading method.....");
			Truck tr = new Truck();
			tr.loading();
		}
}
