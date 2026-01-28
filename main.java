
public class Main {
    public static void main(String[] args) {
        MyBSTree<Integer> tree = new MyBSTree<>();

        tree.insert(10);
        tree.insert(5);
        tree.insert(15);
        tree.insert(3);
        tree.insert(7);
        tree.insert(12);
        tree.insert(17);
        tree.insert(10); 

        System.out.println("Tree contains 7? " + tree.containsItem(7));
        System.out.println("Tree contains 8? " + tree.containsItem(8));

        System.out.println("Size: " + tree.getSize());

        System.out.print("In-order print: ");
        tree.printInOrder();

        System.out.println("toString output: " + tree.toString());
    }
}
