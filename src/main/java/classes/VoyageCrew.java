package classes;

public class VoyageCrew {

    private Integer voyageCrewId;
    private Integer voyageId;
    private Integer employeeId;
    private String taskDetails;

    private boolean isActive = true;

    public VoyageCrew() {}

    public VoyageCrew(Integer voyageCrewId, Integer voyageId, Integer employeeId, String taskDetails, boolean isActive) {
        this.voyageCrewId = voyageCrewId;
        this.voyageId = voyageId;
        this.employeeId = employeeId;
        this.taskDetails = taskDetails;
        this.isActive = isActive;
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


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
