public class Main {
    public static void main(String[] args) {

        System.out.println("===== TEST CLASS BANK =====");
        Bank bank = new Bank();

        bank.sukuBunga();
        bank.transferUang(500000, "123456");
        bank.transferUang(500000, "123456", "Mandiri");
        bank.transferUang(500000, "123456", "Mandiri", "Bayar Kuliah");

        System.out.println("\n===== TEST BANK BNI =====");
        BankBNI bni = new BankBNI();
        bni.sukuBunga();
        bni.transferUang(700000, "987654", "Bank Lain");

        System.out.println("\n===== TEST BANK BCA =====");
        BankBCA bca = new BankBCA();
        bca.sukuBunga();
        bca.transferUang(900000, "555666", "Bank Lain");
    }
}