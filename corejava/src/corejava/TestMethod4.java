package corejava;

import java.util.Scanner;

public class TestMethod4 {
	static double totalAmount(double price, double quantity) {
		double totalAmount = price * quantity;
		return totalAmount;
	}

	static double discountAmount(double totalAmount, double discount) {
		double discountAmount = totalAmount * discount / 100;
		return discountAmount;
	}

	static double afterdiscount(double totalAmount, double discountAmount) {
		double afterDiscount = totalAmount - discountAmount;
		return afterDiscount;
	}

	static double totalBill(double afterDiscount, double deliveryCharge) {
		double totalBill = afterDiscount + deliveryCharge;
		return totalBill;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter price");
		double price = sc.nextDouble();
		System.out.println("Enter quantity");
		double quantity = sc.nextDouble();
		double total = totalAmount(price, quantity);
		System.out.println("Total Amount=" + total);

		System.out.println("Enter Discount");
		double discount = sc.nextDouble();
		double discountAmt = discountAmount(total, discount);
		double afterdiscAmt = afterdiscount(total, discountAmt);
		System.out.println("Amount afterDiscount=" + afterdiscAmt);

		System.out.println("Enter Delivery charge:");
		double deliverycharge = sc.nextDouble();
		double finalBill = totalBill(afterdiscAmt, deliverycharge);
		System.out.println("Final Bill=" + finalBill);

	}

}
