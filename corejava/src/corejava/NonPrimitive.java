package corejava;

public class NonPrimitive {
	String sId;
	String sName;
	Character gender;
	String branchName;
	static String collegeName="Vignan university";

	void displayStudentDetails() {
		System.out.println("Student Id: " + sId);
		System.out.println("Student Name: " + sName);
		System.out.println("Student gender: " + gender);
		System.out.println("Student branch name: " + branchName);
		System.out.println("Student college name: " + collegeName);
	}

	public static void main(String[] args) {
		
		//collegeName="Lara";
		
		NonPrimitive s1=new NonPrimitive();
		s1.sId="221FA04152";
		s1.sName="pujitha";
		s1.gender='F';
		s1.branchName="CSE";
		s1.displayStudentDetails();
		System.out.println();
		
		NonPrimitive s2=new NonPrimitive();
		s2.sId="221FA04161";
		s2.sName="supraja";
		s2.gender='F';
		s2.branchName="CSE-AI";
		s2.displayStudentDetails();
		System.out.println();
		
		
	}

}
