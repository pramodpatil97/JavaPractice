package basics;

public class Functions {
	//Static Method 
	//No input no return method
	public static void testy() {
		System.out.println("Pramod Nandkumar Patil");
	}
	//No input and some return method
	public static String food() {
		String Lunch = "Biryani";
		return Lunch;
		
	}
	////some input and some return method
	public static String food(String dinner){
		return dinner;
		
	}
	public static int food(int time){
		return time;
		
	}
	//without return we cant pass the parameters and argument
	
	//Non Static Method
	//No input no return method
	public void test() {
		System.out.println("Pramod Patil");
	}
	//No input and return method
	public String surname() {
		System.out.println("GettingSurname");
		String Surname= "Patil";
		return Surname;
	}
	public boolean isQA() {
		return true;
	}
	// some input some return
	public int age(int a) {
		System.out.println("Getting Age");
		return a;
	}

	public static void main(String[] args) {
		System.out.println("----Static Method----");
		testy();
		
		String lunch = Functions.food();
		System.out.println("Lunch = "+lunch);
		String dinner = Functions.food("Mutton Thali");
		System.out.println("Dinner = "+dinner);
		int time = Functions.food(8);
		System.out.println("Dinner Time = "+time+"PM");
		
		System.out.println("----Non Static Method----");
		Functions f = new Functions();
		f.test();
		String s=f.surname();
		System.out.println(s);
		int age=f.age(27);
		System.out.println(age);
		boolean isQA=f.isQA();
		System.out.println("is a Pramod Patil QA? ="+" "+isQA);

	}

}
