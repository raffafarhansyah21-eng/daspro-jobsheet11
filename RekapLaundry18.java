import java.util.Scanner;

public class RekapLaundry18 {

    static void inputMasterLayanan(Scanner sc, String[] layanan, int[] hargaPerKg) {
        for (int i = 0; i < layanan.length; i++) {
            sc.nextLine();

            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Masukkan harga/kg untuk " + layanan[i] + ": ");
            hargaPerKg[i] = sc.nextInt();
        }
    }

    static void inputData(Scanner sc, int[][] data, String[] layanan) {
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian (kg) untuk " + layanan[i] + ":");

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\nTABEL REKAP CUCIAN (KG)");
        System.out.printf("%-15s | %-10s |", "Layanan", "Harga/kg");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf(" %-9s |", "Hari ke-" + (j + 1));
        }
        System.out.println("\n-----------------------------------------------------------------");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s | Rp%-8d |", layanan[i], hargaPerKg[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" %-9d |", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxMax = i;
            }
        }

        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n=== PENDAPATAN LAUNDRY SELAMA " + data[0].length + " HARI ===");
        int totalPendapatanSemua = 0;

        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * hargaPerKg[i];
            totalPendapatanSemua += pendapatan;
            
            System.out.printf("%-15s : %3d kg x Rp%,d = Rp%,d\n", layanan[i], beratLayanan, hargaPerKg[i], pendapatan);
        }
        System.out.printf("Total Pendapatan Keseluruhan: Rp%,d\n", totalPendapatanSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah jenis layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari rekap: ");
        int jmlHari = sc.nextInt();

        String[] layanan = new String[jmlLayanan];
        int[] hargaPerKg = new int[jmlLayanan];
        int[][] dataCucian = new int[jmlLayanan][jmlHari];

        inputMasterLayanan(sc, layanan, hargaPerKg);
        inputData(sc, dataCucian, layanan);
        tampilTabel(dataCucian, layanan, hargaPerKg);
        tampilLayananTertinggi(dataCucian, layanan);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1));

        tampilPendapatan(dataCucian, layanan, hargaPerKg);
        sc.close();
    }
}