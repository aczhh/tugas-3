/**
 * Kelas PenghitungBiayaParkir bertugas menentukan total biaya berdasarkan
 * jenis kendaraan dan lama parkir. Kelas ini juga menyimpan konstanta tarif dasar
 * serta menghitung diskon bagi pengguna yang merupakan member.
 */
public class PenghitungBiayaParkir extends TarifKendaraan {

    /** Tarif dasar untuk mobil */
    public static final int tarifMobil = 5000;

    /** Tarif dasar untuk motor */
    public static final int tarifMotor = 3000;

    /** Batas jam awal tarif tetap */
    public static final int batasJamAwal = 2;

    /** Tarif tambahan per jam untuk mobil */
    public static final int tarifTambahanMobilPerJam = 3000;

    /** Tarif tambahan per jam untuk motor */
    public static final int tarifTambahanMotorPerJam = 2000;

    /** Tarif tambahan setelah 5 jam untuk motor */
    public static final int tarifTambahanSetelaLimaJam = 1000;

    /** Tarif tambahan setelah 5 jam untuk mobil */
    public static final int tarifTambahanSetelaLimaJamMobil = 2000;

    /** Persentase diskon untuk member (10%) */
    public static final double diskonMember = 0.10;

    /**
     * Menghitung total biaya parkir berdasarkan jenis kendaraan dan status member.
     *
     * @param jenis Jenis kendaraan (mobil/motor)
     * @param lamaParkir Lama parkir dalam jam
     * @param isMember Status apakah pengguna adalah member (true/false)
     * @return Total biaya parkir akhir setelah diskon (jika ada)
     */
    public static double hitung(String jenis, int lamaParkir, boolean isMember) {
        int totalBayar = 0;

        // Hitung tarif dasar berdasarkan jenis kendaraan
        if (jenis.equalsIgnoreCase("mobil")) {
            totalBayar = hitungTarifMobil(lamaParkir);
        } else if (jenis.equalsIgnoreCase("motor")) {
            totalBayar = hitungTarifMotor(lamaParkir);
        } else {
            System.out.println("Jenis kendaraan tidak dikenal!");
            return 0;
        }

        // Terapkan diskon jika pengguna adalah member
        double totalAkhir = totalBayar;
        if (isMember) {
            totalAkhir -= totalBayar * diskonMember;
        }

        return totalAkhir;
    }
}
