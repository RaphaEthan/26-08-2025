public class CheckingAccount {
    public String nama;
    public double saldo;

    public CheckingAccount(String nama, double saldo) {
        this.nama = nama;
        this.saldo = saldo;
    }

    public void tampilkanRekening() {
        System.out.println("Nama: " + nama);
        System.out.println("Saldo: Rp " + saldo);
    }

    public void setor(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah setor harus positif.");
            return;
        }
        saldo += jumlah;
        System.out.println("Setor Rp " + jumlah + " berhasil. Saldo baru: Rp " + saldo);
    }

    public void tarik(double jumlah) {
        if (jumlah < 0) {
            System.out.println("Penarikan tidak boleh negatif.");
            return;
        }
        if (jumlah > saldo) {
            System.out.println("Saldo tidak mencukupi untuk penarikan Rp " + jumlah);
            System.out.println("Saldo saat ini: Rp " + saldo);
            return;
        }
        saldo -= jumlah;
        System.out.println("Penarikan Rp " + jumlah + " berhasil. Saldo baru: Rp " + saldo);
    }
}
