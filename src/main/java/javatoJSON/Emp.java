package javatoJSON;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Emp {    // java to json
	int id;
	String name;
	double salary;
	Address loc;


	public Emp(int id, String name, double salary, Address loc) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.loc = loc;
	}


	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + ", loc=" + loc + "]";
	}



	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}
	
	public double getSalary() {
		return salary;
	}

	public Address getLoc() {
		return loc;
	}
	

	public static void main(String[] args)  {

        Address loc = new Address("anna","chennai","tn");
		Emp e1 = new Emp(12,"jai",45000,loc);

		ObjectMapper mapper = new ObjectMapper();
		String json = null;
		try {
			json = mapper.writeValueAsString(e1);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		System.out.println(json);






	}

}

