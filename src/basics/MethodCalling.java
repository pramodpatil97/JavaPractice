package basics;

public class MethodCalling {
	

	String name;
	int age;

	public void sendMail() {
		System.out.println("send mail method");
	}

	public static void getMail(MethodCalling e2) {
		System.out.println("get mail method");
		System.out.println(e2.name);
		System.out.println(e2.age);
		e2.sendMail();

		e2.name = "Peter";
		e2.age = 30;
		
	}

	public static void main(String[] args) {
		
		int num = 10;//local var

		MethodCalling e1 = new MethodCalling();
		e1.name = "Tom";
		e1.age = 20;
		
		MethodCalling.getMail(e1);// call by reference

		System.out.println(e1.name);
		System.out.println(e1.age);

		//static method/var: using the classname
		//non static method/var: use the object reference name
		
		
		
		
	}

}
