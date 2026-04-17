package corejava;

public class Bank1 {
	static int accountNO=100;
	String name;
	int balance;
	
	void display() {
		System.out.println("Account no="+ accountNO);
		System.out.println("NAME="+ name);
		System.out.println("BALANCE="+ balance);
	}
	{
		accountNO++;
	}

	public static void main(String[] args) {
		Bank1 b1=new Bank1();
	
		b1.name="saiteja";
		b1.balance=10000;
		b1.display();
		
		
		Bank1 b2=new Bank1();
		
		b2.name="swamy";
		b2.balance=10000;
		b2.display();
		
		
Bank1 b3=new Bank1();
		
		b3.name="karun";
		b3.balance=100030;
		b3.display();
		
		

	}

}
