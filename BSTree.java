public class MyBSTree<T extends Comparable<T>> implements ITree<T> {

    private Node root;
    private int size = 0;

    class Node {
        public T data;
        public Node left;
        public Node right;

        public Node(T data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

        public void insert(T item) {
            int cmp = item.compareTo(data);
            if (cmp < 0) {
                if (left == null) {
                    left = new Node(item);
                    size++;
                } else {
                    left.insert(item);
                }
            } else if (cmp > 0) {
                if (right == null) {
                    right = new Node(item);
                    size++;
                } else {
                    right.insert(item);
                }
            }
        }

        public boolean contains(T item) {
            int cmp = item.compareTo(data);
            if (cmp == 0) return true;
            else if (cmp < 0) return left != null && left.contains(item);
            else return right != null && right.contains(item);
        }

        public void inOrderTraversal(StringBuilder sb) {
            if (left != null) left.inOrderTraversal(sb);
            sb.append(data).append(" ");
            if (right != null) right.inOrderTraversal(sb);
        }
    }

    public void insert(T item) {
        if (root == null) {
            root = new Node(item);
            size++;
        } else {
            root.insert(item);
        }
    }

    public boolean containsItem(T item) {
        if (root == null) return false;
        return root.contains(item);
    }

    public int getSize() {
        return size;
    }

    public void printInOrder() {
        if (root != null) {
            StringBuilder sb = new StringBuilder();
            root.inOrderTraversal(sb);
            System.out.println(sb.toString().trim());
        }
    }

    public String toString() {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        root.inOrderTraversal(sb);
        return sb.toString().trim();
    }
} 
