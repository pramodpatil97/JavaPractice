package basics;

public class Practice2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=76;
		int b = 34;
		double c=25.5*3.5-3.5*3.5;
		double d=40.5-4.5;
		char yh='y';
		double num=3.9;
		System.out.println(a+b);
		System.out.println(a/b);
		System.out.println(c/d);
		System.out.println("Hello Selenium"+" Hi");
		System.out.println((byte)yh);
		System.out.println(yh+4);
		System.out.println("Square Root Of Num=" +num*num);
		
		int i=11;
		i=i++ + ++i;
		System.out.println(i);
		int j=1;
		int k=2;
		int l=3;
		int m=j-- - k-- - l--;
		System.out.println("j is "+j);
		System.out.println("k is "+k);
		System.out.println("l is "+l);
		System.out.println("m is "+m);
		
		int n=0;
		int o=0;
		int p=--n * --o*n--*o--;
		System.out.println("n is "+n);
		System.out.println("o is "+o);
		System.out.println("p is "+p);
		
		char ch= 'A';
		System.out.println(++ch);
		
		int y=-35;
		
		if(y>0) {
			System.out.println("y is positive number");
		}
		else {
			System.out.println("y is negative number");
		}
		
	}

}
