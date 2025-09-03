package oops_abstraction;

public class TestClass {

	public static void main(String[] args) {
		LoginPage lp = new LoginPage(10,10);
		lp.title();
		lp.url();
		lp.doLogin("P51494858", "2222");
		lp.defaultLoadingTime();
		lp.displayLogo();
		System.out.println(lp.loginTime);
		//topcasting
		//child class object can be referred by parent abstract class ref variable
//		AngelOne ao=new LoginPage();
//		ao.defaultLoadingTime();
//		ao.displayLogo();
//		ao.title();
//		ao.url();
//		System.out.println(ao.loginTime);
	}

}
