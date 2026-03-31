// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

public class Denda {
    private double jumlah;
    private int hariTerlambat;
    private static final double tarifPerHari = 1000.0;

    // Konstruktor
    public Denda(int hariTerlambat) {
        this.hariTerlambat = hariTerlambat;
        this.jumlah = 0;
    }

    // Getter
    public double getJumlah() {
        return jumlah;
    }

    public int getHariTerlambat() {
        return hariTerlambat;
    }

    // Setter
    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

    public void setHariTerlambat(int hariTerlambat) {
        this.hariTerlambat = hariTerlambat;
    }

    // Method
    public double hitungDenda() {
        assert hariTerlambat < 0 : "Logika error: Hari terlambat tidak bisa negatif!";
    
        if (hariTerlambat > 0) {
            this.jumlah = hariTerlambat * tarifPerHari;
        } else {
            this.jumlah = 0;
        }
        return jumlah;
    }
}