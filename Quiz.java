public class Quiz {
    //Atribut
    private int id;
    private int poin;
    private String soal;

    //construct
    public Quiz(int id, int poin, String soal) {
        this.id = id;
        this.poin = poin;
        this.soal = soal;
    }

    //Getter
    public int getId() {
        return id;
    }

    public int getPoin() {
        return poin;
    }

    public String getSoal() {
        return soal;
    }

    //Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setPoin(int poin) {
        this.poin = poin;
    }

    public void setSoal(String soal) {
        this.soal = soal;
    }

    //Display
    public void displayInfo() {
        System.out.println("===== QUIZ INFO =====");
        System.out.println("ID: " + id);
        System.out.println("Soal: " + soal);
        System.out.println("Poin: " + poin);
        System.out.println("=====================");
    }
}
