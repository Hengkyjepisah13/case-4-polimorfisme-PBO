public class Bank {
    public void transferUang(int jumlah, String rekeningTujuan) {
        int biaya = 0;
        System.out.println("Transfer ke rekening " + rekeningTujuan);
        System.out.println("Jumlah transfer : " + jumlah);
        System.out.println("Biaya transfer  : " + biaya);
        System.out.println("Total           : " + (jumlah + biaya));
        System.out.println("--------------------------------");
    }

    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        int biaya = 5000;
        System.out.println("Transfer ke rekening " + rekeningTujuan + " Bank " + bankTujuan);
        System.out.println("Jumlah transfer : " + jumlah);
        System.out.println("Biaya transfer  : " + biaya);
        System.out.println("Total           : " + (jumlah + biaya));
        System.out.println("--------------------------------");
    }

    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        int biaya = 5000;
        System.out.println("Transfer ke rekening " + rekeningTujuan + " Bank " + bankTujuan);
        System.out.println("Berita          : " + berita);
        System.out.println("Jumlah transfer : " + jumlah);
        System.out.println("Biaya transfer  : " + biaya);
        System.out.println("Total           : " + (jumlah + biaya));
        System.out.println("--------------------------------");
    }

    public void sukuBunga() {
        System.out.println("Suku bunga standar Bank : 3%");
        System.out.println("--------------------------------");
    }
}