package corejava;

//import java.util.Scanner;

public class NoReturnNoPara {

	public static void main(String[] args) {
		// Scanner sc = new Scanner(System.in);
		NoReturnNoPara m = new NoReturnNoPara();
		m.displayName();
		m.disAge();
		m.disStudentId();
		m.disCollName();
		m.disBranch();
		m.disAddress();
		m.disEmail();
		m.disPhnNo();
		m.disStudentDetails();
		m.dismMarks();
		m.addNums();
		m.subNums();
		m.mulNums();
		m.divNums();
		m.findSqu();
		m.findCube();
		m.calAvg();
		m.calPer();
		m.favBf();
		m.favColor();
		m.favDest();
		m.favDish();
		m.favDress();
		m.favPlace();
		m.favTeacher();

	}

	void displayName() {
		System.out.println("Name Pujitha");
	}

	void disAge() {
		System.out.println("Age is 21");
	}

	void disStudentId() {
		System.out.println("Student Id is 123");
	}

	void disCollName() {
		String collName = "Vignan";
		System.out.println("College name is: " + collName);
	}

	void disBranch() {
		String branch = "ECE";
		System.out.println("Branch is: " + branch);
	}

	void disAddress() {
		String address = "Guntur";
		System.out.println("Address is: " + address);
	}

	void disEmail() {
		String email = "pujitha@gmail.com";
		System.out.println("Email is: " + email);
	}

	void disPhnNo() {
		long phno = 9347497836l;
		System.out.println("Phnine Number is: " + phno);
	}

	void disStudentDetails() {
		System.out.println("Student details:");
	}

	void dismMarks() {
		int marks = 67;
		System.out.println("Marks are: " + marks);
	}

	void addNums() {
		int n1 = 12, n2 = 12;
		System.out.println("sum is: " + (n1 + n2));
	}

	void subNums() {
		float f1 = 23f, f2 = 33f;
		System.out.println("subtraction is: " + (f1 - f2));
	}

	void mulNums() {
		int n3 = 13, n4 = 15;
		System.out.println("MUltiplication is: " + (n3 * n4));
	}

	void divNums() {
		int n5 = 12, n6 = 3;
		System.out.println("Division is: " + (n5 / n6));
	}

	void findSqu() {
		int a = 12;
		System.out.println("Square of the number is: " + (a * a));
	}

	void findCube() {
		int a1 = 12;
		System.out.println("Cube of the number is: " + (a1 * a1 * a1));
	}

	void calAvg() {
		int b1 = 12, b2 = 3;
		System.out.println("Avg of two numbers is: " + (b1 + b2) / 2);
	}

	void calPer() {
		int d1 = 12;
		System.out.println("Percentage of given number is: " + (d1 / 100));
	}
	
	void favTeacher() {
		System.out.println("Fav teacher is fam");
	}
	void favColor() {
		System.out.println("Fav color is orange");
	}
	void favDish() {
		System.out.println("Fav dish is amma's all dish");
	}
	void favBf() {
		System.out.println("Fav Bf is my sis @yam's");
	}
	void favPlace() {
		System.out.println("Fav place is my home");
	}
	void favDress() {
		System.out.println("Fav dress is long skirts");
	}
	void favDest() {
		System.out.println("Not yet decided");
	}
	
	

}
