public class AccountTest {
    public static void main(String[] args) {
        CheckingAccount rek1 = new CheckingAccount("Damien", 1000);
        CheckingAccount rek2 = new CheckingAccount("Bill", 2000);

        System.out.println("Data awal");
        rek1.tampilkanRekening();
        System.out.println();
        rek2.tampilkanRekening();
        System.out.println();

        rek1.setor(500);
        rek1.tarik(300);
        System.out.println();

        System.out.println("Tes obligasi");
        Bond obligasi1 = new Bond("Obligasi A", 5000);
        obligasi1.aturJangkaWaktuDanBunga(24);

        for (int i = 0; i < 3; i++) {
            System.out.println("Bulan ke-" + (i + 1));
            obligasi1.dapatkanBunga();
            System.out.println();
        }
    }
}