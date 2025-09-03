package exception_handling;

public class Calculator {
    public static void divide (int a,int b) {
    	try {
      int c = a/b;
      System.out.println(c);
    }
    	catch(ArithmeticException e) {
    		System.out.println("b is zero, hence AE is coming..plz pass the non zero value for b");
    		e.printStackTrace();
    	}
    	finally {
    		System.out.println("Please divide number < 0");
    	}
    }
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         divide(10,0);
         divide(10,2);
         System.out.println("bye!!");
	}

}
