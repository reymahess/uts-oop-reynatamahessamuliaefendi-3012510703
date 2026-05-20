public class Motor extends Kendaraan{
    
    private String jenisMotor;

    public Motor (String nama, double hargaSewaHarian, int stok, String jenisMotor){
        super (nama, hargaSewaHarian, stok);
        this.jenisMotor = jenisMotor;
    }
    @Override
    public double hitungHargaSewaAkhir (int jmlSewa){
        System.out.println("Total Harga Sewa = " + hitungTotalSewa(jmlSewa));
        if (jenisMotor.equalsIgnoreCase("Matic")) {
            return hitungTotalSewa(jmlSewa) * 1.10; //kalau matic dapat charge 10%
            
        }else if (jenisMotor.equals("Sport")) {
            return hitungTotalSewa(jmlSewa) * 1.05; //jika manual dapat 5%
        }else {
            System.out.println("Jenis Motor tidak tersedia");
        }
        return jmlSewa;
    }
    @Override 
    public void tampilInfo(){
        super.tampilInfo();
        System.out.println("Jenis Motor: " + jenisMotor);
    }

}