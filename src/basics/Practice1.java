package basics;

public class Practice1 {

	public static void main(String[] args) {
		//char ascii value
		char ch='a';
		switch (ch) {
		case 97: {
			
			System.out.println("Ascii value of a is 97");;
		}
		break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + ch);
		}
		int As=65;
		switch (As) {
		case 'A': {
			
			System.out.println("Ascii value of A is 65 ");;
		}
		break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + ch);
		}
		//switch using integer
		int TotalScore=350;
		switch (TotalScore) {
		case 200 : {
			
			System.out.println("TotalScore is 200");;
		}
		break;
       case 300: {
			
			System.out.println("TotalScore is 300");;
		}
		break;
       case 250: {
			
			System.out.println("TotalScore is 250");;
		}
		break;
       case 350: {
			
			System.out.println("TotalScore is 350");;
		}
		break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + ch);
		}
		//find out greatest number among 4
	  int a= 19;
	  int b=15;
	  int c=9;
	  int d=10;
	  if(a>b&&a>c&&a>d) {
		  System.out.println("a is greater number ");
	  }
	  else if(b>c&&b>d) {
		  System.out.println("b is greater number ");
	  }
	  else if(c>d) {
		  System.out.println("c is greater number ");
	  }
	  else {
		  System.out.println("d is greater number ");
	  }

	
	//find out greatest number among 4
	  int a1 = 100;
      int b1 = 100;
      int c1 = 100;
      int d1 = 100;

      // Find the greatest number
      int max = a1;

      // Check if b1 is greater
      if (b1 > max) {
          max = b1;
      }

      // Check if c1 is greater
      if (c1 > max) {
          max = c1;
      }

      // Check if d1 is greater
      if (d1 > max) {
          max = d1;
      }

      // Now print the results
      System.out.print("The greatest number is: ");
      if (max == a1) {
          System.out.print("a1 ");
      }
      if (max == b1) {
          System.out.print("b1 ");
      }
      if (max == c1) {
          System.out.print("c1 ");
      }
      if (max == d1) {
          System.out.print("d1 ");
      }

      System.out.println();
	}
	
}
