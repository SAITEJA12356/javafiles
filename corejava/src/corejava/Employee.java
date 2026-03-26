package corejava;

public class Employee {
	 String employeeName;
	 int empoyeeId;
	 int salary;
	 
	public static void main(String[] args) {
	double pf,gst,da;
		Employee e1 = new Employee();
		e1.employeeName = "KarunTeja";
		e1.empoyeeId = 24343;
		e1.salary = 60000;
		pf =e1.salary*0.3;
		gst=e1.salary*0.7;
		da=e1.salary*0.5;
	
		System.out.println(e1.employeeName);
		System.out.println(e1.empoyeeId);
		System.out.println(e1.salary);
		System.out.println("pf="+pf);
		System.out.println("GST="+gst);
		System.out.println("da="+da);
		

	}

}
