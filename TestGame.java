
public class TestGame {
    public static void main(String[] args) {
        

        //#1
        Game spiderman = new Game(23948, "Spiderman", Category.ADVENTURE, Platform.PLAYSTATION_5, 5,  60);
        //#2
        Game mario = new Game(24718, "Super Mario 64", Category.PLATFORM, Platform.NINTENDO_64, 5, 30);
        //#3
        Game astro = new Game(12903, "Astro bot", Category.PLATFORM, Platform.PLAYSTATION_5, 3, 10);
        //#4
        Game infamous = new Game(58963, "Infamous", Category.ACTION, Platform.PLAYSTATION_3, 4, 30);
        //#5
        Game sonic = new Game(38945, "Sonic the Hedgehog", Category.PLATFORM, Platform.ARCADE, 5, 20);
        //#6
        Game nba = new Game(23828, "NBA 2K27", Category.SPORTS, Platform.XBOX_X, 2, 70);
        //#7
        Game mario3 = new Game(56345, "Super Mario Bros 3", Category.PLATFORM, Platform.NES, 3, 15);
        //#8
        Game fable2 = new Game(23984, "Fabel II", Category.RPG, Platform.XBOX_360, 4, 60);
        //#9
        Game keen = new Game(72479, "Commander Keen", Category.PLATFORM, Platform.DOS, 3, 25);
        //#10
        Game goldenEye = new Game(12009, "GoldenEye 007", Category.ACTION, Platform.NINTENDO_64, 5, 40);
        //#11
        Game halo2 = new Game(17837, "Halo 2", Category.ACTION, Platform.XBOX, 5, 45);
        //#12
        Game minecraft = new Game(89121, "Minecraft", Category.SANDBOX, Platform.XBOX_360, 5, 30);
        //#13
        Game resident = new Game(73179, "Resident Evil: 7 Biohazard", Category.ADVENTURE, Platform.PLAYSTATION_4, 
        4, 60);
        //#14
        Game tekken = new Game(63983, "Tekken 8", Category.FIGHTING, Platform.PLAYSTATION_5, 4, 70);
        //#15
        Game fortnite = new Game(13897, "Fortnite", Category.ACTION, Platform.XBOX_ONE, 4, 0);
        //#16
        Game phasmo = new Game(43791, "Phasmophobia", Category.PUZZLE, Platform.STEAM, 5, 20);
        //#17
        Game terria = new Game(61873, "Terria", Category.SANDBOX, Platform.STEAM, 5, 5);
        //#18
        Game gow = new Game(63827, "God of War Ragnarok", Category.ADVENTURE, Platform.PLAYSTATION_5, 5, 70);
        Game gta = new Game(12132, "Grand Theft Auto 6", Category.ACTION, Platform.PLAYSTATION_5, 5, 70);
        Game aot = new Game(48321, "Attack on Titan 3", Category.ACTION, Platform.STEAM, 4, 70);
        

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
        /*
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
        */

        /* -----   Project 3   ----- */
        /*
        Game[] arrayGames = {spiderman, mario, astro, infamous, gow, sonic, nba, mario3, fable2, keen, goldenEye, halo2, minecraft, resident, tekken, fortnite, phasmo, terria};
        
        Arcade tournament = new Arcade();
        
        for(int i = 0; i < 16; i++){
            tournament.add(arrayGames[i]);
        }
        System.out.println(tournament.toString());

        System.out.println("\n\n");
        System.out.println("// Starting a Category tournament //");
        System.out.println("\n");

        tournament.start(Category.PLATFORM);

        while (!tournament.donePlaying()){
            System.out.println(tournament.playNext());
        }

        System.out.println("\n\n");
        System.out.println("// Starting a Category tournament //");
        System.out.println("\n");

        tournament.start(Platform.PLAYSTATION_5);

        while (!tournament.donePlaying()) {
            System.out.println(tournament.playNext());
        }
        */
        /* -----   Project 4   ----- */
        Game[] arrayGames = {spiderman, mario, astro, infamous, gow, sonic, nba, mario3, fable2, keen, goldenEye, halo2, minecraft, resident, tekken, fortnite, phasmo, terria, gta, aot};

        GameBinaryTree gameTree = new GameBinaryTree();
        
        for(int i = 0; i < 20; i++){
            gameTree.add(arrayGames[i]);
        }

        System.out.println(gameTree.toTextDrawing());

        System.out.println(gameTree.toGameList(Category.ACTION));

        System.out.println();

        System.out.println(gameTree.toGameList(Platform.PLAYSTATION_5));

    }
}
