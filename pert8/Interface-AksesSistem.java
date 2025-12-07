interface AksesSistem {
    // method Abstrak (Wajib)
    void login(String pin); // proses masuk sistem menggunakan PIN rahasia
    void logout(); // proses keluar dari sistem

    // Default Method (Opsional)
    default String getRoleAkses() {
        // mengembalikan peran akses standar
        return "Staff Biasa";
    }
}