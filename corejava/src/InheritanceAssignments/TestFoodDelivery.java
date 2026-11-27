package InheritanceAssignments;

import java.util.Scanner;

class Delivery {
	int deliveryId;
	String partnerName;
	double distance;

	void calDelCharge(double distance) {
		System.out.println("CalculatinDelivery charge");
	}
}

class BikeDel extends Delivery {
	@Override
	void calDelCharge(double distance) {
		System.out.println("Bike Delivery charge: " + (distance * 10));
	}

}

class CycleDel extends Delivery {

	@Override
	void calDelCharge(double distance) {
		System.out.println("Bike Delivery charge: " + (distance * 5));
	}

}

class ExppressDel extends Delivery {
	@Override
	void calDelCharge(double distance) {
		System.out.println("Bike Delivery charge: " + (distance * 20));
	}

}

public class TestFoodDelivery {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Delivery d=new Delivery();
		
		System.out.println("Enter delivery id:");
		int deliveryId=sc.nextInt();
		d.deliveryId=deliveryId;
		
		System.out.println("Enter partner name:");
		String partnerName=sc.nextLine();
		d.partnerName=partnerName;
		
		sc.nextLine();
		System.out.println("Enter distance: ");
		double distance=sc.nextDouble();
		d.partnerName=partnerName;
		

	    System.out.println("\n----- Delivery Details -----");
	    BikeDel b=new BikeDel();
	    b.calDelCharge(distance);
	    CycleDel c= new CycleDel();
	    c.calDelCharge(distance);
	    ExppressDel e=new ExppressDel();
	    e.calDelCharge(distance);

//	    System.out.println("Delivery ID: " + d.deliveryId);
//	    System.out.println("Partner Name: " + d.partnerName);
//	    System.out.println("Distance: " + d.distance);
//	    d.calDelCharge(d.distance);
		
		
	}

}





//package InheritanceAssignments;
//
//import java.util.Scanner;
//
//class Delivery {
//
//    int deliveryId;
//    String partnerName;
//    double distance;
//
//    void calDelCharge(double distance) {
//        System.out.println("Calculating Delivery Charge");
//    }
//
//}
//
//class BikeDel extends Delivery {
//
//    @Override
//    void calDelCharge(double distance) {
//        System.out.println("Bike Delivery Charge: " + (distance * 10));
//    }
//
//}
//
//class CycleDel extends Delivery {
//
//    @Override
//    void calDelCharge(double distance) {
//        System.out.println("Cycle Delivery Charge: " + (distance * 5));
//    }
//
//}
//
//class ExpressDel extends Delivery {
//
//    @Override
//    void calDelCharge(double distance) {
//        System.out.println("Express Delivery Charge: " + (distance * 20));
//    }
//
//}
//
//public class TestFoodDelivery {
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter Delivery ID: ");
//        int id = sc.nextInt();
//
//        sc.nextLine();
//
//        System.out.println("Enter Partner Name: ");
//        String name = sc.nextLine();
//
//        System.out.println("Enter Distance: ");
//        double dist = sc.nextDouble();
//
//        System.out.println("\nSelect Delivery Type:");
//        System.out.println("1. Bike Delivery");
//        System.out.println("2. Cycle Delivery");
//        System.out.println("3. Express Delivery");
//
//        int choice = sc.nextInt();
//
//        Delivery d;
//
//        switch (choice) {
//
//        case 1:
//            d = new BikeDel();
//            break;
//
//        case 2:
//            d = new CycleDel();
//            break;
//
//        case 3:
//            d = new ExpressDel();
//            break;
//
//        default:
//            System.out.println("Invalid Delivery Type");
//            sc.close();
//            return;
//        }
//
//        // Accessing parent class variables
//
//        d.deliveryId = id;
//        d.partnerName = name;
//        d.distance = dist;
//
//        System.out.println("\n----- Delivery Details -----");
//
//        System.out.println("Delivery ID: " + d.deliveryId);
//        System.out.println("Partner Name: " + d.partnerName);
//        System.out.println("Distance: " + d.distance);
//
//        // Calling overridden method
//
//        d.calDelCharge(d.distance);
//
//        sc.close();
//    }
//}
//
























