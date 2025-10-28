import java.util.Scanner;

/**
 * Kelas <b>Main</b> merupakan kelas utama untuk menjalankan program penghitungan biaya parkir.
 * <p>
 * Program ini meminta input dari pengguna berupa jenis kendaraan, lama parkir,
 * dan status keanggotaan (member) untuk menghitung total biaya parkir.
 * </p>
 *
 * <p><b>Fitur:
 * <ul>
 *     <li>Input jenis kendaraan: mobil atau motor</li>
 *     <li>Input lama parkir dalam jam</li>
 *     <li>Diskon 10% untuk member</li>
 * </ul>
 */
public class Main {
    /**
     * Method utama yang menjalankan program.
     *
     * @param args Argumen baris perintah (tidak digunakan dalam program ini)
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("=== Program Penghitung Biaya Parkir ===");
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenis = scan.nextLine();

        System.out.print("Masukkan lama parkir (jam): ");
        int lamaParkir = scan.nextInt();
        scan.nextLine();

        System.out.print("Apakah Anda member? (ya/tidak): ");
        String memberInput = scan.nextLine();
        boolean isMember = memberInput.equalsIgnoreCase("ya");

        double total = PenghitungBiayaParkir.hitung(jenis, lamaParkir, isMember);
        System.out.println("Total biaya parkir: Rp " + total);

        scan.close();
    }
}
