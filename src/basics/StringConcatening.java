package basics;

public class StringConcatening {

	public static void main(String[] args) {
		int a = 1;
		int b =3;
		System.out.println(a+b);//4
		String c="Pramod";
		System.out.println(c+b+a);//Pramod31
		System.out.println(b+a+c);//4Pramod
		System.out.println(b+c+a);//3Pramod1
		System.out.println(c+a+b);//Pramod13
		System.out.println(c+(a+b));//Pramod4
		double d=8.31;
		double d1=81.31;
		System.out.println(c+(a+b)+(d+d1));//Pramod489.62
		System.out.println(c+(d+d1));//Pramod89.62
		System.out.println(c+a+b+(d+d1));//Pramod1389.62
		System.out.println(c+(a+b)+d+d1);//Pramod48.3181.31
		float f=3.1f;
		float f1=49.999f;
		System.out.println(c+f+f1);//Pramod3.149.999
		System.out.println(c+f+f1+d+d1);//Pramod3.149.9998.3181.31
		System.out.println(f+f1+d+d1+c);//142.7189990234375Pramod
		System.out.println(c+(f+f1)+(d+d1));//Pramod53.09989.62
		System.out.println(c+(f+f1+d+d1));//Pramod142.7189990234375
		
		char ch='a';
		char cf='b';
		//ascii value a-z=97to122, A-Z=65to90, 0-9=48to57
		System.out.println(c+ch);//Pramoda
		System.out.println(c+(ch));//Pramoda
		System.out.println(c+(ch+cf));//Pramod195 using arthmetic operators hence it will take ascii value 
		System.out.println((char)97.7f);//a
		System.out.println("Your total value is;"+(ch+cf));//Your total value is;195
		boolean flag=true;
		System.out.println("Your total value is;"+(ch+cf)+flag);//Your total value is;195true
		char yh=99;
		char th='d';
		System.out.println("Your total value is;"+(ch+cf)+flag+"   "+yh);
		System.out.println(c+ (byte)ch + (byte)cf + (a + b));
		System.out.println(c+ ch + cf + (a + b));
		System.out.println(c+ ch + cf + a + b);
		System.out.println(c+ (ch + cf) + a + b);
		System.out.println(c+ (ch + cf + a + b));
		System.out.println(ch + cf + a + b+c);
		System.out.println(th+0+c);
		System.out.println((byte)th+c);
		System.out.println(th/b+c);
		System.out.println(c+th/b);
	}

}
