// Anggota Kelompok:
// Aswalila Adha Putri Telaumbanua  (24060124120014)
// Alodia Evelyn Pratikno           (24060124130087)
// Arini Latifatul Qalbiah          (24060124140136)
// Aprillia Abel Cleodora           (24060124140176)

public abstract class User {
    private String id;
    private String nama;

    // Konstruktor
    public User(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // Getter 
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    // Setter
    public void setId(String id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Method abstract 
    public abstract void login();
}