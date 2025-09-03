package testing_keywords;

public class BMW extends Car {
	
	int speed=200;
	public BMW() {
		super();
		System.out.println("BMW -- default const...");
	}
	
	public BMW(int i) {
		super(i);
		System.out.println("BMW -- param const..."+ i);
	}
	
	public BMW(int i, int j) {
		super(100,100);
		System.out.println("BMW -- two param const..."+ (i+j));
	}
	public void start() {
		System.out.println("BMW---Start");
	}
	public void getFinalSpeed() {
		System.out.println("BMW speed -->"+speed);//200
		int carSpeed = super.speed;
		System.out.println("car speed -->"+ carSpeed);//100
	}
    public void display() {
    	System.out.println(super.speed);//100
		System.out.println(speed);//200
		super.start();//car start
		stop();//car stop
		start();//BMW start
		System.out.println(super.speed);//100
		super.start();//car start
    	System.out.println(super.price);
    }
}
