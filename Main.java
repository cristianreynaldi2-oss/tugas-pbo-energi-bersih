public class Main {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("   SISTEM INFORMASI ENERGI BERSIH & TERJANGKAU");
        System.out.println("==============================================\n");
        
        // Test User
        User user1 = new User(17, "Cristian", "Mahasiswa", 20, "Tian456", 17);
        user1.displayInfo();
        System.out.println();

        User user2 = new User(16, "Setyo", "Mahasiswa", 19, "Setyo456", 16);
        user2.displayInfo();
        
        System.out.println();
        
        // Test Forum
        Forum forum1 = new Forum(101, "Bagaimana cara menghemat energi listrik di rumah?", "2025-02-13");
        forum1.displayInfo();
        
        forum1.setTanggal("2025-02-14");
        System.out.println("Tanggal forum diperbarui menjadi: " + forum1.getTanggal());
        System.out.println();
        
        Forum forum2 = new Forum(102, "Potensi energi surya di Indonesia", "2025-02-14");
        forum2.displayInfo();
        System.out.println();

        Forum forum3 = new Forum(103, "Energi angin vs energi surya: mana yang lebih efisien?", "2025-02-15");
        forum3.displayInfo();
        
        System.out.println(); // Jarak antar entity
        
        // Test Artikel
        Artikel artikel1 = new Artikel(
            201, 
            "Panel surya adalah teknologi yang mengubah cahaya matahari menjadi listrik.", 
            "2025-02-10",
            "Kementerian ESDM"
        );
        artikel1.displayInfo();
        System.out.println();

        Artikel artikel2 = new Artikel(
            202,
            "Biogas dari limbah organik dapat menjadi solusi energi alternatif.",
            "2025-02-11",
            "PLN"
        );
        artikel2.displayInfo();
        
        System.out.println(); // Jarak antar entity
        
        // Test Quiz
        Quiz quiz1 = new Quiz(301, 10, "Apa yang dimaksud dengan energi terbarukan?");
        quiz1.displayInfo();
        System.out.println();

        Quiz quiz2 = new Quiz(302, 15, "Sebutkan 3 jenis energi bersih yang ada di Indonesia!");
        quiz2.displayInfo();
        
        System.out.println(); // Jarak antar entity
        
        // Test Game
        Game game1 = new Game(401, 150, 5);
        System.out.println("Game: Energy Saver Challenge");
        game1.displayInfo();
        System.out.println();

        Game game2 = new Game(402, 80, 3);
        System.out.println("Game: Solar Panel Simulator");
        game2.displayInfo();
        
        System.out.println();
        
        // Test Admin
        Admin admin1 = new Admin(1, "Dr. Budi Santoso", "Admin2025!");
        admin1.displayInfo();
        System.out.println();
        
        Admin admin2 = new Admin(2, "Ir. Siti Rahayu", "SecurePass99");
        admin2.displayInfo();
    }
}