enum Category {
    ACTION,
    ADVENTURE,
    FIGHTING,
    PLATFORM,
    RPG,
    PUZZLE,
    SPORTS,
    SANDBOX,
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
    STEAM,
    NINTENDO_SWITCH,
    OTHER
}


public class Game {
    public int id;
    public String name;
    public Platform platform;
    public Category category;
    public int rating;
    public int cost;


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
            case SANDBOX:
                return "Sandbox";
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
            case STEAM:
                return "Steam launcher";
            case NINTENDO_SWITCH:
                return "Nintendo Switch";
            case OTHER:
                return "Other";
            default:
                return "Unknown";
        }

    }

    Game(int id, String name, Category category, Platform platform, int rating, int cost) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.platform = platform;
        this.rating = rating;
        this.cost = cost;
    }

    public String nickname() {
        return this.name + " (" + toName(this.platform) + ").";
    }
    public String description() {
        return this.name + ", on the " + toName(this.platform) + ", is a " + this.rating + " star " + toName(this.category) + " game that costs $" + this.cost;
    }
    public String toString() {
        return nickname();
    }
}


