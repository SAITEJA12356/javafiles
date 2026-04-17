package corejava;

public class TestMethod {
	int getInt() {
		return 10;
	}

	double getDouble() {
		return 989.8;
	}

	float getFloat() {
		return 5656f;
	}

	boolean getBoolean() {
		return true;
	}

	long getLong() {
		return 987654356789l;
	}

	byte getByte() {
		return 5;
	}

	short getShort() {
		return 24;
	}

	char getChar() {
		return 'A';
	}

	void show() {
		System.out.println("int value=" + getInt());
		System.out.println("Double value=" + getDouble());
		System.out.println("Float value=" + getFloat());
		System.out.println("Boolean value=" + getBoolean());
		System.out.println("Long value=" + getLong());
		System.out.println("Byte value=" + getByte());
		System.out.println("Short value=" + getShort());
		System.out.println("Character value=" + getChar());
	}

	public static void main(String[] args) {
		TestMethod t = new TestMethod();
		t.show();

	}

}
