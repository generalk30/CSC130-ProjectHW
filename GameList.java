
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
    public void addHead(Game initValue){
        Node added = new Node(initValue);

        if (this.head == null){
            this.head = added;
            this.tail = added;
        } else {
            this.tail.next = added;
            this.tail = added;
        }
    }
    public void addTail(Game initValue){
        Node added = new Node(initValue);

        if (this.head == null){
            this.head = added;
            this.tail = added;
        } else {
            this.tail.next = added;
            this.tail = added;
        }
    }
    public boolean isEmpty(){
        return head == null && tail == null;
    }
    public Game removeHead(){
        Game result;
        if (this.head == null)
            result = null;
        else if (head == tail){
            result = this.head.value;
            head = null;
            tail = null;
        } else {
            result = this.head.value;
            this.head = this.head.next;
        }
        return result;
    }
    /*
    public Game find(int value){

    }
    */
}
