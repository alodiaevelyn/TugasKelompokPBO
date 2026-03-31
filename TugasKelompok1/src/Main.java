// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws Exception {
        // Membuat objek perpustakaan
        System.out.println("[Membuat objek perpustakaan]");
        Perpustakaan P1 = new Perpustakaan("Perpustakaan Kota Semarang", "Jl. Setia Budi No.108");
        System.out.println("=== Selamat Datang di " + P1.getNama() + " ===");
        System.out.println("\n");

        // Membuat objek petugas
        Petugas ADM1 = new Petugas("U01", "Jonathan Ryan", "ADM01");
        Petugas ADM2 = new Petugas("U02", "Stevanie Artasya", "ADM02");

        // Admin login
        System.out.println("[Admin login]");
        ADM1.login();
        ADM2.login();
        System.out.println("\n");

        // Menambahkan buku
        System.out.println("[Menambahkan buku]");
        Buku B1 = new Buku("B01", "Pemrograman Java", "James Gosling", "TechPress", 2020);
        Buku B2 = new Buku("B02", "Struktur Data", "Robert Lafore", "EduPrint", 2018);
        Buku B3 = new Buku("B03", "Teka-teki Rumah Aneh", "Uketsu", "Gramedia", 2023);
        Buku B4 = new Buku("B04", "Bumi Manusia", "Pramoedya Ananta Toer", "Lentera Dipantara", 1980);
        Buku B5 = new Buku("B05", "Laskar Pelangi", "Andrea Hirata", "Bentang Pustaka", 2005);
        P1.tambahBuku(B1);
        ADM1.tambahBuku(B2);
        ADM2.tambahBuku(B3);
        P1.tambahBuku(B4);
        ADM1.tambahBuku(B5);
        System.out.println("\n");

        // Menambahkan kategori
        System.out.println("[Menambahkan kategori]");
        Kategori K01 = new Kategori("K01", "Programming");
        K01.tambahKategori("Java");
        K01.tambahKategori("Python");
        K01.tampilKategori();
        System.out.println("------------------------------");
        Kategori K02 = new Kategori("K02", "Novel");
        K02.tambahKategori("Misteri");
        K02.tambahKategori("Romance");
        K02.tambahKategori("Action");
        K02.tampilKategori();
        System.out.println("\n");

        // Menambahkan objek anggota
        System.out.println("[Menambahkan objek anggota]");
        Anggota AGT01 = new Anggota("U03", "Liem Vivianne", "Jl. Mawar No. 5", "08123456789");
        AGT01.daftar();
        P1.tambahAnggota(AGT01);
        System.out.println("------------------------------");
        Anggota AGT02 = new Anggota("U04", "Klara Sekar", "Jl. Kenanga No. 18", "081524832426");
        AGT02.daftar();
        P1.tambahAnggota(AGT02);
        System.out.println("------------------------------");
        Anggota AGT03 = new Anggota("U04", "Frederick Bryan", "Jl. Durian No. 112", "081342453546");
        AGT03.daftar();
        P1.tambahAnggota(AGT03);
        System.out.println("\n");

        // Anggota login
        System.out.println("[Anggota login]");
        AGT01.login();
        AGT02.login();
        AGT03.login();
        System.out.println("\n");

        // Menampilkan info buku
        System.out.println("[Menampilkan info buku]");
        B3.tampilInfo();
        System.out.println("\n");

        // Meminjam buku
        System.out.println("[Meminjam buku]");
        AGT01.pinjamBuku(B3);
        System.out.println("\n");

        System.out.println("[Info buku setelah peminjaman]");
        B3.tampilInfo();
        System.out.println("\n");

        // Detail peminjaman
        System.out.println("[Detail peminjaman]");
        Peminjaman PJ1 = new Peminjaman("PJ01", LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 8));
        PJ1.tampilDetail();
        System.out.println("\n");

        // Mengembalikan dengan denda
        System.out.println("[Mengembalikan dengan denda]");
        Pengembalian KB1 = new Pengembalian("KB01", LocalDate.of(2026, 3, 12));
        KB1.prosesPengembalian(B3, LocalDate.of(2026, 3, 8));
        System.out.println("\n");

        // Mengecek denda secara spesifik
        System.out.println("[Mengecek denda secara spesifik]");
        Denda DM1 = new Denda(4); // Telat 4 hari
        System.out.println("Hitung Manual Denda (4 hari): Rp " + DM1.hitungDenda());
        // Denda DM2 = new Denda(-4); // Telat 4 hari
        // System.out.println("Hitung Manual Denda (4 hari): Rp " + DM2.hitungDenda());
        System.out.println("\n");

        // Pencarian Buku (Overloading)
        System.out.println("[Pencarian buku]");
        Buku[] rakBuku = {B1, B2, B3, B4, B5};
        Buku hasilCari = Buku.cariBuku("Teka-teki Rumah Aneh", rakBuku);
        if(hasilCari != null) hasilCari.tampilInfo();
    }
}
