package JsontoJava1;

public class team {

    int memberId;
    String name;
    String role;

    public team() {
    }

    public team(int memberId, String name, String role) {
        this.memberId = memberId;
        this.name = name;
        this.role = role;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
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
}
