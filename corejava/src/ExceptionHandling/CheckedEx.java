// IOException:
// checked Exception---->> whenever we calls the creteNewFile() without throws or try/catch
// unchecked exception----->> if the file path is wrong in createNewFile()

//FileNotFoundException:
// checked Exception---->> 
// unchecked exception----->> if the file path is wrong in createNewFile()







package ExceptionHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class CheckedEx {

	public static void main(String[] args) throws IOException, InterruptedException {

		// if the file path is wrong then the exception will be unchecked
		// exception(Runtime exception)
		File f = new File("C:\\Users\\pusul\\OneDrive\\Desktop\\resumes\\javaException.txt");

		// whenever we calls the creteNewFile() without throws or try/catch
		// then the exception is checked exception(compile time exception)
		boolean status = f.createNewFile();
		if (status) {
			System.out.println("File is created successfully");
		} else {
			System.out.println("Please check once");
		}
		FileReader fr = new FileReader(f);
		int n = fr.read();
		while (n != -1) {
			// whenever we use thread class then the exception will be checked exception so
			// to satisfy
			// compiler we used InterruptedException in throws
			Thread.sleep(300);
			System.out.print((char) n);
			n = fr.read();
		}

	}

}
