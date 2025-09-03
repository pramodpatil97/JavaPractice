package basics;

public class MethodOverloading {
	// method overloading: OOP -> Poly(many)+Morphism(forms): compile time (static)
		// when in the same class, we have methods:
		// 1. with the same name
		// 2. with different number of params
		// 3. with different sequence of params
		// 4. return type doesnt matter
	public static void testy() {
		System.out.println("Pramod Nandkumar Patil");
	}
	//Static Method with parameter
	public static void testy(int a) {
		System.out.println("Pramod Nandkumar Patil "+a);
	}
	//Static Method with int and string parameter
	public static void testy(int a,String b) {
		System.out.println("Pramod Nandkumar Patil "+a+" "+b);
	}
	//Static Method with int and string and diff sequence parameter
	public static void testy(String b,int a) {
		System.out.println("Pramod Nandkumar Patil "+b+" "+a);
	}
	public void world(){
		System.out.println("World is beutiful");
	}
	public void world(int continent){
		System.out.println("Total continent"+ continent);
	}
	public void world(int continent,int subcontinent){
		System.out.println("Total continent "+ continent);
		System.out.println("Total subcontinent "+ subcontinent);
	}
	public void world(int continent, String country ){
		System.out.println("Total continent "+ continent);
		System.out.println("My country name is "+ country);
	}
	public static void main(String[] args) {
		MethodOverloading.testy();
		MethodOverloading.testy(1997);
		MethodOverloading.testy(1997,"July");
		MethodOverloading.testy("July",1997);
		MethodOverloading info =new MethodOverloading();
		info.world();
		info.world(7);
		info.world(7, 1);
		info.world(7, "India");

	}

}
