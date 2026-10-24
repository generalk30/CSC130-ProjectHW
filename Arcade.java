public class Arcade {
    private GameList games = new GameList();
    private GameQueue playQueue = new GameQueue();

    public Arcade(){
        games = new GameList();
    }

    public void add(Game input){
        games.addTail(input);
    }

    public String toString(){
        return games.toString();
    }

    public void start(Platform input){
        GameList platformGames = games.sublist(input);
        playQueue = new GameQueue(platformGames);
    }
    public void start(Category input){
        GameList CategoryGames = games.sublist(input);
        playQueue = new GameQueue(CategoryGames);
    }

    public Game playNext(){
        return playQueue.dequeue(); 
    }
    public boolean donePlaying(){
        return playQueue.isEmpty();
    }
}
