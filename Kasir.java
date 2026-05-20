public class Kasir{

    
    public void prosesPenyewaan(Kendaraan k, int jmlSewa){
        if (k.getStok() < jmlSewa) {
            System.out.println("Stok Tidak Cukup untuk produk : ");
            return;
        }
        {
            double hargaAkhir = k.hitungHargaSewaAkhir(jmlSewa); //setelah charge
            System.out.println("Harga setelah kena Charge: " + hargaAkhir);
            k.setStok(jmlSewa);

        }
        System.out.println("Stok setelah penyewaan:" + k.getStok()); 
    }
}
