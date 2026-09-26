enum Category {
    ACTION,
    ADVENTURE,
    FIGHTING,
    PLATFORM,
    RPG,
    PUZZLE,
    SPORTS,
    OTHER
}
enum Platform {
    ARCADE,
    ATARI_2600,
    DOS,
    COMMODORE_64,
    APPLE_2,
    NES,
    SUPER_NINTENDO,
    NINTENDO_64,
    PLAYSTATION,
    PLAYSTATION_2,
    PLAYSTATION_3,
    PLAYSTATION_4,
    PLAYSTATION_5,
    XBOX,
    XBOX_360,
    XBOX_ONE,
    XBOX_X,
    OTHER
}


class game {
    int id;
    String name;
    Platform platform;
    Category category;
    int rating;
    int cost;


    private String toName(Category category) {
        switch (category) {
            case ACTION:
                return "Action";
            case ADVENTURE:
                return "Adventure";
            case FIGHTING:
                return "Fighting";
            case PLATFORM:
                return "Platform";
            case RPG:
                return "RPG";
            case PUZZLE:
                return "Puzzle";
            case SPORTS:
                return "Sports";
            case OTHER:
                return "Other";
            default:
                return "Indie";
        }
    }
    private String toName(Platform platform) {
        switch (platform) {
            case ARCADE:
                return "Arcad4e";
            case ATARI_2600:
                return "Atari 2600";
            case DOS:
                return "DOS";
            case COMMODORE_64:
                return "Commodore 64";
            case APPLE_2:
                return "Apple 2";
            case NES:
                return "NES";
            case SUPER_NINTENDO:
                return "Super Nintendo";
            case NINTENDO_64:
                return "Ninetendo 64";
            case PLAYSTATION:
                return "Playstation";
            case PLAYSTATION_2:
                return "Playstation 2";
            case PLAYSTATION_3:
                return "Playstation 3";
            case PLAYSTATION_4:
                return "Playstation 4";
            case PLAYSTATION_5:
                return "Playstation 5";
            case XBOX:
                return "Xbox";
            case XBOX_360:
                return "Xbox 360";
            case XBOX_ONE:
                return "Xbox One";
            case XBOX_X:
                return "Xbox X";
            case OTHER:
                return "Other";
            default:
                return "Unknown";
        }

    }

    game(int id, String name, Category category, Platform platform, int rating, int cost) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.platform = platform;
        this.rating = rating;
        this.cost = cost;
    }

    public String nickname() {
        return this.name + " (" + toName(this.platform) + ") .";
    }
    public String description() {
        return this.name + ", on the " + toName(this.platform) + ", is a " + this.rating + " star " + toName(this.category) + " game that costs $" + this.cost + ".";
    }
    public String toString() {
        return nickname();
    }

}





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
