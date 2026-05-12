public class BankBCA extends Bank {

    @Override
    public void sukuBunga() {
        System.out.println("Suku bunga Bank BCA : 4.5%");
        System.out.println("--------------------------------");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        int biaya = 7500;
        bankTujuan = "BCA";

        System.out.println("Transfer ke rekening " + rekeningTujuan + " Bank " + bankTujuan);
        System.out.println("Jumlah transfer : " + jumlah);
        System.out.println("Biaya transfer  : " + biaya);
        System.out.println("Total           : " + (jumlah + biaya));
        System.out.println("--------------------------------");
    }
}