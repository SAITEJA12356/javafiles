package corejava;

import java.util.Scanner;

public class TestMethod1 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		showAge(age);

	}

	static void showAge(int age) {
		System.out.println("AGE=" + age);
	}
}
