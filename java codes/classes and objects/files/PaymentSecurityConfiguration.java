// final class: cannot be subclassed (Requirement 3)
public final class PaymentSecurityConfiguration {
    private String paymentGatewayName;
    private String merchantCode;
    private String securityMode;
    private int transactionTimeout;

    public PaymentSecurityConfiguration(String paymentGatewayName, String merchantCode,
                                         String securityMode, int transactionTimeout) {
        this.paymentGatewayName = paymentGatewayName;
        this.merchantCode = merchantCode;
        this.securityMode = securityMode;
        this.transactionTimeout = transactionTimeout;
    }

    public String getPaymentGatewayName() {
        return paymentGatewayName;
    }

    public String getMerchantCode() {
        return merchantCode;
    }

    public String getSecurityMode() {
        return securityMode;
    }

    public int getTransactionTimeout() {
        return transactionTimeout;
    }

    @Override
    public String toString() {
        return "PaymentSecurityConfiguration [Gateway=" + paymentGatewayName + ", Merchant=" + merchantCode
                + ", Mode=" + securityMode + ", Timeout=" + transactionTimeout + "s]";
    }
}
