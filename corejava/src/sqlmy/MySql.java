package sqlmy;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class MySql {

	public static void main(String[] args) {

		try {
			// 1. driver loading/register
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2. connection establish
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch77", "root", "Pooji@7836");

			// 3. statements creation
			Statement st = con.createStatement();

			// 4. result
			int n = st.executeUpdate("insert into stu values(1, 'pujitha', 'B-Tech', 'CSE', '8.8')");
			if (n > 0) {
				System.out.println(n + ": rows affected");
			} else {
				System.out.println("Something went wrong");
			}
			// 5. connection close
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
