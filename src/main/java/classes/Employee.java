package classes;

public class Employee {

    private int personId;
    private int roleId;
    private java.sql.Date hireDate;
    private java.math.BigDecimal salary;

    private boolean isActive = true;

    public Employee() {
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int v) {
        this.personId = v;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int v) {
        this.roleId = v;
    }

    public java.sql.Date getHireDate() {
        return hireDate;
    }

    public void setHireDate(java.sql.Date v) {
        this.hireDate = v;
    }

    public java.math.BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(java.math.BigDecimal v) {
        this.salary = v;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
