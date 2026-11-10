package classes;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Employee {

    private Integer employeeId;
    private Integer roleId;
    private String nationalId;
    private String firstName;
    private String lastName;
    private LocalDate hireDate;
    private BigDecimal salary;

    public Employee() {}

    public Employee(Integer employeeId, Integer roleId, String nationalId, String firstName, String lastName, LocalDate hireDate, BigDecimal salary) {
        this.employeeId = employeeId;
        this.roleId = roleId;
        this.nationalId = nationalId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.hireDate = hireDate;
        this.salary = salary;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

}
