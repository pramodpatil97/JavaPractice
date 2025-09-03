package constructor;


public class Emp {
	private int id;
	private String name;
	private double salary;

	public Emp(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	  // Getter for id
    public int getId() {
        return id;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for salary
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
		this.salary= salary;
    	
    }

	public static void main(String[] args) {
		Emp e = new Emp(1,"Pramod Patil", 44.00);
		System.out.println("Getting Emp information");
		System.out.println("Id = "+e.getId());
		System.out.println("Name = "+e.getName());
		System.out.println("Salary = "+e.getSalary());
		double newSalary= e.getSalary()*1.10;
		e.setSalary(newSalary);
		System.out.println("Salary After 10% hike");
		System.out.printf("Updated Salary: %.2f ",e.getSalary());
		
		
	}

}
