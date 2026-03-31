// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

public class Petugas extends User {
    private String idPetugas;

    // Konstruktor
    public Petugas(String id, String nama, String idPetugas) {
        super(id, nama);
        this.idPetugas = idPetugas;
    }

    // Getter
    public String getIdPetugas() {
        return idPetugas;
    }

    // Setter
    public void setIdPetugas(String idPetugas) {
        this.idPetugas = idPetugas;
    }

    // Method
    public void tambahBuku(Buku b) {
        System.out.println("Petugas " + getNama() + " menambahkan buku \"" + b.getJudul() + "\".");
    }

    public void hapusBuku(String idBuku) {
        System.out.println("Petugas " + getNama() + " menghapus buku dengan ID: " + idBuku);
    }

    // Override login()
    @Override
    public void login() {
        System.out.println("Petugas " + getNama() + " berhasil login.");
    }
}