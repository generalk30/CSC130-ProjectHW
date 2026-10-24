public class GameStack {
    GameList stack = new GameList();

    public GameStack(){
        stack = new GameList();
    }
    public GameStack(GameList input){
        stack = input;
    }

    public void push(Game input) {
        stack.addHead(input);
    }
    public Game pop(){
        return stack.removeHead();
    }
    public boolean isEmpty(){
        return stack.isEmpty();
    }
    public String toString(){
        return stack.toString();
    }
}