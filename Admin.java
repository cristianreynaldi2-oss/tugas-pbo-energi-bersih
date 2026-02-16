public class Admin {
    //Atribut
    private int id;
    private String nama;
    private String password;

    //Constuct
    public Admin(int id, String nama, String password) {
        this.id = id;
        this.nama = nama;
        this.password = password;
    }

    //Getter
    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getPassword() {
        return password;
    }

    //Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    //display
    public void displayInfo() {
        System.out.println("===== ADMIN INFO =====");
        System.out.println("ID: " + id);
        System.out.println("Nama: " + nama);
        System.out.println(" Password: " + password);
        System.out.println("======================");
    }

}
