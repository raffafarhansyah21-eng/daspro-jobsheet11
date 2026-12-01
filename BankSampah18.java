import java.util.Scanner;

public class BankSampah18 {

    static double[] inputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();

        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n DATA SETORAN & SALDO NASABAH ");
        double hargaPerKg = 3000;

        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.printf("Nasabah ke-%d: %.2f kg | Saldo: Rp%,.0f\n", (i + 1), setoran[i], saldo);

        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (double berat : setoran) {
            total += berat;

        }

        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;

    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        double totalBerat = totalSetoran(dataSetoran);
        int idxTerbanyak = nasabahTerbanyak(dataSetoran);

        System.out.println("\n=== REKAPITULASI BANK SAMPAH ===");
        System.out.printf("Total Berat Setoran Seluruh Nasabah : %.2f kg\n", totalBerat);
        System.out.printf("Nasabah Setoran Terbanyak           : Nasabah ke-%d (%.2f kg)\n",
                (idxTerbanyak + 1), dataSetoran[idxTerbanyak]);
                
    }
}