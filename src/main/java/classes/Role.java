package classes;

public class Role {

    private Integer roleId;
    private String roleName;
    private String department;

    public Role() {}

    public Role(Integer roleId, String roleName, String department) {
        this.roleId = roleId;
        this.roleName = roleName;
        this.department = department;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

}
