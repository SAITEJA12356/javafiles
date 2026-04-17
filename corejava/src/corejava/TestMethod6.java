package corejava;

public class TestMethod6 {
	static int getInt() {
		return 10;
	}
	double getDouble() {
		return 65.5;
	}
	char getChar() {
		return 'A';
	}
	float getFloat() {
		return 544.5f;
	}
	short getShort() {
		return 3;
	}
	long getLong() {
		return 98765432456l;
	}
	boolean getBoo() {
		return false;
	}
	byte getByte() {
		return 123;
	}
	void show() {
		
		System.out.println(getInt());
		System.out.println(getDouble());
		System.out.println(getChar());
		System.out.println(getFloat());
		System.out.println(getShort());
		System.out.println(getLong());
		System.out.println(getBoo());
		System.out.println(getByte());
	}
	

	public static void main(String[] args) {
		TestMethod6 s=new TestMethod6();
		s.show();

	}

}
