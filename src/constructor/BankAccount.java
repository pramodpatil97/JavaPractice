package constructor;

public class BankAccount {
	private int accountNumber;
	private double balance;
	//Set account number
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
    // return account number by using get method
	public int getAccountNumber() {
		return accountNumber;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	public double getBalance() {
		return balance;
	}

	public BankAccount(int accountNumber, double balance) {
		
		this.setAccountNumber(accountNumber);
		this.setBalance(balance);
	}
	public void deposit(double amount) {
	if(amount>0) {
		balance+=amount;
	}
	else {
		System.out.println("Invalid Deposit.");
	}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance-=amount;
		}
		else {
			System.out.println("Invalid Withdrawal.");
		}
	}

	public static void main(String[] args) {
		BankAccount bk = new BankAccount(789789,8798.00);
		System.out.println("Account Number "+bk.getAccountNumber());
		System.out.println("Account Balance "+bk.getBalance());
		System.out.println("Account Details After deposit");
    	bk.deposit(400.00);
		System.out.println("Account Number "+bk.getAccountNumber());
		System.out.println("Account Balance "+bk.getBalance());
		System.out.println("Account Details After Withdrawal");
		bk.withdraw(400.00);
		System.out.println("Account Number "+bk.getAccountNumber());
		System.out.println("Account Balance "+bk.getBalance());
		bk.deposit(-400.00);
		System.out.println("Account Number "+bk.getAccountNumber());
		System.out.println("Account Balance "+bk.getBalance());
		System.out.println("Account Details After Withdrawal");
		bk.withdraw(400000.00);
		System.out.println("Account Number "+bk.getAccountNumber());
		System.out.println("Account Balance "+bk.getBalance());
	
		

	}


}
