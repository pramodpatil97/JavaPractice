package oops_abstraction;

public class LoginPage extends AngelOne {
	
	public LoginPage(){
		System.out.println("Defualt const of Login Page");
	}
	public LoginPage(int a) {
		System.out.println("param const of Login Page"+a);
	}
	public LoginPage(int a,int b) {
		System.out.println("param const of Login Page"+a+b);
	}

	@Override
	public void title() {
		System.out.println("Angel One Login Page");
		
	}

	@Override
	public void url() {
		System.out.println("WWW.angelone.in");
		
	}
	@Override
	public void defaultLoadingTime() {
		System.out.println("Default loading time is 10sec");
	}
	public void doLogin(String un, String pwd) {
		System.out.println("enter username " + un);
		System.out.println("enter password " + pwd);
		System.out.println("click on login button");
		System.out.println("user is logged in");
	}
	public static void footers() {
		System.out.println("Login page -- footers");
	}

}
