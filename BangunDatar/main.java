public class main {
    public static void main(String[] args) {
        BangunDatar segitiga = new Segitiga(12,20);
        BangunDatar lingkaran = new Lingkaran(60);

        System.out.println("Luas dari bangun datar segitiga adalah: " + segitiga.getLuas());
        System.out.println("Luas dari bangun datar lingkaran adalah: " + lingkaran.getLuas());
    }
}
