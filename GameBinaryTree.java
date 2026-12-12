public class GameBinaryTree {
    private class Node {
        private Node left;
        private Node right;
        public Game value;

        Node(Game value){
            this.value = value;
            this.left = null;
            this.right = null;
        }
        public void add(Game insert){
            if (insert.id < this.value.id ){
                if (left == null){
                    left = new Node(insert);
                } else {
                    left.add(insert);
                }
            }
            if (insert.id > this.value.id ){
                if (right == null){
                    right = new Node(insert);
                } else {
                    right.add(insert);
                }
            }
        }
        public String toTextDrawing(int indent){
            String result = "";

            for (int i = 0; i < indent; i++){
                result += " ";    
            }
            result += "+---- ";
            result += this.value.id + ": " + this.value.nickname() + "\n";

            if (this.left != null){
                result += this.left.toTextDrawing(indent + 4);
            }
            if (this.right != null) {
                result += this.right.toTextDrawing(indent + 4);
            }

            return result;
        }
        public void addToList(GameList list, Platform platform){
            if (left != null){
                left.addToList(list, platform);
            }
            if (right != null){
                right.addToList(list, platform);
            }
            if (value.platform == platform){
                list.addTail(value);
            }
        }
        public void addToList(GameList list, Category category){
            if (left != null){
                left.addToList(list, category);
            }
            if (right != null){
                right.addToList(list, category);
            }
            if (value.category == category){
                list.addTail(value);
            }
        }
    }
    private Node root;

    GameBinaryTree(){
        root = null;
    }
    public void add(Game insert){
        if (root == null){
            root = new Node(insert);
        } else {
            root.add(insert);
        }
    }
    public String toTextDrawing(){
        if (root == null){
            return "";
        } else {
            return root.toTextDrawing(0);
        }
    }

    public GameList toGameList(Platform platform){
        GameList list = new GameList();

        if (this.root != null){
            this.root.addToList(list, platform);
        }

        return list;
    }

    public GameList toGameList(Category category){
        GameList list = new GameList();

        if (this.root != null){
            this.root.addToList(list, category);
        }

        return list;
    }
}
