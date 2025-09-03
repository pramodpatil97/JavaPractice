package basics;

public class DoWhile {
	
	//Initialization>execution>increment/decrement>condition
	//do-while loop will check condition at the end of the block so it will be executed minimum 1 time.

	public static void main(String[] args) {
       int i=0;
		do
		{
			System.out.println(i);
			i++;
		}
		while (i<10);
		
		System.out.println("Ascii Values");
		
	char ch='a';
	do
	{
		System.out.println(ch+" = "+(byte)ch);
		
		ch++;
	}
	while (ch<='z');
	
	}
}
