package corejava;

public class Bank2 {
	static int basicSalary=20000;
	double pf= basicSalary*0.12;
	static int dailyAllowance=100*30;
	double salary=basicSalary+dailyAllowance-pf;
	void display() {
		System.out.println("BASIC SALARY="+ basicSalary);
		System.out.println("PF="+pf);
		System.out.println("DailyAllownace="+ dailyAllowance);
		System.out.println("Salary="+ salary);
	}

	public static void main(String[] args) {
		Bank2 b1=new Bank2();
		b1.display();

	}

}
