package constructor;

public class Car {
	private String make;
	private String model;
	private int year;
	

	public Car() {
		this.make = "Unknown";
		this.model = "Unknown";
		this.year = 0;
	
	}


	public Car(String make, String model, int year) {
	
		this.make = make;
		this.model = model;
		this.year = year;
	}


	public static void main(String[] args) {
		Car c = new Car();
//		c.make="Unknown";
//		c.model="Unknown";
		System.out.println(c.make+" "+c.model+" "+(c.year==0?"Unknown":c.year));
		Car c1= new Car("BMW","B6",1997);
		System.out.println(c1.make+" "+c1.model+" "+c1.year);
		
	}

}
