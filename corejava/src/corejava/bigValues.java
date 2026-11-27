package corejava;
import java.math.BigDecimal;
import java.math.BigInteger;

public class bigValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BigInteger b1=new BigInteger("1000000000000");
		BigInteger b2=new BigInteger("2344444444444");
		BigInteger sum=b1.add(b2);
		BigInteger mul=b1.multiply(b2);
		System.out.println("sum is: "+sum);
		System.out.println("Multiplication is: "+mul);
		
		BigDecimal d1=new BigDecimal("23444.4444444432333");
		BigDecimal d2= new BigDecimal("34560000.677777777");
		BigDecimal dsum=d1.add(d2);
		BigDecimal dmul= d1.multiply(d2);
		System.out.println("Sum of BigDecimals is: "+dsum);
		System.out.println("Multiplication of BigDecimals is: "+dmul);
	}

}
