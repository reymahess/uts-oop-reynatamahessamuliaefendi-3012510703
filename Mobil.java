public class Mobil extends Kendaraan {
    private int jumlahKursi; //atribut khusus mobil
    private String tipeTransmisi; //atribut khusus mobil

    public Mobil (String nama, double hargaSewaHarian, int stok, int jumlahKursi, String tipeTransmisi){ //konstruktor mobil
        super (nama, hargaSewaHarian, stok);
        this.jumlahKursi = jumlahKursi;
        this.tipeTransmisi = tipeTransmisi;
    }
    @Override
    public double hitungHargaSewaAkhir (int jmlSewa){
        System.out.println("Total Harga Sewa = " + hitungTotalSewa(jmlSewa));
        if (jumlahKursi > 4) {
            return hitungTotalSewa(jmlSewa) * 1.10; //kalau kursi > 4 dapat charge 10%
            
        } else {
            return hitungTotalSewa(jmlSewa) * 1.05; //jika tidak dapat 5%
        }
    }
    @Override 
    public void tampilInfo(){ //info mobil
        super.tampilInfo();
        System.out.println("Jumlah Kursi: " + jumlahKursi);
        System.out.println("Tipe Transmisi:" + tipeTransmisi);
    }
   
}