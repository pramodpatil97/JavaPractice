package basics;

public class Practice3 {

	public static void main(String[] args) {
		int Number=-11;
		if(Number % 2==0) {
			System.out.println(Number +" is even");
		}
		else {
			System.out.println(Number +" is odd");
		}
	
	String enviroment = "QA Prod";
	switch (enviroment) {
	case "QA": {
		
		System.out.println("This is a QA enviroment");
	}
	break;
	case "Prod":{
		System.out.println("This is a Prod enviroment");
	}
	break;
	case "UAT":{
		System.out.println("This is a UAT enviroment");
	}
	break;
	case "Dev":{
		System.out.println("This is a Dev enviroment");
	}
	break;
	
	default:
		System.out.println("The correct envirment is not selected");
	}

	String Uber = "Mini";
	switch (Uber) {
	case "Sedan": {
		
		System.out.println("Sedan cost is 100rs per hour");
	}
	break;
	case "Mini":{
		System.out.println("Mini cost is 200rs per hour");
	}
	break;
	case "SUV":{
		System.out.println("SUV cost is 300rs per hour");
	}
	break;
	case "Premium":{
		System.out.println("Premium cost is 400rs per hour");
	}
	break;
	
	default:
		System.out.println("Please select right uber car");
	}
	String LoanType = "Housing Loan";
	double salary=60000;
	double interestRate;
	switch (LoanType) {
	case "Housing Loan": {
		interestRate= 8;
		if (salary<3500) {
			System.out.println("You are not applicable for housing loan");
		}
		else {
		 System.out.println("The interest for housing loan is "+interestRate);
		}
	}
	break;
case "Car Loan": {
	interestRate=11;
	System.out.println("The interest for car loan is "+interestRate);
	}
break;
case "Personal Loan": {
	interestRate=12;
	System.out.println("The interest for personal loan is "+interestRate);
	}
break;
case "Education Loan": {
	interestRate=6;
	System.out.println("The interest for education loan is "+interestRate);
	}
break;
	default:
	{
		System.out.println("Please enter correct LoanType");
	}
}
	}
}


