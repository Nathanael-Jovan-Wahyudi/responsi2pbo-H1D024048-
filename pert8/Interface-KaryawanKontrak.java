interface KaryawanKontrak {
    // method Abstrak (Wajib)
    double hitungGaji(int jamKerja); // menghitung total gaji bulanan berdasarkan jam kerja
    void perpanjangKontrak(int durasiBulan); // mencatat perpanjangan kontrak

    // Default Method (Opsional)
    default String getStatusCuti() {
        // mengembalikan status cuti standar perusahaan
        return "Tersedia 12 hari";
    }
}