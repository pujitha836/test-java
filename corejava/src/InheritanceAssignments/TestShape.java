package InheritanceAssignments;

import java.util.Scanner;

class Shappe {
	void area() {
		System.out.println("Area...");
	}
}

class Circle extends Shappe {
	double radius;

	void area() {
		double circleArea = 3.14 * radius * radius;
		System.out.println("Area of Circle is: " + circleArea);
	}
}

class Rect extends Shappe {
	double l, b;

	void area() {
		double RectArea = (l * b);
		System.out.println("Area of Rectangle: " + RectArea);
	}
}

public class TestShape {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Circle c = new Circle();
		System.out.println("Enter the radius value: ");
		c.radius=sc.nextDouble();
		c.area();
		Rect r = new Rect();
		System.out.println("Enter the length value: ");
		r.l=sc.nextDouble();
		System.out.println("Enter the breadth value: ");
		r.b=sc.nextDouble();
		r.area();
	}

}
