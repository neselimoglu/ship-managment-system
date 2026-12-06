package classes;

public class Cart {

    private int cartId;
    private int passengerId;
    private java.sql.Timestamp createdDate;
    private String status = "Active";

    private boolean isActive = true;

    public Cart() {
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int v) {
        this.cartId = v;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(int v) {
        this.passengerId = v;
    }

    public java.sql.Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(java.sql.Timestamp v) {
        this.createdDate = v;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        this.status = v;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
