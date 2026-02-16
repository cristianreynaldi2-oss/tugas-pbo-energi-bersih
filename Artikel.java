public class Artikel {
    //Atribut
    private int id;
    private String isi;
    private String tanggal;
    private String sumber;
    
    //Construct
    public Artikel(int id, String isi, String tanggal, String sumber) {
        this.id = id;
        this.isi = isi;
        this.tanggal = tanggal;
        this.sumber = sumber;
    }

    //Getter
    public int getId(){
        return id;
    }
    public String getIsi(){
        return isi;
    }
    public String getTanggal(){
        return tanggal;
    }
    public String getSumber(){
        return sumber;
    }
    
    //Setter
    public void setId(int id) {
        this.id = id;
    }
    public void setIsi(String isi) {
        this.isi = isi;
    }
    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }
    public void setSumber(String sumber) {
        this.sumber = sumber;
    }

    //Display
    public void displayInfo() {
                System.out.println("===== ARTIKEL INFO =====");
        System.out.println("ID: " + id);
        System.out.println("Isi: " + isi);
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Sumber: " + sumber);
        System.out.println("========================");
    }
}
