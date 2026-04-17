package corejava;

public class TestDemo {
	static  void method1() {
		System.out.println("Hiii");
	}
	public Object bi1;
	void method2() {
		System.out.println("Bye");
	}
	
	static void method3() {
		System.out.println("King");
	}
	void method4() {
		System.out.println("Dhurandar");
	}
	public static void main(String[] args) {
	System.out.println("Main Method");

	}
	static{
		TestDemo t= new TestDemo();
		t.method1();
		t.method2();
		t.method3();
		t.method4();  
	}
}
