package constructor;

public class Employee {
	
	String name;
	int age;
	
	public Employee(String name) {
		
		this.name = name;

		
	}
	
	public Employee(String name, int age) {
		this("Vishal Mali");
		department();
		//this.name = name;
		this.age = age;
	}

	public void department() {
		System.out.println("Account department");
	}

	public static void main(String[] args) {
		Employee e= new Employee("Pramod Patil",27);
		System.out.println(e.name+" "+e.age);
		
	}

}
