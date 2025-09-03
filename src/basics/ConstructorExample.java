package basics;

public class ConstructorExample {
	String name;
	int age;
	static String company = "programming";
	int salary;
	boolean isPermanant;
	public ConstructorExample (String name,int age, int salary, boolean isPermanant) {
	
		this.name= name;
		this.age=age;
		this.salary=salary;
		this.isPermanant=isPermanant;
		
		
		
	}

	public ConstructorExample() {
          System.out.println("This is my default constructor");;
	}

	public static void main(String[] args) {
		System.out.println("Employee details");
		ConstructorExample ce = new ConstructorExample("Pramod",27,40,true);
		ConstructorExample ce1 = new ConstructorExample("Mahesh",29,50,false);
		System.out.println(ce.name+" "+ce.age+" "+ce.salary+" "+company+" "+ce.isPermanant+" ");
		System.out.println(ce1.name+" "+ce1.age+" "+ce1.salary+" "+company+" "+ce1.isPermanant+" ");
		ConstructorExample ce2 = new ConstructorExample();
	}

}
