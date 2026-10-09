
public class GameList {
    private class Node {
        public Node next;
        public Game value;

        public Node (Game initValue) {
            this.value = initValue;
            this.next = null;
        }
        public Node (Game initValue, Node initNext) {
            this.value = initValue;
            this.next = initNext;
        }
    }
    private Node head;
    private Node tail;

    public String about(){
        return "Arthur J. Garcia is the creator of this node class";
    }
    public void addHead(){

    }
}
