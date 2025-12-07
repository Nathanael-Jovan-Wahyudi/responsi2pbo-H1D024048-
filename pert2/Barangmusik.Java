class BarangMusik {
    // deklarasikan variabel/state yang diperlukan di sini
    String kode;
    String nama;
    double harga;
    int stok;

    // constructor 1: Hanya Kode dan Nama
    BarangMusik(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
        this.harga = 0.0;
        this.stok = 0;
    }

    // constructor 2: Kode, Nama, dan Harga
    BarangMusik(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = 0;
    }

    // constructor 3: Data Lengkap
    BarangMusik(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // method mengubah harga
    void ubahHarga(double hargaBaru) {
        this.harga = hargaBaru;
    }

    // method menambah stok
    void tambahStok(int jumlah) {
        this.stok += jumlah;
    }

    // method menampilkan info sesuai format soal
    void tampilInfo() {
        System.out.println("Alat musik " + this.nama + " | Kode: " + this.kode + " | Harga: Rp " + this.harga + " | Stok: " + this.stok + " unit");
    }
}