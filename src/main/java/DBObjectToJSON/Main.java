package DBObjectToJSON;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {  // DB data to json

	public static void getdata() throws SQLException,IOException {
		Connection con = DBConnection.getConnection();
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("Select * from emp");

		List<Employee> emp = new ArrayList<>();

		while(rs.next()) {

			int id =	rs.getInt(1);
			String name =	rs.getString(2);
			double salary =	rs.getDouble(3);

			emp.add(new Employee(id,name,salary));

		}

		// convert into JSON
		ObjectMapper mapper =  new ObjectMapper();

		mapper.writerWithDefaultPrettyPrinter().writeValue(new FileOutputStream("D:\\dummydata\\DBData.txt"), emp);

		System.out.println("DBdata added in the json file");

	}


	public static void main(String[] args) {

		try {
			Main.getdata();
		} catch (SQLException  | IOException e) {
			e.printStackTrace();


		}
	}
}

