// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

import java.util.ArrayList;

public class Kategori {
    private String idKategori;
    private String namaKategori;
    private ArrayList<String> daftarKategori;

    // Konstruktor
    public Kategori(String idKategori, String namaKategori) {
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
        this.daftarKategori = new ArrayList<>();
    }

    // Getter
    public String getIdKategori() {
        return idKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    // Setter
    public void setIdKategori(String idKategori) {
        this.idKategori = idKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    // Method
    public void tambahKategori(String kategori) {
        daftarKategori.add(kategori);
        System.out.println("Kategori \"" + kategori + "\" berhasil ditambahkan.");
    }

    public void tampilKategori() {
        System.out.println("Daftar Kategori " + this.namaKategori);
        if (daftarKategori.isEmpty()) {
            System.out.println("Belum ada kategori.");
        } else {
            for (int i = 0; i < daftarKategori.size(); i++) {
                System.out.println((i + 1) + ". " + daftarKategori.get(i));
            }
        }
    }
}