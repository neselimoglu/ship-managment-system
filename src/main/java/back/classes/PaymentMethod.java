package classes;

public class PaymentMethod {

    private Integer paymentMethodId;
    private String methodName;

    public PaymentMethod() {}

    public PaymentMethod(Integer paymentMethodId, String methodName) {
        this.paymentMethodId = paymentMethodId;
        this.methodName = methodName;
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

}
