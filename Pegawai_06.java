import java.util.Scanner;

public class Pegawai_06 {

    public static int cariJamTerbanyak(int[] jamKerjaPegawai) {
        int terbanyak = jamKerjaPegawai[0];
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > terbanyak) {
                terbanyak = jamKerjaPegawai[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine(); // bersihkan newline

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                int jam;
                do {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    jam = sc.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam < 0 || jam > 12);
                jamKerja[i][j] = jam;
            }
            sc.nextLine(); 
        }

        System.out.println("\n--- Rekap Per Pegawai ---");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJam);

            System.out.println(namaPegawai[i] + " | Total: " + totalJam
                    + " jam | Terbanyak: " + jamTerbanyak + " jam | " + statusLembur);
        }

        int[] totalPerHari = new int[5];
        int hariTertinggiIdx = 0;

        for (int j = 0; j < 5; j++) {
            int sumHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                sumHari += jamKerja[i][j];
            }
            totalPerHari[j] = sumHari;
            if (totalPerHari[j] > totalPerHari[hariTertinggiIdx]) {
                hariTertinggiIdx = j;
            }
        }

        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalPerHari[j] + " jam");
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-" + (hariTertinggiIdx + 1)
                + " (" + totalPerHari[hariTertinggiIdx] + " jam)");

        sc.close();
    }
}
