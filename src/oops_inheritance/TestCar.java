package oops_inheritance;

public class TestCar {

	public static void main(String[] args) {
		System.out.println("BMW class methods");
		BMW b = new BMW();
		b.start();//override
		b.engine();//inherited method
		b.stop();//inherited method
		b.fuel();//Individual method
		b.restart();//final method inheritance but can not override
		BMW.billing();// can be inherited but by class name because of static
		b.carLocking();////final method inheritance but can not override
		b.myLoading();// Calling another class method in child class and accessing in test car
		System.out.println(b.speed);

		System.out.println("--------------");
		System.out.println("Car class methods");
		System.out.println("--------------");
		Car c = new Car();
		c.start();
		c.engine();
		c.stop();
		c.wheels();

		System.out.println("--------------");
		System.out.println("Audi class methods");
		System.out.println("--------------");
		Audi a = new Audi();
		a.start();//inherited method
		a.engine();//override
		a.stop();//inherited method
		a.fuel();//Individual method
		
		System.out.println("--------------");
		//child class object can be referred by parent class ref variable
		//Top/up casting
		//IS_A relationship
		Car c1= new BMW();
		c1.start();// Override child method allowed
		c1.stop();// Inherited Parent method allowed
		c1.engine();// Inherited Parent method allowed 
		c1.wheels();// Parent class method allowed to inherit/override
		c1.restart();
		//c1.fuel();can not access autoParking() -- individual method --ref type check is failed
		System.out.println(c1.speed);//100 -- car --not applicable for variables
		
		//down casting is not allowed in java
		//parent class object can be referred by child class ref variable???
		//BMW b1 = (BMW) new Car();//ClassCastException -- RT exception

		
		
		
	}

}
