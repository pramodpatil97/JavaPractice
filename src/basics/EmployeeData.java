package basics;

public class EmployeeData {
	//Global variable Instance and static declared at class level
	//Instance variable also known as object reference variable stored in heap memory 
	String name;
	int age;
	int empNo;
	boolean isPermanant;
/* |__________________________|
 * |_____Heap____|___Stack____|
 * | OBJ         |            |
 * | Instance    |    Local   |
 * | variables   |  Variables |
 * |             |emp1 OBJ REF|
 * |_____________|____________|
 * |                          |
 * |_______Static Varaibles___|
 *             CMP
 */
	
	
	// static variable with final keyword=== common variable stored in Common memory allocation
	// declaring final keyword because anyone can't change company name
	final static String companyName ="AngelOne";
	
	public static void main(String[] args) {
		// local variable scope is limited to method only
		//Stored in stack memory
		//local variable can't be static
		int a =10;
		
		EmployeeData er1 = new EmployeeData();
		er1.name = "Pramod";
		er1.age=18;
		er1.empNo=a;
		er1.isPermanant=true;
		System.out.println(a);
		a=100;
		System.out.println(a);
		
		EmployeeData er2 = new EmployeeData();
		er2.name = "Abhishek";
		er2.age=31;
		er2.empNo=299;
		er2.isPermanant=true;
		
		EmployeeData er3 = new EmployeeData();
		er3.name = "Ram";
		er3.age=28;
		er3.empNo=399;
		er1.isPermanant=false;
		
		EmployeeData er4 = new EmployeeData();
		er4.isPermanant=true;
		er4.name = "Satish";
		er4.age=38;
		er4.empNo=499;
		er4.isPermanant=false;
		
		System.out.println(er1.name+" "+er1.age+" "+er1.empNo+" "+er1.isPermanant+" "+EmployeeData.companyName);
		System.out.println(er2.name+" "+er2.age+" "+er2.empNo+" "+er2.isPermanant+" "+EmployeeData.companyName);
		System.out.println(er3.name+" "+er3.age+" "+er3.empNo+" "+er3.isPermanant+" "+EmployeeData.companyName);
		System.out.println(er4.name+" "+er4.age+" "+er4.empNo+" "+er4.isPermanant+" "+EmployeeData.companyName);
		
		System.out.println("---------------------");
		
		er1=er2;
		er2=er3;
		er3=er4;
		er4=er1;
		
		System.out.println(er1.name+" "+er1.age+" "+er1.empNo+" "+er1.isPermanant+" "+EmployeeData.companyName);
		System.out.println(er2.name+" "+er2.age+" "+er2.empNo+" "+er2.isPermanant+" "+EmployeeData.companyName);
		System.out.println(er3.name+" "+er3.age+" "+er3.empNo+" "+er3.isPermanant+" "+EmployeeData.companyName);
		System.out.println(er4.name+" "+er4.age+" "+er4.empNo+" "+er4.isPermanant+" "+EmployeeData.companyName);
	}

}
