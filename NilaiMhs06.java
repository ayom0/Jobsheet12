import java.util.Scanner;

public class NilaiMhs06 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK Lulus";
        }
    }

    public static double inputNilaiValid(Scanner sc, String label) {
        double nilai;
        do {
            System.out.print(label + " (0-100): ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.print("\nNama mahasiswa: ");
            if (jumlahMahasiswa == 0) {
               
            }
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Nilai Kuis");
            double uts = inputNilaiValid(sc, "Nilai UTS");
            double uas = inputNilaiValid(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                totalTugas += inputNilaiValid(sc, "Nilai Tugas ke-" + (i + 1));
            }
            double rataTugas = totalTugas / 5.0;

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.printf("Nilai Akhir %s: %.2f -> %s%n", nama, nilaiAkhir, status);

            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.next();
            sc.nextLine(); // bersihkan newline
        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n--- Ringkasan Kelas ---");
        System.out.println("Jumlah mahasiswa: " + jumlahMahasiswa);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}
