
public class TestGame {
    public String line(){
            return "\n";
    }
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
        Game l = new Game(89121, "Minecraft", Category.SANDBOX, Platform.XBOX_360, 5, 30);
        Game m = new Game(73179, "Resident Evil: 7 Biohazard", Category.ADVENTURE, Platform.PLAYSTATION_4, 4, 60);
        Game n = new Game(13897, "Fortnite", Category.ACTION, Platform.XBOX_ONE, 4, 0);
        Game o = new Game(43791, "Phasmophobia", Category.PUZZLE, Platform.STEAM, 5, 20);
        Game p = new Game(61873, "Terria", Category.SANDBOX, Platform.STEAM, 5, 5);
        

        /*
        -----   Project 1   -----
        Game[] arrayGames = {a, b, c, d, e, f, g, h, i, j, k};
        
        for(int z = 0; z < 9; z++){
            System.out.println();
            System.out.println(arrayGames[z].description());
            System.out.println(arrayGames[z].nickname());
            System.out.println();
        }
        */

        

        /* -----   Project 2   ----- */
        GameList games = new GameList();

        //about & isEmpty call test
        System.out.println(games.about());
        System.out.println(games.isEmpty());
        System.out.println();

        //addTail, addHead, toString, & isEmpty call test  
        games.addTail(c);
        games.addHead(a);
        games.addTail(b);
        System.out.println(games.toString());
        System.out.println();
        games.addHead(f);
        games.addTail(l);
        System.out.println(games.toString());
        System.out.println(games.isEmpty());
        System.out.println();

        //removeHead call test
        games.removeHead();
        games.addHead(p);
        System.out.println(games.toString());
        System.out.println();

        //find call test - one fail & one success
        System.out.println(games.find(23948));
        System.out.println(games.find(73189));
        System.out.println();

        //Sublist call test for both category and platform values

        games.addHead(o);

        System.out.println(games.sublist(Category.PLATFORM));
        System.out.println();
        System.out.println(games.sublist(Category.SANDBOX));
        System.out.println();

        System.out.println("--------Checking that sublists doesn't alter base LinkedList--------");
        System.out.println(games.toString());
        System.out.println();

        System.out.println(games.sublist(Platform.PLAYSTATION_5));
        System.out.println();
        System.out.println(games.sublist(Platform.STEAM));
        System.out.println();

        System.out.println("--------Checking that sublists doesn't alter base LinkedList--------");
        System.out.println(games.toString());
    }
    
}
