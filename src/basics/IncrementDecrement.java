package basics;

public class IncrementDecrement {

	public static void main(String[] args) {
			
				int i = 11;
			    int j = i++ + ++i;
     			System.out.println(i);
     			System.out.println(j);
     			
			int a = 11;
	    	int b = 22;

			int c = a + b + a++ + b++ + ++a + ++b;
        	System.out.println(a);//13
        	System.out.println(b);//24
    		System.out.println(c);//103

		    int k = 0;
     		int l = k++ - --k + ++k - k--;
				
			
			System.out.println(k);
			System.out.println(l);

			int i1 = 1, j1 = 2, k1 = 3;
			int m1 = i1-- - j1-- - k1--;

			System.out.println(i1);
			
			System.out.println(j1);
		    System.out.println(k1);
     		System.out.println(m1);

			int a1 = 1, b1 = 2;
			int c1 = --b1 - ++a1 + ++b1 - --a1;
	
	        	System.out.println(a1);
	        	System.out.println(b1);
         		System.out.println(c1);

				int m = 0, n = 0;

				int p = --m * --n * n-- * m--;

				System.out.println(p);
				System.out.println(m);
				System.out.println(n);
				
				
				double d = 1.5, D = 2.5;
				
				System.out.println(d++ + ++D);
				System.out.println(d);
				System.out.println(D);
				
//				int v = 10;
//				int b = -(++v);
//				System.out.println(v);
//				System.out.println(b);
				
//				byte b = 127;
//				int c = b++;
//				
//				System.out.println(c);
//				System.out.println(b);
//				
//				System.out.println(++b);
				
				
			
				
				
			}
	}
