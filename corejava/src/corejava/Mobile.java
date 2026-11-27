package corejava;

public class Mobile {
	static String brand="OnePlus";
	String model;
	float price;
	int ram;
	static void MobileBrand() {
		System.out.println("Welcome to Oneplus Brand..!!");
	}
	{
		System.out.println("New model details:");
	}
	void BrandDetails() {
		//System.out.println("New model details:");
		System.out.println("Brand Model: "+model);
		System.out.println("Brand Model Price: "+price);
		System.out.println("Brand model Ram:"+ram);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MobileBrand();
		System.out.println();
		
		Mobile m1=new Mobile();
		m1.model="OnePlus Nord ce2";
		m1.price=21000;
		m1.ram=8;
		m1.BrandDetails();
		System.out.println();
		
		Mobile m2=new Mobile();
		m2.model="OnePlus Nord ce3+5G";
		m2.price=24000;
		m2.ram=16;
		m2.BrandDetails();
		System.out.println();
		
		Mobile m3=new Mobile();
		m3.model="OnePlus Nord ce5+5G";
		m3.price=27000;
		m3.ram=16;
		m3.BrandDetails();
		
	}

}
