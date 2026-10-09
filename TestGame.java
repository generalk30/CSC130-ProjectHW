public class TestGame {
    public static void main(String[] args) {

        Game a = new Game(23948, "Spiderman", Category.ADVENTURE, Platform.PLAYSTATION_5, 5,  60);
        Game b = new Game(24718, "Super Mario 64", Category.PLATFORM, Platform.NINTENDO_64, 5, 30);
        Game c = new Game(12903, "Astro bot", Category.PLATFORM, Platform.PLAYSTATION_5, 3, 10);
        Game d = new Game(58963, "Infamous", Category.ACTION, Platform.PLAYSTATION_3, 4, 30);
        Game e = new Game(38945, "Sonic the Hedgehog", Category.PLATFORM, Platform.ARCADE, 5, 20);
        Game f = new Game(23828, "NBA 2K27", Category.SPORTS, Platform.XBOX_X, 2, 70);
        Game g = new Game(56345, "Super Mario Bros 3", Category.PLATFORM, Platform.NES, 3, 15);
        Game h = new Game(23984, "Fabel II", Category.RPG, Platform.XBOX_360, 4, 60);
        Game i = new Game(72479, "Commander Keen", Category.PLATFORM, Platform.DOS, 3, 25);
        Game j = new Game(17837, "GoldenEye 007", Category.ACTION, Platform.NINTENDO_64, 5, 40);
        Game k = new Game(17837, "Halo 2", Category.ACTION, Platform.XBOX, 5, 45);
        
        Game[] arrayGames = {a, b, c, d, e, f, g, h, i, j, k};

        for(int z = 0; z < 9; z++){
            System.out.println();
            System.out.println(arrayGames[z].description());
            System.out.println(arrayGames[z].nickname());
            System.out.println();
        }
        

    }
    
}
