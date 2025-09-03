package encapsulation;

public class Department {

	public static void main(String[] args) {
		//by using parameterized constructor we can assign initialize values 
		 Employee e1 = new Employee("Pramod",26,88.00,true);
		e1.setName("Pramod");
		System.out.println("Name "+e1.getName());
//		e1.family();
//		e1.setAge(21);
//		e1.setSalary(60.00);
//		e1.setActive(true);
     	System.out.println("Age "+e1.getAge());
		System.out.println("Salary "+e1.getSalary());
		System.out.println("isActive "+e1.isActive());
		//By using set method we can update this will work as post call for us
		e1.setAge(28);
		System.out.println("Updated Age "+e1.getAge());
}
}
