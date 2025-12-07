class Manajer extends Karyawan {
    // deklarasi variabel tambahan khusus Manajer
    private double tunjangan;

    // menggunakan 'super' untuk memanggil constructor parent
    Manajer(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);  // Memanggil constructor parent
        this.tunjangan = tunjangan;
    }

    // Method Override tampilInfo
    @Override
    void tampilInfo() {
        System.out.println("Nama: " + nama + " | Gaji Pokok: Rp " + gajiPokok +
                " | Tunjangan: Rp " + tunjangan);
        double totalPendapatan = gajiPokok + tunjangan;
        System.out.println("Total Pendapatan: Rp " + totalPendapatan);
    }
}