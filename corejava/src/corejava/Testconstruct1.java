package corejava;

public class Testconstruct1 {
	int id;
	String name;
	String course;
	long phoneNumber;
	
	Testconstruct1(int id1,String name1,String course1,long phoneNumber1){
		System.out.println("hai");
		id=id1;
		name=name1;
		course=course1;
		phoneNumber=phoneNumber1;
	}
	
	public static void main(String[] args) {
		Testconstruct1 t= new Testconstruct1(1,"saiteja","cse",9705285689l);
		t.show();
		
	}
	void show() {
		System.out.println("ID="+id);
		System.out.println("NAME="+name);
		System.out.println("Course="+course);
		System.out.println("PhNo="+phoneNumber);
	}

}
