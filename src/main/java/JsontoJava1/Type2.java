package JsontoJava1;

import java.io.File;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Type2 {

    public static void main(String[] args) {

        try {

            ObjectMapper mapper = new ObjectMapper();

            File file = new File("D:\\dummydata\\EmployeeManagement.json");

            company company = mapper.readValue(file, company.class);

            System.out.println("Company Name: " + company.getCompany());

            for (employee e : company.getEmployees()) {

                System.out.println("\nEmployee ID: " + e.getId());
                System.out.println("Name: " + e.getName());
                System.out.println("Role: " + e.getRole());

                System.out.println("Skills: " + e.getSkills());

                System.out.println("Projects:");

                for (Project p : e.getProjects()) {
                    System.out.println("Project Name: " + p.getTitle());
                    System.out.println("Duration: " + p.getDurationMonths());
                }
            }

        } 
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}