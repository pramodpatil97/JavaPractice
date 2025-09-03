package basics;

public class IncrementDecrementPractice {

	public static void main(String[] args) {
		//++ and --
		
				//1. post increment: ++
				int a = 1;
				int b = a++;
				
				System.out.println(a);//2
				System.out.println(b);//1
				
				int m = -99;
				int n = m++;
				System.out.println(m);//-98
				System.out.println(n);//-99
				
				int p = 10;
				System.out.println(p++);//10
				System.out.println(p);//11
				
				//2. pre increment: ++
				int c = 1;
				int d = ++c;
				System.out.println(c);//2
				System.out.println(d);//2
				
				int a1 = -999;
				int a2 = ++a1;
				System.out.println(a1);//-998
				System.out.println(a2);//-998
				
				int total = 10;
				System.out.println(++total);//11
				System.out.println(total);//11
				
				
				//3. post decrement: --
				int g = 2;
				int h = g--;
				System.out.println(g);//1
				System.out.println(h);//2
				
				//4. pre decrement: --
				int x = 2;
				int y = --x;
				System.out.println(x);//1
				System.out.println(y);//1
				
				int bill = 200;
				System.out.println(--bill);//199
				System.out.println(bill);//199
				
					int i = 11;
					
					i = i++ + ++i;//11+13=24
					
					System.out.println(i);
					int ay=11, by=22, c1;
					
					c1 = ay + by + ay++ + by++ + ++ay + ++by;//(11+22+11+22+13+24)
					
					System.out.println("a="+ay);
					System.out.println("b="+by);
					System.out.println("c="+c1);
			
				
					int i1=0;

					i1 = i1++ - --i1 + ++i1 - i1--;//(0-0+1-1)

                    System.out.println(i1);
                    int i2=1, j=2, k=3;

                   int m2 = i2-- - j-- - k--;
                   System.out.println("i="+i2);
                   System.out.println("j="+j);
                   System.out.println("k="+k);
                   System.out.println("m="+m2);
                   int av=1, bv=2;
                   System.out.println(--bv - ++av + ++bv - --av);
                   int m1 = 0, n1 = 0;
                   int p1 = --m1 * --n1 * n1-- * m1--;//-1*-1*-1*-1
                   
                   System.out.println(p1);
                   int a0=1;
                   a0 = a0++ + ++a0 * --a0 - a0--; //1+3*2-2
                   System.out.println(a0);
                   char ch = 'A';
                   System.out.println(++ch);
                   double d1 = 1.5, D = 2.5;
                    System.out.println(d1++ + ++D);
                 /*  int I = 11;

                   int j2 = --(I++); 
                        
                   boolean bc = true;
                   bc++;

                System.out.println(bc);
                
*/
	}

}
