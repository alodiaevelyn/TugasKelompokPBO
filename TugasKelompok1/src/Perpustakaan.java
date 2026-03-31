// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

import java.util.ArrayList;

public class Perpustakaan {
    private String nama;
    private String alamat;
    private ArrayList<Buku> daftarBuku;
    private ArrayList<Anggota> daftarAnggota;

    // Konstruktor
    public Perpustakaan(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
        this.daftarBuku = new ArrayList<>();
        this.daftarAnggota = new ArrayList<>();
    }

    // Getter 
    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public ArrayList<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public ArrayList<Anggota> getDaftarAnggota() {
        return daftarAnggota;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    // Method
    public void tambahBuku(Buku b) {
        daftarBuku.add(b);
        System.out.println("Buku \"" + b.getJudul() + "\" ditambahkan ke perpustakaan.");
    }

    public void tambahAnggota(Anggota a) {
        daftarAnggota.add(a);
        System.out.println("Anggota " + a.getNama() + " ditambahkan ke perpustakaan.");
    }

    public Buku cariBuku(String judul) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                return b;
            }
        }
        System.out.println("Buku \"" + judul + "\" tidak ditemukan di perpustakaan.");
        return null;
    }
}