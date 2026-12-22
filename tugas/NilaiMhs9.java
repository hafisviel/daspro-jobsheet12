import java.util.Scanner;

public class NilaiMhs9 {

    static double hitungNilaiAkhir(double kuis, double uts, double uas, double[] tugas) {
        double rataTugas = 0;
        for (int i = 0; i < tugas.length; i++) {
            rataTugas = rataTugas + tugas[i];
        }
        rataTugas = rataTugas / tugas.length;
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] daftarNA = new double[100];
        int jumlahMhs = 0;
        String jawab;
        do {
            System.out.print("Nama: ");
            String nama = sc.next();
            System.out.print("Nilai Kuis (0-100): ");
            double kuis = sc.nextDouble();
            System.out.print("Nilai UTS (0-100): ");
            double uts = sc.nextDouble();
            System.out.print("Nilai UAS (0-100): ");
            double uas = sc.nextDouble();

            double[] tugas = new double[5];
            for (int i = 0; i < 5; i++) {
                do {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + " (0-100): ");
                    tugas[i] = sc.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
            }

            double na = hitungNilaiAkhir(kuis, uts, uas, tugas);
            daftarNA[jumlahMhs] = na;
            jumlahMhs++;

            System.out.println(nama + " -> NA = " + na + " (" + tentukanStatus(na) + ")");

            System.out.print("Tambah mahasiswa? (y/t): ");
            jawab = sc.next();
        } while (jawab.equals("y"));

        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        for (int i = 0; i < jumlahMhs; i++) {
            if (daftarNA[i] > 50) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
        }

        System.out.println("Jumlah mahasiswa    : " + jumlahMhs);
        System.out.println("Jumlah lulus        : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus  : " + jumlahTidakLulus);
    }
}
