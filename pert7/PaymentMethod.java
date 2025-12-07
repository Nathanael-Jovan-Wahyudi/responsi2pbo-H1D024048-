public interface PaymentMethod {

    // TODO: Tambahkan method abstract berikut:

    void processPayment();

    String getPaymentDetails();

    double getTransactionFee();

    double getBalance();
}
