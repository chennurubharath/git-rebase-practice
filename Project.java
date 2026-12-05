public class Project {

    private int projectId;
    private String projectName;
    private String status;

    public Project(int projectId, String projectName, String status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.status = status;
    }

    public void displayProject() {
        System.out.println(projectId + " " + projectName + " " + status);
    }
}