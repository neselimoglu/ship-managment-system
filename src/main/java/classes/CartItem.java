package classes;

public class CartItem {

    private int cartItemId;
    private int cartId;
    private int voyageId;
    private int cabinId;
    private int ticketTypeId;
    private int passengerTypeId;
    private java.math.BigDecimal unitPrice;

    private boolean isActive = true;

    public CartItem() {
    }

    public int getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(int v) {
        this.cartItemId = v;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int v) {
        this.cartId = v;
    }

    public int getVoyageId() {
        return voyageId;
    }

    public void setVoyageId(int v) {
        this.voyageId = v;
    }

    public int getCabinId() {
        return cabinId;
    }

    public void setCabinId(int v) {
        this.cabinId = v;
    }

    public int getTicketTypeId() {
        return ticketTypeId;
    }

    public void setTicketTypeId(int v) {
        this.ticketTypeId = v;
    }

    public int getPassengerTypeId() {
        return passengerTypeId;
    }

    public void setPassengerTypeId(int v) {
        this.passengerTypeId = v;
    }

    public java.math.BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(java.math.BigDecimal v) {
        this.unitPrice = v;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
