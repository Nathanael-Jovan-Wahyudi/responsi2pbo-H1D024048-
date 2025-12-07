class mesinTraktorListrik extends mesinTraktor {
    // variabel khusus mesin traktor listrik
    private double kapasitasBaterai;

    // constructor
    mesinTraktorListrik(String nama, int hp, double tarik, double baterai) {
        super(nama, hp, tarik);
        this.kapasitasBaterai = baterai;
    }

    @Override
    void tampilInfo() {
        // override info mesin traktor listrik
        System.out.println("Mesin Traktor Listrik " + namaMesin + " | Tarik: " + kapasitasTarik +
                " ton | Baterai: " + kapasitasBaterai + " kWh | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        // override performa mesin traktor listrik: (tenagaHP x 1.1) + (kapasitasBaterai x 5)
        return (tenagaHP * 1.1) + (kapasitasBaterai * 5);
    }

    @Override
    String kategoriMesin() {
        // override kategori
        return "Mesin Traktor Listrik";
    }

    @Override
    void suaraMesin() {
        // suara mesin traktor listrik (override dari mesinTraktor)
        System.out.println("Bzzzzz!  Mesin traktor listrik aktif!");
    }
}