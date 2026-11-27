package corejava;

public class Student {

	String sName;
	int age;
	int admissionYear;
	int rollNo;
	long mobNo;
	float attPer;
	static int totalFee;
	char grade;
	String status;
	String sId;
	int feePaid;
	
	void displayStudentDetails() {
		System.out.println("Student Name: "+sName);
		System.out.println("Student age: "+age);
		System.out.println("Student joined year(Admission Year): "+admissionYear);
		System.out.println("Student Roll Number: "+rollNo);
		System.out.println("Student Mobile Number: "+mobNo);
		System.out.println("Student Attendance Percentage:"+attPer);
		System.out.println("Student total fee: "+totalFee);
		System.out.println("Student grade: "+grade);
		System.out.println("Student status: "+status);
		System.out.println("Student Id: "+sId);
		System.out.println("Student Fee Paid Amount: "+feePaid);
		System.out.println("");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		totalFee=260000;
		Student s1=new Student();
		s1.sName="Pujitha";
		s1.age=21;
		s1.admissionYear=2022;
		s1.rollNo=152;
		s1.mobNo=9347497836L;
		s1.attPer=92.1f;
		s1.grade='B';
		s1.status="Pass";
		s1.sId="221FA04152";
		s1.feePaid=150000;
		System.out.println("-------------Student 1 details----------------");
		s1.displayStudentDetails();
		
		Student s2=new Student();
		s2.sName="Yamini";
		s2.age=18;
		s2.admissionYear=2026;
		s2.rollNo=92;
		s2.mobNo=9347190607L;
		s2.attPer=94.1f;
		s2.grade='A';
		s2.status="Pass";
		s2.sId="25CS04092";
		s2.feePaid=90000;
		System.out.println("--------------Student 2 details----------------");
		s2.displayStudentDetails();
		
	}

}
