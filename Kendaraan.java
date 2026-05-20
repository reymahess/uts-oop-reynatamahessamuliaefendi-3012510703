public abstract class Kendaraan {
    private String nama;
    private double hargaSewaHarian;
    public int stok;

    public Kendaraan (String nama, double hargaSewaHarian, int stok){
        this.nama = nama;
        this.hargaSewaHarian = hargaSewaHarian;
        this.stok = stok;
    }
    public void setStok (int jmlSewa){
        stok = stok - jmlSewa;
    }
    public int getStok(){
        return stok;
    }

    public void tampilInfo (){ //info kendaraan
        System.out.println("===INFORMASI KENDARAAN===");
        System.out.println("Nama Kendaraan: " + nama);
        System.out.println("Harga Sewa Harian: " + hargaSewaHarian);
        System.out.println("Stok unit yang tersedia: " + stok);
    }
    public double hitungTotalSewa(int jmlSewa){ // total harga sewa sebelum charge
        return hargaSewaHarian * jmlSewa;
    }
    public abstract double hitungHargaSewaAkhir(int jmlSewa);
    
}
