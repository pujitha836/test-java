package corejava;

public class LibraryBook {

	int count=0;
	int bookId;
	String bookName;
	String authorName;
	int avbCopies;
	static String libName;
	static String librarianName;

	public static void main(String[] args) {
		LibraryBook book1=new LibraryBook();
		
		book1.bookId=123;
		book1.bookName="Maths";
		book1.authorName="Srinivasa Ramanujan";
		book1.avbCopies=20;
		libName="NTR Library";
		book1.librarianName="Dr. Shasi Kumar";
		
		LibraryBook book2=new LibraryBook();
		
		book2.bookId=321;
		book2.bookName="Science";
		book2.authorName="Thomos";
		book2.avbCopies=10;
		libName="Vidya Bhavan Library";
		//book2.librarianName="Dr. Vishu Vardhan";
		
		book1.displayBookDetails();
		book1.displayLibraryDetails();
		book1.issueBook();
		book1.issueBook();
		System.out.println();
		book2.displayBookDetails();
		book2.displayLibraryDetails();
		book2.changeLibrarian();
		book2.issueBook();
	
		
		
	}

	void displayBookDetails() {
		System.out.println("Book Id: " + bookId);
		System.out.println("Book name: " + bookName);
		System.out.println("Author Name: " + authorName);
		System.out.println("Total Available Copies:" + avbCopies);
	}

	void displayLibraryDetails() {
		System.out.println("Library Name:" + libName);
		System.out.println("Librarian Name: "+ librarianName);
	}
	
	void issueBook() {
		avbCopies--;
		count++;
		System.out.println("Total no.of books issued:"+count);
		System.out.println("Remaining total copies: "+avbCopies);
	}
	
	void changeLibrarian()
	{
		librarianName="Vidya Bhavan Library";
		System.out.println("Changed librarian name:"+librarianName);
	}

}
