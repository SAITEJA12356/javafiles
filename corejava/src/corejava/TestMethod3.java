package corejava;
import java.util.Scanner;
public class TestMethod3 {
	static void add(int a,int b) {
		System.out.println("Addition="+(a+b));
	}
	static void sub(int a,int b) {
		System.out.println("Subtraction="+ (a-b));
	}
	static void mul(int a,int b) {
		System.out.println("Multplication="+ a*b);
	}
	static void div(int a,int b) {
		System.out.println("Division="+ a/b);
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your numbers:");
	int a= sc.nextInt();
	int b= sc.nextInt();
	 add(a,b);
	 sub(a,b);
	 mul(a,b);
	 div(a,b);
	 

	}

}
