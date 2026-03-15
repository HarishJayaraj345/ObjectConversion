package JsontoJava1;

import java.util.List;

public class company {

    String company;
    List<employee> employees;

    public company() {
    }

    public company(String company, List<employee> employees) {
        this.company = company;
        this.employees = employees;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public List<employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<employee> employees) {
        this.employees = employees;
    }
}
