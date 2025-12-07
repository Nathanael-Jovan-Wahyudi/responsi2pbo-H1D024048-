class mesinTraktor extends defaultMesin {
    // variabel khusus mesin traktor
    protected double kapasitasTarik;

    // constructor
    mesinTraktor(String nama, int hp, double tarik) {
        super(nama, hp);
        this.kapasitasTarik = tarik;
    }

    @Override
    void tampilInfo() {
        // override info mesin traktor
        System.out. println("Mesin Traktor " + namaMesin + " | Tarik: " + kapasitasTarik + " ton | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        // override performa mesin traktor: (tenagaHP x 0.9) + (kapasitasTarik x 10)
        return (tenagaHP * 0.9) + (kapasitasTarik * 10);
    }

    @Override
    String kategoriMesin() {
        // override kategori
        return "Mesin Traktor";
    }

    void suaraMesin() {
        // suara mesin traktor
        System.out.println("GGGRRRR! Hidup Mesinnn!");
    }
}