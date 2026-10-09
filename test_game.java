public class test_game {
    public static void main(String[] args) {

        game a = new game(23948, "Spiderman", Category.ADVENTURE, Platform.PLAYSTATION_5, 5,  60);
        game b = new game(24718, "Super Mario 64", Category.PLATFORM, Platform.NINTENDO_64, 5, 30);
        game c = new game(12903, "Astro bot", Category.PLATFORM, Platform.PLAYSTATION_5, 3, 10);
        game d = new game(58963, "Infamous", Category.ACTION, Platform.PLAYSTATION_3, 4, 30);
        game e = new game(38945, "Sonic the Hedgehog", Category.PLATFORM, Platform.ARCADE, 5, 20);
        game f = new game(23828, "NBA 2K27", Category.SPORTS, Platform.XBOX_X, 2, 70);
        game g = new game(56345, "Super Mario Bros 3", Category.PLATFORM, Platform.NES, 3, 15);
        game h = new game(23984, "Fabel II", Category.RPG, Platform.XBOX_360, 4, 60);
        game i = new game(72479, "Commander Keen", Category.PLATFORM, Platform.DOS, 3, 25);
        game j = new game(17837, "GoldenEye 007", Category.ACTION, Platform.NINTENDO_64, 5, 40);
        game k = new game(17837, "Halo 2", Category.ACTION, Platform.XBOX, 5, 45);
        
        game[] arrayGames = {a, b, c, d, e, f, g, h, i, j, k};

        for(int z = 0; z < 9; z++){
            System.out.println();
            System.out.println(arrayGames[z].description());
            System.out.println(arrayGames[z].nickname());
            System.out.println();
        }
        

    }
    
}
