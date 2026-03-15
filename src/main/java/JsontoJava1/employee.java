package JsontoJava1;

import java.util.List;

public class employee {

    int id;
    String name;
    String role;
    List<String> skills;
    List<Project> projects;

    public employee() {
    }

    public employee(int id, String name, String role, List<String> skills, List<Project> projects) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.skills = skills;
        this.projects = projects;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
