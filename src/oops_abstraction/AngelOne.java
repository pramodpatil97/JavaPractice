package oops_abstraction;

public abstract class AngelOne extends AngelBroking {
	int loginTime=10;
	public AngelOne() {
		System.out.println("Defualt const of Angel One");
	}
	public AngelOne(int a) {
		System.out.println("param const of Angel One"+a);
	}
	public AngelOne(int a,int b) {
		System.out.println("param const of Angel One"+a+b);
	}
	
	
public abstract void title();
public abstract void url();

public void defaultLoadingTime() {
	System.out.println("Default loading time is 10sec");
}
public final void displayLogo(){
	System.out.println("ANGELONE");
}
}
