/*1. Illustrate the concept-Encapsulation with the Payment Gateway System.
[The class should encapsulate private data members such as transaction ID, payer name,
payee name, amount, payment method, and transaction status. Provide appropriate
public getter and setter methods to access and
modify these details securely. Also include a method to display the transaction summary.]*/

public class PaymentGatewaySystem {
    // Private data members — encapsulated
    private int transactionId;
    private String payerName;
    private String payeeName;
    private double amount;
    private String paymentMethod;
    private String transactionStatus;

    // Static field to auto-generate IDs
    private static int nextId = 1;

    // Constructor
//    public PaymentGatewaySystem(String payerName, String payeeName,
//                                double amount, String paymentMethod) {
//        this.transactionId = nextId++;
//        PayerName(payerName);
//        setPayeeName(payeeName);
//        setAmount(amount);
//        setPaymentMethod(paymentMethod);
//        setTransactionStatus("PENDING");
//    }

    // Public getters
    public int getTransactionId() {
        return nextId++;
    }

    public String getPayerName() {
        return payerName;
    }

    public String getPayeeName() {
        return payeeName;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getTransactionStatus() {
        return transactionStatus;
    }


    public void setPayerName(String payerName) {
        if (payerName == null || payerName.isBlank()) {
            throw new IllegalArgumentException("Payer name cannot be empty");
        }
        this.payerName = payerName;
    }

    public void setPayeeName(String payeeName) {
        if (payeeName == null || payeeName.isBlank()) {
            throw new IllegalArgumentException("Payee name cannot be empty");
        }
        this.payeeName = payeeName;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.amount = amount;
    }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.isBlank()) {
            throw new IllegalArgumentException("Payment method required");
        }
        this.paymentMethod = paymentMethod;
    }

    public void setTransactionStatus(String status) {
        this.transactionStatus = status;
    }

    // Display transaction summary
    public void display() {
        System.out.println("Display transaction summary");
        System.out.println("Transaction ID       : " +getTransactionId());
        System.out.println("Payer                : " + payerName);
        System.out.println("Payee                : " + getPayeeName());
        System.out.println("Amount               : " + getAmount());
        System.out.println("Payment Method       : " + getPaymentMethod());
        System.out.println("Transaction Status   : " + getTransactionStatus());
    }

    // Main method to test
    public static void main(String[] args) {
//        PaymentGatewaySystem tx = new PaymentGatewaySystem();
        PaymentGatewaySystem tx = new PaymentGatewaySystem();
        tx.setPayerName("Kaviya");
        tx.setAmount(100000);
        tx.setPayeeName("Bharath");
        tx.setPaymentMethod("Credit Card");
        tx.setTransactionStatus("Faild");
        tx.setTransactionStatus("SUCCESS");
        tx.display();
    }
}
