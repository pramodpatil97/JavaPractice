package basics;

public class DataType {
	byte b1;
	short s1;
	int i1;
	long l1;
	float f1;
	double d1;
	boolean t1;
	char c1;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte b = 10;
		short s = 150;
		int i=4481725;
		long l = 781925456367L;
		float f = 77.5464F;
		double d = 65.817252674;
		boolean t = true;
		boolean a = false;
		char c = 'p';
		System.out.println(b);
		System.out.println(s);
		System.out.println(i);
		System.out.println(l);
		System.out.println(f);
		System.out.println(d);
		System.out.println(t);
		System.out.println(a);
		System.out.println(c);
		System.out.println((char)48+""+(char)49);
        
		System.out.println("-------Default Values--------");
		DataType dv = new DataType();
		System.out.println("byte "+dv.b1);
		System.out.println("short "+dv.s1);
		System.out.println("int "+dv.i1);
		System.out.println("long "+dv.l1);
		System.out.println("float "+dv.f1);
		System.out.println("double "+dv.d1);
		System.out.println("boolean "+dv.t1);
		System.out.println("char "+dv.c1);
		
	}

}
