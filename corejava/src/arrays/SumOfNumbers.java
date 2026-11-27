package arrays;

public class SumOfNumbers {

	public static void main(String[] args) {
		int s=0;
		int sum[]=new int[5];
		sum[0]=1;
		sum[1]=3;
		sum[2]=5;
		sum[3]=10;
		sum[4]=12;
		for(int i=0;i<sum.length;i++) {
			s=s+sum[i];
		}
		System.out.println("Sum of elements in an array is: "+s);
	}

}
