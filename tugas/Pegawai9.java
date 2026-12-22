import java.util.Scanner;

public class Pegawai9 {

    static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }

    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.next();
            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    jam[i][j] = sc.nextInt();
                    if (jam[i][j] < 0 || jam[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam[i][j] < 0 || jam[i][j] > 12);
            }
        }

        System.out.println("=== REKAP PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam = totalJam + jam[i][j];
            }
            System.out.println(nama[i] + " : total " + totalJam + " jam, terbanyak " + cariJamTerbanyak(jam[i]) + " jam, " + tentukanStatusLembur(totalJam));
        }

        int[] totalPerHari = new int[5];
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari[j] = totalPerHari[j] + jam[i][j];
            }
        }

        System.out.println("=== TOTAL JAM PER HARI ===");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + " : " + totalPerHari[j] + " jam");
        }

        int idxTertinggi = 0;
        for (int j = 1; j < 5; j++) {
            if (totalPerHari[j] > totalPerHari[idxTertinggi]) {
                idxTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam tertinggi: Hari ke-" + (idxTertinggi + 1));
    }
}
