package constructor;

public class Rectangle {
	double length;
	double width;
	public Rectangle(double length,double width) {
		this.length=length;
		this.width=width;
		
	}

	public static void main(String[] args) {
		Rectangle r = new Rectangle(5.5, 8.9);
		System.out.println(r.width+" "+r.length);
		System.out.println(r.width+r.length);
		System.out.println("Area of Rectangle = "+r.width*r.length);
		System.out.println(r.width/r.length);

	}

}
