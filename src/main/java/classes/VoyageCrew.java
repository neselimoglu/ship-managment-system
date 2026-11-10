package classes;

public class VoyageCrew {

    private Integer voyageCrewId;
    private Integer voyageId;
    private Integer employeeId;
    private String taskDetails;

    public VoyageCrew() {}

    public VoyageCrew(Integer voyageCrewId, Integer voyageId, Integer employeeId, String taskDetails) {
        this.voyageCrewId = voyageCrewId;
        this.voyageId = voyageId;
        this.employeeId = employeeId;
        this.taskDetails = taskDetails;
    }

    public Integer getVoyageCrewId() {
        return voyageCrewId;
    }

    public void setVoyageCrewId(Integer voyageCrewId) {
        this.voyageCrewId = voyageCrewId;
    }

    public Integer getVoyageId() {
        return voyageId;
    }

    public void setVoyageId(Integer voyageId) {
        this.voyageId = voyageId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getTaskDetails() {
        return taskDetails;
    }

    public void setTaskDetails(String taskDetails) {
        this.taskDetails = taskDetails;
    }

}
