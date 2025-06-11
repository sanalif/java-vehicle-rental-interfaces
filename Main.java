public class Main {
    public static void main(String[] args) {
        Kendaraan mobil = new MobilPribadi("B1234XYZ", "Toyota", 2020);
        Kendaraan bus = new Bus("D5678ABC", "Mercedes", 2018);
        Truk truk = new Truk("E9101TRK", "Hino", 2019, 5000);

        Kendaraan[] daftarKendaraan = {mobil, bus, truk};

        for (Kendaraan k : daftarKendaraan) {
            System.out.println("=== Informasi Kendaraan ===");
            k.tampilkanInfo();
            System.out.println("Biaya Sewa 3 hari: Rp" + k.hitungBiayaSewa(3));
            System.out.println("Perlu Supir? " + (k.perluSupir() ? "Ya" : "Tidak"));
            if (k instanceof Muatan) {
                System.out.println("Kapasitas Muatan: " + ((Muatan) k).kapasitasMuatan() + " kg");
            }
            System.out.println();
        }
    }
}
