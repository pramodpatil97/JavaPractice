package encapsulation;

public class TestUtilis {
	
	// private constructor usecase
	//All the methods and variables in the private class constructors must be static
	//Ex system class
	
	public static final int DEFAULT_TIME=50;
	private TestUtilis(){
		System.out.println("Test Utilis constructor");
	}
	public static  void launchUrl() {
		System.out.println("Launching URL");
	}

}
