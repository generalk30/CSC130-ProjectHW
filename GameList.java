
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
            added.next = this.head;
            this.head = added;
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
            this.head = null;
            this.tail = null;
        } else {
            result = this.head.value;
            this.head = this.head.next;
        }
        return result;
    }

    public Game find(int initValue){
        Node current = head;
        
        while (current != null){
            if(current.value.id == initValue){
                return current.value;
            } else {
                current = current.next;
            }
        }
        return null;
    }
    
    public GameList sublist(Category initCategory){
        GameList output = new GameList();
        Node current = head;
        
        while (current != null){
            if (current.value.category == initCategory){
                output.addTail(current.value);
            }
            current = current.next;
        }
        return output;
    }
    
    public GameList sublist(Platform initPlatform){
        GameList output = new GameList();
        Node current = head;
        
        while (current != null){
            if (current.value.platform == initPlatform){
                output.addTail(current.value);
            }
            current = current.next;
        }
        return output;
    }
    
    public String toString(){
        Node current = head;
        String output = "";
        while (current != null){
            output += current.value.description() + " --> ";
            current = current.next;
        }
        return output + "Null Node";
    }
    
    
}
