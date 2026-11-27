package corejava;

public class EmployeeMethod {

	public static void main(String[] args) {
		
		
//		String eName;
//		int eId;
//		String eDept;
//		float eSal;
//		int eExp;
//		String eComName;
		EmployeeMethod e=new EmployeeMethod();
		e.empName();
		e.empId();
		e.empDept();
		e.empSal();
		e.empExp();
		e.empCompanyName();

	}
	void empName() {
		String eName="Pujitha";
		System.out.println("Employee name :"+eName);
	}
	void empId() {
		int eId=123;
		System.out.println("Employee Id: "+eId);
	}
	void empDept() {
		String eDept="CSE";
		System.out.println("Employee department: "+eDept);
	}
	void empSal() {
		float eSal=50000f;
		System.out.println("Employee salary: "+eSal);
	}
	void empExp() {
		int eExp=2;
		System.out.println("Employee experience: "+eExp+ " " +"years");
	}
	void empCompanyName() {
		String eComName="Amazon";
		System.out.println("Employee company name: "+eComName);
	}

}
