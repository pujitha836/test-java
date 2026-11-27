package corejava;

public class AssigningClassAndLocalVariables {
	String empName;
	int sal;
	String cmpName;
	
	AssigningClassAndLocalVariables(String empName, int sal,String cmpName){
		this.empName=empName;
		this.sal=sal;
		this.cmpName=cmpName;
	}
	
	void display() {
		System.out.println("Employee name: "+empName);
		System.out.println("Salary: "+sal);
		System.out.println("Company name: "+cmpName);
	}

	public static void main(String[] args) {
		AssigningClassAndLocalVariables v1=new AssigningClassAndLocalVariables("pujitha",20000,"Wipro");
		v1.display();
		
	}

}
