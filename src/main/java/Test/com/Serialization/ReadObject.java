package Test.com.Serialization;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ReadObject {  // de ser ..
	
	public static void main(String[] args) throws ClassNotFoundException {
		
		try {
			FileInputStream file = new FileInputStream("D:\\dummydata\\Employee.txt");
			ObjectInputStream source = new ObjectInputStream(file);
			
			
			Employees emp[] = (Employees[]) source.readObject();
			
			ObjectMapper mapper = new ObjectMapper();
			
			for(Employees e : emp) {
			
//		   String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(e);
		   //   System.out.println(json);  console
				
		   mapper.writerWithDefaultPrettyPrinter().writeValue(new FileOutputStream("D:\\dummydata\\JsonEmployee1.json",true), e);
		   System.out.println("success");
		          
			}

				
		}
		catch(IOException ex) {
			ex.getMessage();
		}
		
	}

}
