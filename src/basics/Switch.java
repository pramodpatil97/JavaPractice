package basics;

public class Switch {

	public static void main(String[] args) {
		String browser="firefox";
		switch(browser.toLowerCase().trim()){
		case("chrome"):
			System.out.println("Launch Chrome");
		break;
		case("safari"):
			System.out.println("Launch Safari");
		break;
		case("mozila"):
			System.out.println("Launch Maozila");
		break;
		case("firefox"):
			System.out.println("Launch fireFox");
		break;
		default:
			System.out.println("Please enter correct browser name");
		break;
		}
		
		char alpha='A'; //in char we can't use toLowercase method
		String str = String.valueOf(alpha);//convert char to string
		switch (str.toLowerCase()) {
		case "a":
			System.out.println("Alpha is vowel");
		break;
		case "e":
			System.out.println("Alpha is vowel");
		break;
		case "i":
			System.out.println("Alpha is vowel");
		break;
		case "o":
			System.out.println("Alpha is vowel");
		break;
		case "u":
			System.out.println("Alpha is vowel");
		break;
		default:
			System.out.println("Alpha is consonant");
		break;
		}
	}

}
