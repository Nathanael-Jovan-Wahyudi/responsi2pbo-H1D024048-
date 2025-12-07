public class UjiGalaksi {
    public static void main(String[] args) {

        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===\n");

        // ==========================================================
        // 1. PENGUJIAN PESAWAT TEMPUR
        // ==========================================================
        System.out.println("--- PESAWAT TEMPUR ---");
        // Buat objek: Astra-Fury, Kapasitas 2, 8 Rudal
        PesawatTempur pesawat = new PesawatTempur("Astra-Fury", 2, 8);

        pesawat.aktifkanMesin();
        pesawat.jelajah(10);  // Kurang 30% -> Sisa 70%
        pesawat.jelajah(30);  // Butuh 90% -> Gagal (karena sisa 70%)
        pesawat.tembakRudal(3);
        pesawat.tampilStatus();

        System.out.println();

        // ==========================================================
        // 2. PENGUJIAN KAPAL EKSPLORASI
        // ==========================================================
        System.out.println("--- KAPAL EKSPLORASI ---");
        // Buat objek: Voyager X, Kapasitas 10, Modul Level 4
        KapalEksplorasi kapal = new KapalEksplorasi("Voyager X", 10, 4);

        kapal.aktifkanMesin();
        kapal.jelajah(15);    // Kurang 30% -> Sisa 70%
        kapal.scanPlanet("Kepler-442b");
        kapal.tampilStatus();
    }
}