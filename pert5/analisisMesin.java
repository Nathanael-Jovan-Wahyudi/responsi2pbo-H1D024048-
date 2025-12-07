class analisisMesin {
    public static void main(String[] args) {
        // buat array berisi 5 mesin dengan polymorphism
        defaultMesin[] mesin = new defaultMesin[5];

        mesin[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        mesin[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        mesin[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        mesin[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        mesin[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);

        // loop dan tampilkan info, kategori, dan performa
        System.out.println("=== DATA MESIN MEGATECH ===");
        for (int i = 0; i < mesin.length; i++) {
            mesin[i].tampilInfo();
            System.out. println("Kategori: " + mesin[i].kategoriMesin());
            System.out.println("Performa: " + mesin[i].nilaiPerforma());
            System.out.println();
        }

        // panggil method suaraMesin() dengan downcasting
        System.out. println("=== SUARA MESIN ===");
        for (int i = 0; i < mesin.length; i++) {
            // Cek tipe objek dengan instanceof
            if (mesin[i] instanceof mesinMotor) {
                mesinMotor m = (mesinMotor) mesin[i];
                m. suaraMesin();
            } else if (mesin[i] instanceof mesinTraktorListrik) {
                mesinTraktorListrik mtl = (mesinTraktorListrik) mesin[i];
                mtl.suaraMesin();
            } else if (mesin[i] instanceof mesinTraktor) {
                mesinTraktor mt = (mesinTraktor) mesin[i];
                mt. suaraMesin();
            }
        }
        System.out.println();

        // cari mesin dengan performa tertinggi
        System.out. println("=== MESIN PERFORMA TERTINGGI ===");
        int indexTertinggi = 0;
        double performaTertinggi = mesin[0].nilaiPerforma();

        for (int i = 1; i < mesin.length; i++) {
            if (mesin[i].nilaiPerforma() > performaTertinggi) {
                performaTertinggi = mesin[i].nilaiPerforma();
                indexTertinggi = i;
            }
        }

        System.out.println(mesin[indexTertinggi].namaMesin + " → " + performaTertinggi);
        System.out.println();

        // urutkan mesin berdasarkan performa (descending) dan tampilkan top 3
        System.out. println("=== TOP 3 MESIN TERBAIK ===");

        // bubble sort descending berdasarkan performa
        for (int i = 0; i < mesin.length - 1; i++) {
            for (int j = 0; j < mesin.length - 1 - i; j++) {
                if (mesin[j].nilaiPerforma() < mesin[j + 1].nilaiPerforma()) {
                    // Tukar posisi
                    defaultMesin temp = mesin[j];
                    mesin[j] = mesin[j + 1];
                    mesin[j + 1] = temp;
                }
            }
        }

        // tampilkan top 3
        for (int i = 0; i < 3 && i < mesin.length; i++) {
            System.out.println((i + 1) + ".  " + mesin[i].namaMesin + " → " + mesin[i].nilaiPerforma());
        }
    }
}