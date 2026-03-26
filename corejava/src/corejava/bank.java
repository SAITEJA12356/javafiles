package corejava;

public class bank {
	int accountNumber;
	String accountHolderName;
	int balance;
	static String branch;
	static String bankName;

	public static void main(String[] args) {
		bank b = new bank();
		b.accountHolderName = "Saiteja";
		b.accountNumber = 537653775;
		b.balance = 565665;
		bank b1 = new bank();
		b1.accountHolderName = "Karun";
		b1.accountNumber = 536665654;
		b1.balance = 4343123;
		bank b2 = new bank();
		b2.accountHolderName = "Swamy";
		b2.accountNumber = 536634454;
		b2.balance = 4673123;

		System.out.println(b.accountHolderName);
		System.out.println(b.accountNumber);
		System.out.println(b.balance);
		System.out.println(b1.accountHolderName);
		System.out.println(b1.accountNumber);
		System.out.println(b1.balance);
		System.out.println(b2.accountHolderName);
		System.out.println(b2.accountNumber);
		System.out.println(b2.balance);
		System.out.println("Branch: Hyderabad");
		System.out.println("Bank Name: HDFC");

	}

}
