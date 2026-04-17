package corejava;

import java.util.Scanner;

public class TestMethod7 {
	static int getAdd(int a, int b) {
		int getAdd = a + b;
		return getAdd;
	}

	static int getSub(int a, int b) {
		int getsub = a - b;
		return getsub;
	}

	static int getMul(int a, int b) {
		int getMul = a * b;
		return getMul;
	}

	static int getDiv(int a, int b) {
		int getDiv = a / b;
		return getDiv;
	}

	public static void main(String[] args) {
		int a = getAdd(5, 5);
		int b = getSub(a, 8);
		int c = getMul(b, 7);
		int d = getDiv(c, 7);

		System.out.println("Addition="+a);
		System.out.println("SUB="+b);
		System.out.println("MUl="+c);
		System.out.println("Div="+d);
	}

}
