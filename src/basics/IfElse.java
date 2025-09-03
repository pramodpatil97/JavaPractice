package basics;

public class IfElse {

	public static void main(String[] args) {
		//ifelse nested
		int marks=36;
		if (marks>=35) {
			System.out.println("I am passed!");
			if(marks<=80) {
				System.out.println("But I'm not happy......!");
				if(marks>70){
					System.out.println("I will get admission at AISSMS college");
				}
				else {
					System.out.println("I will get admission at Singhgad college");
				}
			}
			
		}
		else {
			System.out.println("I am failed");
		}

	//If-else if-else
		String Browser = "mozila";
		// browser.toLowerCase().trim()
		if (Browser.equals("chrome")) {
			System.out.println("Launch Chrome");
		}
		else if (Browser.equals("safari")) {
			System.out.println("Launch Safari");
		}
		else if (Browser.equals("edge")) {
			System.out.println("Launch Edge");
		}
		else if (Browser.equals("mozila")) {
			System.out.println("Launch Mozila");
		}
		else {
			System.out.println("Please Enter Correct Browser");
		}
		
		

		  //if if if if ....else 
		String browser= "chrome";
	 //browser.toLowerCase().trim()
	if (browser.equals("chrome")) {
		System.out.println("Launch Chrome");
	}
	if (browser.equals("mozila")) {
			System.out.println("Launch Mozila");
		}
    if (browser.equals("firefox")) {
				System.out.println("Launch FireFox");
			}
	if (browser.equals("safari")) {
					System.out.println("Launch Safari");
	                 }
	else {
		System.out.println("Please enter correct browser");
	}
	
	boolean StockMarketHoliday=false;
	if(StockMarketHoliday) {
		System.out.println("AMO Order will placed");
		
	}
	else {
		System.out.println("Market is open you can place normal order");
	}
	}
	
}

	
