package corejava;


public class TestDemo1 {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize the method");
		
	}
	void meth() {
		TestDemo1 s3 = new TestDemo1();
		System.out.println(s3);
		System.out.println("s3 obj called");
	}
	public static void main(String[] args) {
		System.out.println("Main method started");
		
		TestDemo1 s=new TestDemo1();
		TestDemo1 s1=new TestDemo1();
		TestDemo1 s2=new TestDemo1();
		TestDemo1 s4  = new TestDemo1();
		
		s1=null;
		s2=s1;
		System.out.println(s); //corejava.Student@1dbd16a6
		System.out.println(s1); //corejava.Student1@7ad041f3
		System.out.println(s2); //corejava.Student1@251a69d7
		s4.meth();
		System.gc();
		
	}

}
