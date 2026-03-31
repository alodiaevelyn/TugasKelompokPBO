// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Peminjaman {
    private String idPeminjaman;
    private LocalDate tanggalPinjam;
    private LocalDate tanggalKembali;
    private static final double dendaPerHari = 1000.0;

    // Konstruktor
    public Peminjaman(String idPeminjaman, LocalDate tanggalPinjam, LocalDate tanggalKembali) {
        this.idPeminjaman = idPeminjaman;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
    }

    // Getter &
    public String getIdPeminjaman() {
        return idPeminjaman;
    }

    public LocalDate getTanggalPinjam() {
        return tanggalPinjam;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    // Setter
    public void setIdPeminjaman(String idPeminjaman) {
        this.idPeminjaman = idPeminjaman;
    }

    public void setTanggalPinjam(LocalDate tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam;
    }

    public void setTanggalKembali(LocalDate tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    // Method
    public double hitungDenda() {
    LocalDate sekarang = LocalDate.now();
    if (sekarang.isAfter(tanggalKembali)) {
        long hariTerlambat = ChronoUnit.DAYS.between(tanggalKembali, sekarang);
        double totalDenda = hariTerlambat * dendaPerHari;
        System.out.println("Terlambat " + hariTerlambat + " hari. Denda: Rp " + totalDenda);
        return totalDenda;
    }
    System.out.println("Tidak ada denda.");
    return 0;
}

    public void tampilDetail() {
        System.out.println("Detail Peminjaman");
        System.out.println("ID Peminjaman : " + idPeminjaman);
        System.out.println("Tanggal Pinjam : " + tanggalPinjam);
        System.out.println("Tanggal Kembali : " + tanggalKembali);
    }
}