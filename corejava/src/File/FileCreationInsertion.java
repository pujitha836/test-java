package File;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCreationInsertion {

	public static void main(String[] args) throws IOException {
		File f = new File("C:\\Users\\pusul\\OneDrive\\Desktop\\resumes\\Student.txt");
		boolean status = f.createNewFile();
		if (status)
			System.out.println("File created successfully");
		else
			System.out.println("Something went wrong (or) file is already created, please check once...");

		try (FileWriter fw = new FileWriter(f); BufferedWriter bw = new BufferedWriter(fw)) {
			bw.write("Name: Pujitha");
			bw.newLine();
			bw.write("Sno: 123");
		}
		System.out.println("Data Inserted successfully");

		try (FileReader fr = new FileReader(f); BufferedReader br = new BufferedReader(fr)) {
			int n = br.read();
			while (n != -1) {
				System.out.print((char) n+" ");
				n = br.read();
			}
		}

	}

}
