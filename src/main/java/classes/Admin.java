package classes;

public class Admin {

    private int personId;
    private String adminLevel;

    private boolean isActive = true;

    public Admin() {
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int v) {
        this.personId = v;
    }

    public String getAdminLevel() {
        return adminLevel;
    }

    public void setAdminLevel(String v) {
        this.adminLevel = v;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
