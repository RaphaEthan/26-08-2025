public class Bond {
    public String nama;
    public double saldo;
    public double bunga;
    public int jangkaWaktu;
    public int sisaBulan;

    public Bond(String nama, double saldo) {
        this.nama = nama;
        this.saldo = saldo;
    }

    public void aturJangkaWaktuDanBunga(int t) {
        if (t >= 0 && t < 12) {
            bunga = 0.005;
        } else if (t >= 12 && t < 24) {
            bunga = 0.010;
        } else if (t >= 24 && t < 36) {
            bunga = 0.015;
        } else if (t >= 36 && t < 48) {
            bunga = 0.020;
        } else if (t >= 48 && t <= 60) {
            bunga = 0.025;
        } else {
            System.out.println("Jangka waktu tidak valid");
            t = 0;
        }
        jangkaWaktu = t;
        sisaBulan = t;
    }

    public void dapatkanBunga() {
        if (sisaBulan > 0) {
            saldo += saldo * bunga / 12;
            sisaBulan--;
            System.out.println("Saldo saat ini: Rp " + saldo);
            System.out.println("Suku bunga: " + bunga);
            System.out.println("Sisa bulan: " + sisaBulan);
        } else {
            System.out.println("Obligasi telah jatuh tempo.");
        }
    }
}