import java.util.Scanner;

/**
 * Kelas utama untuk menjalankan program Penghitung Biaya Parkir.
 * Program akan meminta input jenis kendaraan dan lama parkir, lalu menghitung total biaya.
 *
 */
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Program Penghitung Biaya Parkir ===");
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenis = in.nextLine();

        System.out.print("Masukkan lama parkir (jam): ");
        int jam = in.nextInt();

        System.out.println("Total biaya parkir: Rp " + PenghitungBiayaParkir.hitung(jenis, jam));

        in.close();
    }
}
