public class Forum {
    //Atributes
    private int id;
    private String isi;
    private String tanggal;

    // Constructor
    public Forum(int id, String isi, String tanggal) {
        this.id = id;
        this.isi = isi;
        this.tanggal = tanggal;
    }
    //Getter Method
    public int getId() {
        return id;
    }
    public String getIsi() {
        return isi;
    }
    public String getTanggal() {
        return tanggal;
    }
    //Setter Method
    public void setId(int id) {
        this.id = id;
    }
    public void setIsi(String isi) {
        this.isi = isi;
    }
    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }
    public void displayInfo() {
    System.out.println("===== FORUM INFO =====");
    System.out.println("ID: " + id);
    System.out.println("Isi: " + isi);
    System.out.println("Tanggal: " + tanggal);
    System.out.println("======================");
}

}
