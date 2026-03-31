// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

public class Buku {
    private String idBuku;
    private String judul;
    private String penulis;
    private String penerbit;
    private int tahunTerbit;
    private boolean status; 

    // Konstruktor
    public Buku(String idBuku, String judul, String penulis, String penerbit, int tahunTerbit) {
        this.idBuku = idBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.penerbit = penerbit;
        this.tahunTerbit = tahunTerbit;
        this.status = true; 
    }

    // Getter 
    public String getIdBuku() {
        return idBuku;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    public boolean isStatus() {
        return status;
    }

    // Setter
    public void setIdBuku(String idBuku) {
        this.idBuku = idBuku;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public void setTahunTerbit(int tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    // Method 
    public void pinjam() {
        this.status = false;
        System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
    }

    public void kembalikan() {
        this.status = true;
        System.out.println("Buku \"" + judul + "\" berhasil dikembalikan.");
    }

    public void tampilInfo() {
        System.out.println("Info Buku");
        System.out.println("ID : " + idBuku);
        System.out.println("Judul : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.println("Penerbit : " + penerbit);
        System.out.println("Tahun : " + tahunTerbit);
        System.out.println("Status : " + (status ? "Tersedia" : "Dipinjam"));
    }

    // Overloading - mencari buku berdasarkan judul aja
    public static Buku cariBuku(String judul, Buku[] daftarBuku) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                return b;
            }
        }
        System.out.println("Buku dengan judul \"" + judul + "\" tidak ditemukan.");
        return null;
    }

    // Overloading - mencari buku berdasarkan judul dan penulis aja
    public static Buku cariBuku(String judul, String penulis, Buku[] daftarBuku) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul) &&
                b.getPenulis().equalsIgnoreCase(penulis)) {
                return b;
            }
        }
        System.out.println("Buku dengan judul \"" + judul + "\" dan penulis \"" + penulis + "\" tidak ditemukan.");
        return null;
    }
}