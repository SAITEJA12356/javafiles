package corejava;

import java.math.BigInteger;
import java.math.RoundingMode;
import java.math.BigDecimal;

public class TestDemo3 {
		BigInteger bi= new BigInteger("2435434");
		BigInteger bi1= new BigInteger("2435");
		BigDecimal bd1= new BigDecimal("2435.434");
		BigDecimal bd2= new BigDecimal("243.5");

	public static void main(String[] args) {
		TestDemo3 t1=new TestDemo3();
		System.out.println(t1.bi.add(t1.bi1));
		System.out.println(t1.bi.subtract(t1.bi1));
		System.out.println(t1.bi.multiply(t1.bi1));
		System.out.println(t1.bi.divide(t1.bi1));
		System.out.println("**************************************");
		System.out.println(t1.bd1.add(t1.bd2));
		System.out.println(t1.bd1.subtract(t1.bd2));
		System.out.println(t1.bd1.multiply(t1.bd2));
		System.out.println(t1.bd2.divide(t1.bd1,2,RoundingMode.HALF_UP));
		
		
	
				

	}

}
