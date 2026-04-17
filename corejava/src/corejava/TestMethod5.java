package corejava;

import java.util.Scanner;

public class TestMethod5 {
	static double findarTri(double base, double height) {
		double arfTri = 0.5 * base * height;
		return arfTri;
	}

	static double arfRec(double length, double breadth) {
		double arfRec = length * breadth;
		return arfRec;
	}

	static double arfSq(double side) {
		double arfSq = side * side;
		return arfSq;
	}

	static double arfCir(double radius) {
		double arfCir = Math.PI * radius * radius;
		return arfCir;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter base :");
		double base = sc.nextDouble();
		System.out.println("Enter height :");
		double height = sc.nextDouble();
		double areaofTriangle = findarTri(base, height);
		System.out.println(" Area of triangle :=" + areaofTriangle);
		System.out.println("*****************************************");

		System.out.println("Enter length :");
		double length = sc.nextDouble();
		System.out.println("Enter breadth :");
		double breadth = sc.nextDouble();
		double areaofRec = arfRec(length, breadth);
		System.out.println(" Area of triangle :=" + areaofRec);
		System.out.println("*****************************************");

		System.out.println("Enter side :");
		double side = sc.nextDouble();
		double areaofSq = arfSq(side);
		System.out.println(" Area of triangle :=" + areaofSq);
		System.out.println("*****************************************");

		System.out.println("Enter radius :");
		double radius = sc.nextDouble();
		double areaofCirC = arfCir(radius);
		System.out.println(" Area of triangle :=" + areaofCirC);
		System.out.println("*****************************************");
		sc.close();

	}

}
