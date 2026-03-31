// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

public class Anggota extends User {
    private String alamat;
    private String noHP;

    // Konstruktor
    public Anggota(String id, String nama, String alamat, String noHP) {
        super(id, nama);
        this.alamat = alamat;
        this.noHP = noHP;
    }

    // Getter 
    public String getAlamat() {
        return alamat;
    }

    public String getNoHP() {
        return noHP;
    }

    // Setter
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setNoHP(String noHP) {
        this.noHP = noHP;
    }

    // Method
    public void daftar() {
        System.out.println("Anggota " + getNama() + " berhasil didaftarkan.");
    }

    public void pinjamBuku(Buku b) throws Exception {
        if (!b.isStatus()) {
            throw new Exception("Error: Buku \"" + b.getJudul() + "\" tidak tersedia.");
        }
        b.pinjam();
        System.out.println(getNama() + " meminjam buku: " + b.getJudul());
    }

    public void kembalikanBuku(Buku b) {
        b.kembalikan();
        System.out.println(getNama() + " mengembalikan buku \"" + b.getJudul() + "\".");
    }

    // Override login()
    @Override
    public void login() {
        System.out.println("Anggota " + getNama() + " berhasil login.");
    }
}