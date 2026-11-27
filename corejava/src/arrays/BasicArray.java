package arrays;

public class BasicArray {
	public static void main(String args[]) {
		String a[]=new String[5];
		a[0]="Pujitha";
		a[1]="yamini";
		a[2]="hari";
		a[3]="jyothi";
		a[4]="naga";
		System.out.println("Elements in the String array are: ");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	}

}
