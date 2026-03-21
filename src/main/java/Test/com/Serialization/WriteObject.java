package Test.com.Serialization;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class WriteObject {  // ser ..

	public static void main(String[] args) {

		Employees  empList[] = {(new Employees(101,"infran",45000,"sales","chennai")),
				(new Employees(102,"nike",60000,"developer","hydrabad")),
				(new Employees(103,"luna",30000,"testing","salem")),
				(new Employees(104,"murali",95000,"datascience","delhi")),
				(new Employees(105,"kishore",70000,"developer","mumbai")),
		};

          try {
        	  
        	  FileOutputStream file = new FileOutputStream("D:\\dummydata\\Employee.txt",true);
        	  ObjectOutputStream source = new ObjectOutputStream(file);
        	  
        	  source.writeObject(empList);
        	  System.out.println("object successfully loaded..");
        	  
        	  
        	  
        	  
        	  
          }
          catch(Exception ex) {
        	  ex.getMessage();
          }

	}

}
