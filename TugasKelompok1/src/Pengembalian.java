// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Pengembalian {
    private String idPengembalian;
    private LocalDate tanggalDikembalikan;
    private double denda;
    private static final double dendaPerHari = 1000.0;

    // Konstruktor
    public Pengembalian(String idPengembalian, LocalDate tanggalDikembalikan) {
        this.idPengembalian = idPengembalian;
        this.tanggalDikembalikan = tanggalDikembalikan;
        this.denda = 0;
    }

    // Getter 
    public String getIdPengembalian() {
        return idPengembalian;
    }

    public LocalDate getTanggalDikembalikan() {
        return tanggalDikembalikan;
    }

    public double getDenda() {
        return denda;
    }

    // Setter
    public void setIdPengembalian(String idPengembalian) {
        this.idPengembalian = idPengembalian;
    }

    public void setTanggalDikembalikan(LocalDate tanggalDikembalikan) {
        this.tanggalDikembalikan = tanggalDikembalikan;
    }

    public void setDenda(double denda) {
        this.denda = denda;
    }

    // Method
    public void prosesPengembalian(Buku b, LocalDate tanggalKembaliSeharusnya) {
        b.kembalikan();
        this.denda = hitungDenda(tanggalKembaliSeharusnya);
        System.out.println("Pengembalian ID " + idPengembalian + " berhasil diproses.");
        if (denda > 0) {
            System.out.println("Total denda yang harus dibayar: Rp" + denda);
        }
    }

    public double hitungDenda(LocalDate tanggalKembaliSeharusnya) {
        if (tanggalDikembalikan.isAfter(tanggalKembaliSeharusnya)) {
            long hariTerlambat = ChronoUnit.DAYS.between(tanggalKembaliSeharusnya, tanggalDikembalikan);
            double totalDenda = hariTerlambat * dendaPerHari;
            System.out.println("Terlambat " + hariTerlambat + " hari. Denda: Rp " + totalDenda);
            return totalDenda;
        }
        return 0;
    }
}