package corejava;

public class Testconstruct {
	String brand;
	double price;
	Testconstruct (){
		 brand="Benz";
		 price=1000.000;
 }
	void display() {
		System.out.println("BRAND="+brand);
		System.out.println("PRICE="+price);
		
	}
	
	
	
	public static void main(String[] args) {
		Testconstruct t=new Testconstruct();
		t.display();
		

	}

}
