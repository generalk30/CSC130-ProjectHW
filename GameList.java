
public class GameList {
    private class Node {
        public Node next;
        public game value;

        public Node (game initValue) {
            this.value = initValue;
            this.next = null;
        }
        public Node (game initValue, Node initNext) {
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
