public class main {

    public static void main(String[] args) { //
        Kendaraan k1 = new Motor("PCX", 100, 5, "Matic");
        Kendaraan k2 = new Mobil("Avanza", 200, 3, 6, "Manual");
        Kasir kasir = new Kasir ();

        k1.tampilInfo();
        kasir.prosesPenyewaan(k1, 4); //sewa 4 unit motor PCX
        
        System.out.println();
        System.out.println();
        k2.tampilInfo();
        kasir.prosesPenyewaan(k2, 3); //sewa 3 unit mobil Avanza, stok hanya 3 jadi bisa sewa semua unit yang tersedia
        
    }
}