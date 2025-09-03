package basics;


import java.util.Arrays;

public class SingleDimentionalArray {

	public static void main(String[] args) {
		//Static array using new key word
		//example: number of days in a calendar, number of months, in an application 
		int i []  = new int [5];
		//i[-1]=0; negative
		i[0]=1;
		i[1]=2;
		i[2]=3;
		i[3]=4;
		i[4]=5;
		//i[5]=7;Array index out of bound exception
		System.out.println(i.length);
		System.out.println(i.length-1);
		
		for(int e=0;e<i.length+1;e++) {
			System.out.println(e);
		}
		System.out.println("Reverse Order");
		for(int e=i.length; e>0;e--) {
			System.out.println(e);
		}
		System.out.println("For each loop");
       for(int k:i) {
    	   System.out.println(k);
       }
       System.out.println("For each loop reverse loop");
       
       int count=i.length;
       for(int j:i) {
    	   System.out.println(count);
    	   count--;
       } 
       while (count>0);
	
	//float
	float m []  = new float [5];
	m[0]=1.0f;
	m[1]=2;
	m[2]=3f;
	m[3]=4f;
	m[4]=5f;
	System.out.println(m.length);
	System.out.println(m.length-1);
	
	for(float f=0;f<=m.length;f++) {
		System.out.println(f);
	}
	System.out.println("Reverse Order");
	for(float h=m.length; h>0;h--) {
		System.out.println(h);
	}
	
	//Static-Array literals
	
	int a[]= {1,2,4,8,16,32,64};
	System.out.println(a[2]);
	System.out.println(a.length);
	
	for(int c=0;c<=a.length-1;c++) {
		System.out.println(a[c]);
	}
	System.out.println("using for each");
	for(int d:a) {
		System.out.println(d);
	}
	// The concept of object array comes into picture wherein if we want to save heterogeneous data types.
	System.out.println("Object using new keyword with for loop");
	Object obj[]= new Object[4];
	obj[0]=1;
	obj[1]=false;
	obj[2]="Banti";
	obj[3]='c';
	for(int r=0;r<obj.length;r++) {
		System.out.println(obj[r]);
	}
	System.out.println("Object array literals using for each");
	
	Object obj1[]={1,"ram",10.0,true};
	for(Object e:obj1) {
		System.out.println(e);
	}
	//ArraysToString 
	System.out.println(Arrays.toString(obj1));
	System.out.println(Arrays.toString(obj));
	System.out.println(Arrays.toString(a));
	System.out.println(Arrays.toString(m));
    
}
}
