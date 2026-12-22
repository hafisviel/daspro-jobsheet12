import java.util.Scanner;

public class Internet9 {

    static int[] inputHasilUji(int n) {
        Scanner sc = new Scanner(System.in);
        int[] hasilUji = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Hasil uji ke-" + (i + 1) + " (Mbps, 0=gagal): ");
            hasilUji[i] = sc.nextInt();
        }
        return hasilUji;
    }

    static double hitungRataRata(int[] hasilUji) {
        int total = 0;
        int jumlahBerhasil = 0;
        for (int i = 0; i < hasilUji.length; i++) {
            if (hasilUji[i] > 0) {
                total = total + hasilUji[i];
                jumlahBerhasil++;
            }
        }
        if (jumlahBerhasil == 0) {
            return 0;
        }
        return (double) total / jumlahBerhasil;
    }

    static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 5;

        int[] hasilUji = inputHasilUji(n);

        int jumlahGagal = 0;
        for (int i = 0; i < n; i++) {
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji);
        String status = tentukanStatus(rataRata);

        System.out.println("Uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata uji berhasil: " + rataRata);
        System.out.println("Status    : " + status);
    }
}
