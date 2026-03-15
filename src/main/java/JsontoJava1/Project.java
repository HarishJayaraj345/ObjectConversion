package JsontoJava1;

import java.util.List;

public class Project {

    String projectId;
    String title;
    int durationMonths;
    List<team> team;

    public Project() {
    }

    public Project(String projectId, String title, int durationMonths, List<team> team) {
        this.projectId = projectId;
        this.title = title;
        this.durationMonths = durationMonths;
        this.team = team;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    public List<team> getTeam() {
        return team;
    }

    public void setTeam(List<team> team) {
        this.team = team;
    }
}
