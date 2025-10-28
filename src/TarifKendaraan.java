/**
 * Kelas TarifKendaraan digunakan untuk menghitung tarif parkir berdasarkan jenis kendaraan.
 * Kelas ini berisi dua method utama untuk motor dan mobil.
 */
public class TarifKendaraan {

    /**
     * Menghitung tarif parkir untuk kendaraan motor.
     *
     * @param lamaParkir Lama parkir dalam jam
     * @return Total biaya parkir motor
     */
    protected static int hitungTarifMotor(int lamaParkir) {
        int totalBayar;
        if (lamaParkir <= PenghitungBiayaParkir.batasJamAwal) {
            totalBayar = PenghitungBiayaParkir.tarifMotor;
        } else if (lamaParkir > PenghitungBiayaParkir.batasJamAwal && lamaParkir <= 5) {
            totalBayar = PenghitungBiayaParkir.tarifMotor +
                    (lamaParkir - PenghitungBiayaParkir.batasJamAwal) *
                            PenghitungBiayaParkir.tarifTambahanMotorPerJam;
        } else {
            totalBayar = PenghitungBiayaParkir.tarifMotor +
                    (3 * PenghitungBiayaParkir.tarifTambahanMobilPerJam) +
                    (lamaParkir - 5) * PenghitungBiayaParkir.tarifTambahanSetelaLimaJam;
        }
        return totalBayar;
    }

    /**
     * Menghitung tarif parkir untuk kendaraan mobil.
     *
     * @param lamaParkir Lama parkir dalam jam
     * @return Total biaya parkir mobil
     */
    protected static int hitungTarifMobil(int lamaParkir) {
        int totalBayar;
        if (lamaParkir <= PenghitungBiayaParkir.batasJamAwal) {
            totalBayar = PenghitungBiayaParkir.tarifMobil;
        } else if (lamaParkir > PenghitungBiayaParkir.batasJamAwal && lamaParkir <= 5) {
            totalBayar = PenghitungBiayaParkir.tarifMobil +
                    (lamaParkir - PenghitungBiayaParkir.batasJamAwal) *
                            PenghitungBiayaParkir.tarifTambahanMobilPerJam;
        } else {
            totalBayar = PenghitungBiayaParkir.tarifMobil +
                    (3 * PenghitungBiayaParkir.tarifTambahanMobilPerJam) +
                    (lamaParkir - 5) * PenghitungBiayaParkir.tarifTambahanSetelaLimaJamMobil;
        }
        return totalBayar;
    }
}
