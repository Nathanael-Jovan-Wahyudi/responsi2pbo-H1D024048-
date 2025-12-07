public class EWalletPayment implements PaymentMethod {

    // TODO: Buat atribut yang diperlukan, misalnya:

    private String namaLayanan;
    private double saldo;
    private double nominalTransaksi;

    private static final double TRANSACTION_FEE = 2000.0;

    // TODO: Buat constructor untuk mengisi nilai atribut
    public EWalletPayment(String namaLayanan, double saldo, double nominalTransaksi) {
        this.namaLayanan = namaLayanan;
        this.saldo = saldo;
        this.nominalTransaksi = nominalTransaksi;
    }

    // TODO: Implementasikan semua method yang ada pada interface PaymentMethod

    @Override
    public void processPayment() {

        double totalYangDibutuhkan = nominalTransaksi + TRANSACTION_FEE;

        if (saldo >= totalYangDibutuhkan) {
            saldo -= totalYangDibutuhkan;
            System.out.println("Pembayaran berhasil!!");
        } else {
            System.out.println("Pembayaran gagal! Saldo tidak cukup.");
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Detail Transaksi: Pembayaran dilakukan melalui " + namaLayanan;
    }

    @Override
    public double getTransactionFee() {
        return TRANSACTION_FEE;
    }

    @Override
    public double getBalance() {
        return saldo;
    }
}
