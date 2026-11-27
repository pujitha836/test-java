package corejava;

public class Railway {
	String passengerName;
	int age;
	String source;
	String destination;

	Railway() {
		this("unknown", 0, "unknown", "unknown");
	}

	Railway(String passengerName, int age, String source, String destination) {
		this.passengerName = passengerName;
		this.age = age;
		this.source = source;
		this.destination = destination;
	}

	public static void main(String[] args) {
		Ticket t = new Ticket();
		t.passengerName = "Pujitha";
		t.age = 21;
		t.source="Hyderabad";
		t.destination="Banglore";
		t.noOfTickets=3;
		t.displayDetails();
		t.bookTicket();
		

	}

}

class Ticket extends Railway {
	int noOfTickets;
	double price = 500;

	Ticket() {
		this("unknown", 0, "unknown", "unknown", 0);
	}

	Ticket(String passengerName, int age, String source, String destination, int noOfDays) {
		super("unknown", 0, "unknown", "unknown");
		this.noOfTickets = noOfDays;
	}

	void bookTicket() {
		double ticketAmount = (noOfTickets * price);
		System.out.println("Ticket amount :" + ticketAmount);
		System.out.println("Ticket was successfully booked..!!");
		System.out.println("Happy Journey..!!");
	}

	void displayDetails() {
		System.out.println("-------------Passenger details----------------- ");
		System.out.println("passanger name:" + passengerName);
		System.out.println("Passanger age: " + age);
		System.out.println("Passanger source (Journey starting point): " + source);
		System.out.println("Passanger destination (Journey ending point): " + destination);
		System.out.println("Number of tickets: " + noOfTickets);
		System.out.println("Ticket Price: " + price);
		System.out.println();
	}

}
