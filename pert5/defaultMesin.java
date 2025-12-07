class defaultMesin {
    // variabel umum mesin
    protected String namaMesin;
    protected int tenagaHP;

    // constructor
    defaultMesin(String nama, int hp) {
        this.namaMesin = nama;
        this. tenagaHP = hp;
    }

    void tampilInfo() {
        // tampilkan info dasar mesin
        System.out.println("Mesin " + namaMesin + " | Tenaga: " + tenagaHP + " HP");
    }

    double nilaiPerforma() {
        // hitung performa dasar
        return tenagaHP * 1.0;
    }

    String kategoriMesin() {
        // kategori default
        return "Mesin Umum";
    }
}