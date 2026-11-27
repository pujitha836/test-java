package corejava;

public class Movie {

	int movieId;
	String movieName;
	String heroName;
	int avbSeats;
	static String theatreName;
	static String managerName;

	void displayMovieDetails() {

		System.out.println("Movie Name: " + movieName);
		System.out.println("Released Year: " + heroName);
		System.out.println("Ticket Price: " + avbSeats);
		System.out.println();

	}

	void bookSeats() {
		avbSeats--;
		System.out.println("Remaining available seats: " + avbSeats);
	}

	static void displayTheatreDetails() {
		System.out.println("Theatre Name: " + theatreName);
		System.out.println("Manager Name: " + managerName);
	}

	static void changeManager() {
		managerName = "Sukumar Raane";
		System.out.println("Updated name of manager: " + managerName);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		theatreName = "sini Square";
		managerName = "Durga Raani";

		Movie m1 = new Movie();
		m1.movieName = "Nanna";
		m1.heroName = "Vikram";
		m1.avbSeats = 100;
		System.out.println("----------Movie 1 details-----------");
		m1.displayMovieDetails();
		displayTheatreDetails();
		m1.bookSeats();
		System.out.println();

		Movie m2 = new Movie();
		m2.movieName = "Detective";
		m2.heroName = "Vishal";
		m2.avbSeats = 150;
		System.out.println("----------Movie 2 details-----------");
		m2.displayMovieDetails();
		changeManager();
		m2.bookSeats();
		System.out.println();

		Movie m3 = new Movie();
		m3.movieName = "Cobra";
		m3.heroName = "Vikram";
		m3.avbSeats = 200;
		System.out.println("----------Movie 3 details-----------");
		m3.displayMovieDetails();
		displayTheatreDetails();
		m3.bookSeats();

	}

}
