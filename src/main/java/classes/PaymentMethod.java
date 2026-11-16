package classes;

public class PaymentMethod {

    private Integer paymentMethodId;
    private String methodName;

    private boolean isActive = true;

    public PaymentMethod() {}

    public PaymentMethod(Integer paymentMethodId, String methodName, boolean isActive) {
        this.paymentMethodId = paymentMethodId;
        this.methodName = methodName;
        this.isActive = isActive;
    }

    public Integer getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(Integer paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
