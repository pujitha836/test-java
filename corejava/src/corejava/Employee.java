package corejava;

public class Employee {

	int empId;
	String empName;
	float salary;
	String experience;
	char grade;
	String status;
	void displayEmpDetails() {
		System.out.println("Employee Id: "+empId);
		System.out.println("Employee Name: "+empName);
		System.out.println("Employee Salary: "+salary);
		System.out.println("Employee Experience: "+experience);
		System.out.println("Employee grade: "+grade);
		System.out.println("Employee status: "+status);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1= new Employee();
		e1.empId=101;
		e1.empName="Pujitha";
		e1.salary=30000;
		e1.experience="3yrs";
		e1.grade='A';
		e1.status="permanent";
		System.out.println("-----Employee-1 details->>>");
		e1.displayEmpDetails();
		System.out.println("");
		
		Employee e2= new Employee();
		e2.empId=102;
		e2.empName="Supraja";
		e2.salary=50000;
		e2.experience="4yrs";
		e2.grade='E';
		e2.status="permanent";
		System.out.println("-----Employee-2 details->>>");
		e2.displayEmpDetails();
		System.out.println("");
		
		Employee e3= new Employee();
		e3.empId=103;
		e3.empName="Lavanya";
		e3.salary=60000;
		e3.experience="5yrs";
		e3.grade='O';
		e3.status="permanent";
		System.out.println("-----Employee-3 details->>>");
		e3.displayEmpDetails();
		System.out.println("");
	}

}
