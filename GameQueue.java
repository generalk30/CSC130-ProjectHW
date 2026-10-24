public class GameQueue {
    GameList queue = new GameList();

    public GameQueue(){ 
        queue = new GameList();
    }
    public GameQueue(GameList input){
        queue = input;
    }

    public void enqueue(Game input){
        queue.addTail(input);
    }
    public Game dequeue(){
        return queue.removeHead();
    }
    public boolean isEmpty(){
        return queue.isEmpty();
    }
    public String toString(){
        return queue.toString();
    }
}
