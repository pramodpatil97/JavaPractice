package basics;

public class TypeCasting {

	public static void main(String[] args) {
		//Widening lower data type conversion to higher data type No need Explicit casting
		//byte>short>int>long>float>double
		byte myByte=10;
		System.out.println(myByte);
		short myShort= myByte;
		System.out.println(myShort);
	    int myInt= myShort;
		System.out.println(myInt);
		long myLong= myInt;
		System.out.println(myLong);
		float myFloat= myLong;
		System.out.println(myFloat);
		float myDouble = myFloat;
		System.out.println(myDouble);
		
		char myChar= 'A';
		System.out.println(myChar);
	    int myCharInt=myChar;
	    System.out.println(myCharInt);
		
		//Narrowing higher data type conversion to lower data type need explicit casting
		//double>float>long>int>short>byte
		
		double myDoubleN = 20;
		System.out.println(myDoubleN);
		float myFloatN= (float) myDoubleN;
		System.out.println(myFloatN);
		long myLongN= (long) myFloatN;
		System.out.println(myLongN);
		int myIntN= (int) myLongN;
		System.out.println(myIntN);
		short myShortN= (short) myIntN;
		System.out.println(myShortN);
		byte myByteN=(byte) myShortN;
		System.out.println(myByteN);
		 char myCharacter = 'F';
		 byte myByteFromChar = (byte) myCharacter;  
		 System.out.println(myByteFromChar);
		 
		 int p=-140;
		 byte q=(byte) p;
		 System.out.println(q);
		 
		System.out.println("----------");
		float f =1222.99f;
		long l = (long) f;
		int i = (int) l;
		short s =(short)i;
		byte b = (byte)s;
		System.out.println(f);
		System.out.println(l);
		System.out.println(i);
		System.out.println(s);
		System.out.println(b);
		
		char ch='a';
		byte bh=(byte) ch;
		short sh=(short) ch;
		int ih=ch;
		float fh=ch;
		double dh=fh;
		System.out.println(bh);
		System.out.println(ih);
		System.out.println(sh);
		System.out.println(fh);
		System.out.println(dh);
		
		float ls=98.3f;
		char cf=(char) ls;
		System.out.println(ls);
		System.out.println(cf);
		long ks=cf;
		System.out.println(ks);
		
	}

}
