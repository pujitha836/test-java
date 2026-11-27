package corejava;

public class ConstructorChaining {

	int eId;
	String eName;
	int sal;
	
	ConstructorChaining(){
		this(20,"puji",20000);
	}
	
	ConstructorChaining(int eId, String eName, int sal){
		this.eId=eId;
		this.eName=eName;
		this.sal=sal;
	}

	void display() {
		System.out.println("employee id: "+eId);
		System.out.println("employee name: "+eName);
		System.out.println("employee sal:"+sal);
	}
	
	public static void main(String[] args) {
		ConstructorChaining e1=new ConstructorChaining();
		e1.display();

	}

}









