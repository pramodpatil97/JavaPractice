package basics;

public class Loops {

	public static void main(String[] args) {
		//whileLoop
		//Initialization>condition>statement>increment/decrement
		//use While loop when number of iterations is unknown.
		//waiting for the  element and waiting  for the page to load 
		
      int a=0;
      while(a<=10) {
    	  System.out.println(a);
    	  a++;
    	  break;
      }
      int b=1;
      while(b<=50) {
    	  if(b%2==0) {
    		  System.out.println(b+" Even Number");
    	    }
      else{
    	  System.out.println(b+" Odd Number");
      }
    	  b++;
      }
      System.out.println("Ascii values of a to z");
      char ch='a';
      while(ch<='z')
      {
    	  System.out.println(ch+" = " +(byte)ch);
    	  ch++;
      }
	
	System.out.println("Ascii values of A to Z");
    char CH='A';
    while(CH<='Z')
    {
  	  System.out.println(CH+" = " +(byte)CH);
  	  CH++;
    }
    System.out.println("Ascii values of 0 to 9");
    char Num='0';
    while(Num<='9')
    {
  	  System.out.println(Num+" = " +(byte)Num);
  	  Num++;
    }
    //Forloop
    //Initialization>condition>increment/decrement>statement
    //Use For loop when number of iterations is fixed.
    //Menu items on the page,calendar  handling 
    
    for(int i=1;i<=10;i++)
    {
    	if (i%2==0) {
    		System.out.println(i+" Even Number");
    	}
    	else {
    		System.out.println(i+" ODD Number");
    	}
    }
    for(char gh='a'; gh<='z';gh++) {
    	System.out.println(gh+" = " +(byte)gh);
    }
    for(int p=10;p<=100;p++) {
    	if(p%5==0&&p>50) {
    	System.out.println(p+" Condition Applied succesfully");
    }
    }
	}
	}

