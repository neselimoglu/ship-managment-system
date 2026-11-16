package classes;

import java.math.BigDecimal;

public class Agency {

    private Integer agencyId;
    private String agencyName;
    private String contactPerson;
    private BigDecimal commissionRate;

    private boolean isActive = true;

    public Agency() {}

    public Agency(Integer agencyId, String agencyName, String contactPerson, BigDecimal commissionRate, boolean isActive) {
        this.agencyId = agencyId;
        this.agencyName = agencyName;
        this.contactPerson = contactPerson;
        this.commissionRate = commissionRate;
        this.isActive = isActive;
    }

    public Integer getAgencyId() {
        return agencyId;
    }

    public void setAgencyId(Integer agencyId) {
        this.agencyId = agencyId;
    }

    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public BigDecimal getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(BigDecimal commissionRate) {
        this.commissionRate = commissionRate;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
