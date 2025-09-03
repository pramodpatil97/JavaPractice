package constructor;

public class Person {
	String name;
	int age;
	char gender;
	double height;
	public Person(String name) {
		//Instance variable=local variable
		this.name=name;
	}
    public Person(String name,int age) {
    	this.name=name;
    	this.age=age;
		
	}
    public Person(String name,int age,char gender) {
    	this.name=name;
    	this.age=age;
    	this.gender=gender;
		
	}
    public Person(String name,int age,char gender,double height) {
    	this.name=name;
    	this.age=age;
    	this.gender=gender;
    	this.height=height;
 
    	
	}
	
	

	public static void main(String[] args) {
		//Create
		Person p = new Person("Pramod");
		Person p1 = new Person("Vishal", 27);
		Person p2 = new Person("Pravin", 27,'F');
		Person p3 = new Person("Akshay", 27,'F',9.00);
		//Get
		System.out.println(p.name+" "+p.age+" "+p.gender+" "+p.height);
		//Update
		p.age=26;
		p.gender='M';
		p.height=5.11;
		//Get
		System.out.println(p.name+" "+p.age+" "+p.gender+" "+p.height);
		
		System.out.println(p1.name+" "+p1.age+" "+p1.gender+" "+p1.height);
		p1.gender='M';
		p1.height=5.10;
		System.out.println(p1.name+" "+p1.age+" "+p1.gender+" "+p1.height);
		
		System.out.println(p2.name+" "+p2.age+" "+p2.gender+" "+p2.height);
		p2.height=6.00;
		System.out.println(p2.name+" "+p2.age+" "+p2.gender+" "+p2.height);
		
		System.out.println(p3.name+" "+p3.age+" "+p3.gender+" "+p3.height);

	}

}
