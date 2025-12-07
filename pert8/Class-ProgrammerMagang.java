class ProgrammerMagang implements KaryawanKontrak, AksesSistem {
    // atribut/state
    private String nama; // [cite: 17]
    private double gajiPerJam; // [cite: 18]
    private String pinRahasia; // [cite: 19]
    private boolean sedangLogin; // [cite: 20]

    // constructor
    public ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) { // [cite: 22]
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
        this.sedangLogin = false; // Nilai default [cite: 22]
    }

    // --- Implementasi Method Wajib dari KaryawanKontrak ---

    @Override
    public double hitungGaji(int jamKerja) {
        // hitung total gaji: jamKerja x gajiPerJam. [cite: 24]
        double totalGaji = jamKerja * gajiPerJam;
        return totalGaji;
    }

    @Override
    public void perpanjangKontrak(int durasiBulan) {
        // implementasi dengan menampilkan pesan konfirmasi
        System.out.println("Kontrak diperpanjang " + durasiBulan + " bulan.");
    }

    // --- Implementasi Method Wajib dari AksesSistem ---

    @Override
    public void login(String pin) {
        // mengecek apakah PIN yang dimasukkan
        if (pin.equals(this.pinRahasia)) {
            this.sedangLogin = true; // Ubah sedangLogin menjadi true. [cite: 26]
            System.out.println("Login Berhasil. Selamat datang, " + this.nama + "!"); // [cite: 26, 50]
        } else {
            System.out.println("Login Gagal: PIN salah."); // Tampilkan pesan gagal. [cite: 26, 49]
        }
    }

    @Override
    public void logout() {
        // implementasi dengan menampilkan pesan konfirmasi
        this.sedangLogin = false;
        System.out.println(this.nama + " berhasil logout."); // [cite: 53]
    }

    // --- Override Method Default ---

    @Override
    public String getRoleAkses() {
        // override getRoleAkses() agar mengembalikan nilai: "Magang IT"
        return "Magang IT";
    }

    @Override
    public String getStatusCuti() {
        // Override getStatusCuti() agar mengembalikan nilai: "Tersedia 5 hari". [cite: 30, 48]
        return "Tersedia 5 hari";
    }
}