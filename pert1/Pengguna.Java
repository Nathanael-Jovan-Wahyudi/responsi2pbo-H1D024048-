class Pengguna {
    int umur;
    double berat;
    double tinggi;
    final double faktorAktivitas = 1.2; // konstanta, tidak bisa diubah

    // constructor untuk inisialisasi data
    Pengguna(int umur, double berat, double tinggi) {
        this.umur = umur;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    // method untuk menghitung BMI
    double hitungBMI() {
        double tinggiMeter = tinggi / 100; // konversi cm ke meter
        return berat / (tinggiMeter * tinggiMeter);
    }

    // method untuk menampilkan kategori BMI
    void tampilKategori() {
        double bmi = hitungBMI();
        if (bmi < 18.5) {
            System.out. println("Kategori: Kurus");
        } else if (bmi < 25) {
            System.out.println("Kategori: Normal");
        } else {
            System.out.println("Kategori: Obesitas");
        }
    }

    // method untuk menghitung kebutuhan kalori harian
    double hitungKalori() {
        return berat * faktorAktivitas * 10;
    }

    // method untuk menampilkan semua informasi
    void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Berat: " + berat + " kg");
        System.out. println("Tinggi: " + tinggi + " cm");
        System.out.printf("BMI: %.2f\n", hitungBMI());
        tampilKategori();
        System.out.printf("Kebutuhan Kalori: %.0f kal/hari\n", hitungKalori());
        System.out.println("====================================");
    }
}