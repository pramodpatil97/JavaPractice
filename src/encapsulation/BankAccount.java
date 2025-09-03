package encapsulation;

public class BankAccount {
	private String owner;
	private int accountNumber;
	private double balance;

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	public void deposit(double addMoney) {
		if(addMoney>0) {
			balance+=addMoney;
		}
		else {
			System.out.println("Invalid deposit");
		}
	}
	public void withdraw(double withdrawMoney) {
		if(withdrawMoney>0&& balance>=0) {
			balance-=withdrawMoney;
		}
		else {
			System.out.println("Invalid withdrawal");
		}
	}
	public void printStatement() {
		System.out.println("Owner Name = "+owner);
		System.out.println("Account Number = "+accountNumber);
		System.out.println("Balance = "+balance);
	}

	public static void main(String[] args) {
		BankAccount bk = new BankAccount();
		bk.setAccountNumber(81769564);
		bk.setOwner("Pramod Patil");
		bk.setBalance(777.00);
		bk.printStatement();
		bk.deposit(223.00);
		bk.printStatement();
		bk.deposit(00);
		bk.withdraw(900);
		bk.printStatement();
		bk.withdraw(-77);

	}

}
