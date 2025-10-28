/**
 * Kelas PenghitungBiayaParkir bertugas menentukan total biaya berdasarkan
 * jenis kendaraan dan lama parkir. Kelas ini juga menyimpan konstanta tarif dasar.
 * */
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

    /**
     * Menghitung total biaya parkir berdasarkan jenis kendaraan.
     *
     * @param jenis Jenis kendaraan (mobil/motor)
     * @param lamaParkir Lama parkir dalam jam
     * @return Total biaya parkir
     */
    public static int hitung(String jenis, int lamaParkir) {
        int totalBayar = 0;
        if (jenis.equalsIgnoreCase("mobil")) {
            totalBayar = hitungTarifMobil(lamaParkir);
        } else if (jenis.equalsIgnoreCase("motor")) {
            totalBayar = hitungTarifMotor(lamaParkir);
        } else {
            System.out.println("Jenis kendaraan tidak dikenal!");
        }
        return totalBayar;
    }
}
