package basics;

public class FunctionsPractice5 {
	/*Write a program to print the addition/subtraction/division/multiplication 
	of two numbers entered by user by defining your own method
	*/
	public  int Addition(int a,int b) {
		int c=a+b;
		return c;
	}
	public  double Substraction(double a,double b) {
		double c=a-b;
		return c;
	}
	
	public  int Mulitplication(int a,int b) {
		int c=a*b;
		return c;
	}
	
	public  int Division(int a,int b) {
		int c=a/b;
		return c;
	}
	
	public static void maxNumber(int a,int b,int c) {
		if(a>=b&&a>=c) {
			System.out.println(a +" is the greatest number");
		}
		else if(b>=a&&b>=c) {
			System.out.println(b +" is the greatest number");
		}
		else {
			System.out.println(c +" is the greatest number");
		}
	}
	public static void minNumber(int a,int b,int c) {
		if(a<=b&&a<=c) {
			System.out.println(a +" is the lowest number");
		}
		else if(b<=a&&b<=c) {
			System.out.println(b +" is the lowest number");
		}
		else {
			System.out.println(c +" is the lowest number");
		}
	}
	public static boolean oddEven(int a){
		if(a%2==0) {
			//System.out.println(a+" is even number");
			return true;
		}
		else {
		//System.out.println(a+" is odd number");
		return false;
	}
		
	}
	public static boolean voteEligibilty(int age){
		if(age>=18) {
			//System.out.println(a+" is even number");
			return true;
		}
		else {
		//System.out.println(a+" is odd number");
		return false;
	}	
	}
	public static void marks(int marks) {
	    if (marks >= 91 && marks <= 100) {
	        System.out.println("AA");
	    } else if (marks >= 81 && marks <= 90) {
	        System.out.println("A");
	    } else if (marks >= 71 && marks <= 80) {
	        System.out.println("B");
	    } else if (marks >= 61 && marks <= 70) {
	        System.out.println("C");
	    } else if (marks >= 50 && marks <= 60) {
	        System.out.println("D");
	    } 
	    else if(marks >= 0 && marks < 50) {
	        System.out.println("failed");
	    }
	    else {
	    	System.out.println("Invalid Marks");
	    }
	
	}
	
	
	public static void main(String[] args) {
		FunctionsPractice5 math = new FunctionsPractice5();
		int d=math.Addition(123, 89);
		double e=math.Substraction(879.00, 888.00);
		int f=math.Mulitplication(5, 5);
		int g=math.Division(50, 5);
		System.out.println(d);
		System.out.println(e);
		System.out.println(f);
		System.out.println(g);
		
		FunctionsPractice5.maxNumber(1444, 6500, 999);
		FunctionsPractice5.minNumber(144, 650, 999);
		boolean a = FunctionsPractice5.oddEven(70);
		System.out.println(a);
		boolean b = FunctionsPractice5.oddEven(77);
		System.out.println(b);
		boolean y = FunctionsPractice5.voteEligibilty(7);
		System.out.println(y);
		boolean z = FunctionsPractice5.voteEligibilty(18);
		System.out.println(z);
		FunctionsPractice5.marks(94);

	}

}
