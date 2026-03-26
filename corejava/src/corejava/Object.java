package corejava;

public class Object {
	static int count=0;
Object(){
	count++;
}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Object s1= new Object();
		Object s2= new Object();
		Object s3= new Object();
		Object s4= new Object();
		Object s5= new Object();
		Object s6= new Object();

	System.out.println("No of Objects="+count);
	}

}
