public class Game {
    //Atribut
    private int id;
    private int poin;
    private int level;

    //Construct
    public Game(int id, int poin, int level) {
        this.id = id;
        this.poin = poin;
        this.level = level;
    }

    //Getter
    public int getId() {
        return id;
    }

    public int getPoin() {
        return poin;
    }

    public int getLevel() {
        return level;
    }

    //Setter
    public void setId(int id){
        this.id = id;
    }

    public void setPoin(int poin) {
        this.poin = poin;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    //display
    public void displayInfo() {
        System.out.println("===== GAME INFO =====");
        System.out.println("ID: " + id);
        System.out.println("Poin: " + poin);
        System.out.println("Level: " + level);
        System.out.println("======================");
    }
}
