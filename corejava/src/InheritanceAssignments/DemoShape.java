package InheritanceAssignments;

class Shape {
	private int l;
	private int b;

	public void area(int l, int b) {
		System.out.println(l * b);
	}
}

class Triangle extends Shape {
	@Override
	public void area(int l, int b) {
		System.out.println("The area of Triangle: " + (0.5 * l * b));
	}
}

class Rectangle extends Shape {
	@Override
	public void area(int l, int b) {
		System.out.println("The area of Rectangle: " + (l * b));
	}
}

public class DemoShape {

	public static void main(String[] args) {
		Triangle t=new Triangle();
		t.area(2, 3);
		Rectangle r=new Rectangle();
		r.area(10, 20);
	}

}
