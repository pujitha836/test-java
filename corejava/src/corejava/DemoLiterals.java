package corejava;

public class DemoLiterals {

	public static void main(String[] args) {
		// converting primitive to object called as auto-boxing
		int i1 = 123;
		Integer i2 = i1;
		System.out.println(i2);
		// converting object to primitive called as auto un-boxing
		Integer i3 = 456;
		int i4 = i3;
		System.out.println(i4);
		
		
		// integral literals
		int a = 0x12;
		System.out.println(a);
		int b = 0123;
		System.out.println(b);
		float c=123f;
		System.out.println(c);
		float d=0x123af;
		System.out.println(d);
		int e=0b010;
		System.out.println(e);
		
		//decimal literals
		float d1=123f;
		//float d2=0x123.2f;// compiler didn't get whether that f is hexadecimal f or float representing f 
		//float d3=0b101.1f;// binary can't accept decimal values
		float d4=1238;
		System.out.println(d1);
		System.out.println(d4);
		
		
	}

}
