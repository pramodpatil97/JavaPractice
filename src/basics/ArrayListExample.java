package basics;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample {

	public static void main(String[] args) {
		ArrayList<Integer> ar = new ArrayList<Integer>();
		ar.add(10); 
		ar.add(15); 
		ar.add(20); 
		ar.add(25); //add without index
		System.out.println(ar.get(2));
		ar.add(2, 17);//add method with index
		System.out.println(ar.get(2));
		System.out.println(ar.size());
		//Iterate ArrayList
		for(int i:ar) {
			System.out.println(i);
		}
		ar.remove(2);
		System.out.println(ar.size());//size
		System.out.println(ar.get(2));//Get method
		System.out.println(ar.set(2, 17));//Set method
		//ar.add(7, 17); AIOBE
		
	
		ArrayList<String> colours= new ArrayList<String>();
		colours.add("Blue");
		colours.add("Green");
		colours.add("violet");
		colours.add("Red");
		
		System.out.println(colours.get(2));
		
		colours.add(2, "Black");
		
		System.out.println(colours.get(2));
		
		System.out.println(colours.size());
		
		System.out.println(colours.get(0));
		
		colours.set(0, "White");
		
		colours.add(ar.size()+1, "pink");
		
		System.out.println(colours.get(4));
		System.out.println("Using forloop");
		for(int c=0;c<colours.size();c++ ) {
			System.out.println(colours.get(c));
		}
		colours.remove(5);
		System.out.println("Using for each");
		 Collections.reverse(colours);
		for(String d:colours) {
			System.out.println(d);
		}
		
		ArrayList<Object> empData = new ArrayList<Object>();
		empData.add("Pramod");
		empData.add('C');
		empData.add(999);
		empData.add(true);
		empData.add(99.00f);
		System.out.println(empData.toString());
		empData.set(3, false);
		System.out.println(empData.toString());

	}

}
