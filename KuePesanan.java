public class KuePesanan extends Kue {
    private double berat;
    
    public KuePesanan(String nama, double harga, double berat){
        super(nama, harga);
        this.berat = berat;
    }

    public double getBerat(){
        return berat;
    }

    @Override
    public double hitungHarga(){
        return getHarga() * getBerat();
    }

    @Override
    public String toString() {
        return "KuePesanan | " + getNama() +
                " | harga: " + getHarga() +
                " | berat: " + getBerat() +
                " | total: " + hitungHarga();
    }
}
