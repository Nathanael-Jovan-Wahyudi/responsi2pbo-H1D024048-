class mesinMotor extends defaultMesin {
    // variabel khusus mesin motor
    private String tipeMotor;

    // constructor
    mesinMotor(String nama, int hp, String tipe) {
        super(nama, hp);
        this.tipeMotor = tipe;
    }

    @Override
    void tampilInfo() {
        // override info mesin motor
        System.out.println("Mesin Motor " + namaMesin + " | Tipe: " + tipeMotor + " | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        // override performa mesin motor: tenagaHP x 1.2
        return tenagaHP * 1.2;
    }

    @Override
    String kategoriMesin() {
        // override kategori
        return "Mesin Motor";
    }

    void suaraMesin() {
        // suara mesin motor
        System.out. println("Brummm!  Mesin motor menyala!");
    }
}