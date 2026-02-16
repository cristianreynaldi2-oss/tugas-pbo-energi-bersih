public class User {
    //atributes
    private int id;
    private String nama;
    private String pekerjaan;
    private int usia;
    private String password;
    private int idForum;
    //Constructor
    public User(int id, String nama, String pekerjaan, int usia, String password, int idForum) {
        this.id = id;
        this.nama = nama;
        this.pekerjaan = pekerjaan;
        this.usia = usia;
        this.password = password;
        this.idForum = idForum;
    }
    // Getter Method
    public int getId() {
        return id;
    }
    public String getNama() {
        return nama;
    }
    public String getPekerjaan() {
        return pekerjaan;
    }
    public int getUsia() {
        return usia;
    }
    public String getPassword() {
        return password;
    }
    public int getIdForum() {
        return idForum;
    }
    // Setter Method
    public void setId(int id) {
        this.id = id;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setPekerjaan(String pekerjaan) {
        this.pekerjaan = pekerjaan;
    }
    public void setUsia(int usia) {
        this.usia = usia;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setIdForum(int idForum) {
        this.idForum = idForum;
    }
    // Display Method
    public void displayInfo() {
        System.out.println("===== USER INFO =====");
        System.out.println("ID:" + id);
        System.out.println("Nama:" + nama);
        System.out.println("Pekerjaan:" + pekerjaan);
        System.out.println("Usia:" + usia);
        System.out.println("Password:" + password);
        System.out.println("=====================");
    }

}