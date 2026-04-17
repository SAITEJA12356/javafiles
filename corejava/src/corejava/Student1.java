package corejava;

public class Student1 {
	int id;
	String name;
	float marks;
	void setDetails() {
		this.id =1;
		this.name ="gfghcb";
		this.marks =100.0f;
		
	}
	
	void displayDetails() {
		System.out.println("ID:"+ id);
		System.out.println("NAME:"+ name );
		System.out.println("MARKS:"+ marks);
	}
	public static void main(String[] args) {
		Student1 s1=new Student1();
//		Student1 s2=new Student1();
//		Student1 s3=new Student1();
		
		s1.setDetails();
//		s2.setDetails(456, "karun", 90.5f);
//		s3.setDetails(683, "swamy", 94.5f);
//		
//		s1.displayDetails();
//		s2.displayDetails();
		s1.displayDetails();
		
		

	

}
}
