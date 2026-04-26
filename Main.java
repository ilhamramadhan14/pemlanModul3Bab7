public class Main {
    public static void main(String[] args) {
        Kue[] daftarKue = new Kue[20];

        //KuePesanan 
        daftarKue[0]  = new KuePesanan("Bolu Kukus", 45000, 1.5);
        daftarKue[1]  = new KuePesanan("Lapis Legit", 120000, 1.0);
        daftarKue[2]  = new KuePesanan("Bolu Keju", 55000, 2.0);
        daftarKue[3]  = new KuePesanan("Chiffon Pandan", 60000, 1.2);
        daftarKue[4]  = new KuePesanan("Brownies Coklat", 75000, 0.8);
        daftarKue[5]  = new KuePesanan("Kue Lumpur", 40000, 1.0);
        daftarKue[6]  = new KuePesanan("Red Velvet", 95000, 1.5);
        daftarKue[7]  = new KuePesanan("Kue Putu", 30000, 0.5);
        daftarKue[8]  = new KuePesanan("Bika Ambon", 80000, 1.0);
        daftarKue[9]  = new KuePesanan("Sponge Cake", 65000, 2.5);

        //KueJadi
        daftarKue[10] = new KueJadi("Nastar", 8000, 12);
        daftarKue[11] = new KueJadi("Putri Salju", 7500, 15);
        daftarKue[12] = new KueJadi("Kastengel", 9000, 10);
        daftarKue[13] = new KueJadi("Semprit", 6000, 20);
        daftarKue[14] = new KueJadi("Lidah Kucing", 7000, 18);
        daftarKue[15] = new KueJadi("Kue Kering Jahe", 5500, 24);
        daftarKue[16] = new KueJadi("Almond Crispy", 10000, 8);
        daftarKue[17] = new KueJadi("Cookies Keju", 8500, 16);
        daftarKue[18] = new KueJadi("Madeleine", 9500, 10);
        daftarKue[19] = new KueJadi("Eclair", 12000, 6);

        System.out.println("==========================");
        System.out.println("DAFTAR SEMUA KUE");
        System.out.println("==========================");
        for(int i = 0; i < daftarKue.length; i++){
            System.out.println((i + 1) + ". " + daftarKue[i]);
        }

        double totalSemuaKue = 0;
        for (Kue k : daftarKue) {
            totalSemuaKue += k.hitungHarga();
        }
        System.out.println("\n===============================================");
        System.out.printf("TOTAL HARGA SEMUA KUE:  Rp %.2f%n", totalSemuaKue);
        System.out.println("===============================================");
    
        double totalHargaPesanan = 0;
        double totalBerat = 0;
        for(Kue k : daftarKue){
            if(k instanceof KuePesanan kp){
                totalHargaPesanan += kp.hitungHarga();
                totalBerat += kp.getBerat();
            }
        }
        System.out.println("\n==== Kue Pesanan ====");
        System.out.printf("Total Berat: %.2f kg%n", totalBerat);
        System.out.printf("Total Harga: Rp %.2f%n", totalHargaPesanan);


        double totalHargaJadi = 0;
        double totalJumlah = 0;
        for(Kue k : daftarKue){
            if(k instanceof KueJadi kj){
                totalHargaJadi += kj.hitungHarga();
                totalJumlah += kj.getJumlah();
            }
        }
        System.out.println("\n==== Kue Jadi ====");
        System.out.printf("Total Jumlah: %.0f pcs%n", totalJumlah);
        System.out.printf("Total Harga: Rp %.2f%n", totalHargaJadi);


        Kue kueTermahal = daftarKue[0];
        for(Kue k : daftarKue){
            if(k.hitungHarga() > kueTermahal.hitungHarga()){
                kueTermahal = k;
            }
        }
        System.out.println("\n===============================================");
        System.out.println("Kue dengan harga termahal: ");
        System.out.println(kueTermahal);
        System.out.println("===============================================");
    }
}
