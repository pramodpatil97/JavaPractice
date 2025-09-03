package basics;

public class Practice4 {
	
	public static void main(String[] args) {
	int x=5;
	int y=10;
	if (x>0&&y>0&&x<10&&x*2<=y) {
		System.out.println("Handsome bhaskar");
	}
	else {
		System.out.println("400");
	}
	
	boolean isUsernameCorrect=true;
	boolean isPasswordCorrect=true;
	if(isUsernameCorrect&&isPasswordCorrect) {
	System.out.println("User succesfully Logged In");
	}
	else if(isUsernameCorrect||isPasswordCorrect){
		System.out.println("Incorrect username or password");
	}
	else {
		System.out.println("Incorrect username and password");
	}
		
	
	byte voterAge=22;
	String nationality="Pakistan";
	if(voterAge>=18&&nationality=="Indian") {
		System.out.println("voter age is "+voterAge+" and nationality is "+nationality+" so eligible for voting!");
			
		}
	else if(voterAge<18) {
		
		System.out.println("voter age is "+voterAge+" so not eligible for voting!");
		
	}
	else {
		System.out.println("voter age is "+voterAge+" but nationality is "+ nationality+" so not eligible for voting!");

	}
     int totalPurchaseAmount=21000;
     boolean isUserPremiumMember=true;
     if(totalPurchaseAmount>2000||isUserPremiumMember) {
    	 System.out.println("you are a eligible for discount (||)");
     }
     else {
    	 System.out.println("you are not eligible for discount(||");
     }
     
     boolean isUser=true;
     boolean isAdmin=true;
     int isAccessLeval=7;
    if(isAdmin && isUser && isAccessLeval>5) {
    	 System.out.println("user can access secure database");
     }
    else {
    	System.out.println("Access denied");
    }
    System.out.println("----------------");
    int p=10;
	
	  if(p>5||printMessage()) { System.out.println("Condition passed (||)"); }
	 
    if(p<5|printMessage()) {
    	System.out.println("Condition passed (|)");
    }
    
   }
	public static boolean printMessage() {
		System.out.println("Inside printMessage");
		return false;
	}
}

	


