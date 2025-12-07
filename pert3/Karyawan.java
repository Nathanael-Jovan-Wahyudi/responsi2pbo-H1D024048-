class Karyawan {
    // menggunakan protected agar bisa diakses oleh subclass
    protected String nama;
    protected double gajiPokok;

    // constructor untuk inisialisasi nama dan gajiPokok
    Karyawan(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    // method untuk menampilkan informasi dasar karyawan
    void tampilInfo() {
        System.out. println("Nama: " + nama + " | Gaji Pokok: Rp " + gajiPokok);
    }
}