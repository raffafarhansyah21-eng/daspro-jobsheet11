import java.util.Scanner;

public class RekapLaundry18 {

    static String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] hargaPerKg = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputData(int[][] data) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian (kg) untuk " + layanan[i] + ":");

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + hari[j] + ": ");
                data[i][j] = sc.nextInt();

            }
        }
        sc. close();
    }

    static void tampilTabel(int[][] data) {
        System.out.println("\nREKAP CUCIAN (KG)");
        System.out.printf("Layanan", "Harga/kg");

        for (String h : hari) {
            System.out.printf(h);

        }

        for (int i = 0; i < data.length; i++) {
            System.out.printf(layanan[i], hargaPerKg[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" %-6d |", data[i][j]);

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

    static void tampilLayananTertinggi(int[][] data) {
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

    static void tampilPendapatan(int[][] data) {
        System.out.println("\n Pendapatan laundry selama 6 Hari");
        int totalPendapatanSemua = 0;
        
        for (int i = 0; i < data.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatan = beratLayanan * hargaPerKg[i];
            totalPendapatanSemua += pendapatan;
            System.out.printf("%-15s : %3d kg x Rp%,d = Rp%,d\n", layanan[i], beratLayanan, hargaPerKg[i], pendapatan);
        }
        System.out.printf("Total Pendapatan Keseluruhan: ", totalPendapatanSemua);
    }

    public static void main(String[] args) {
        int[][] dataCucian = new int[4][6];

        inputData(dataCucian);
        tampilTabel(dataCucian);
        tampilLayananTertinggi(dataCucian);

        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk: " + hari[idxSibuk]);

        tampilPendapatan(dataCucian);
    }
}