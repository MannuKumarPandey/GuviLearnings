package Day25;


class Node {

    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}

class BST {

    Node root;

    void insert(int data) {

        Node newNode = new Node(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Node current = root;

        while (true) {

            if (data < current.data) {

                if (current.left == null) {
                    current.left = newNode;
                    return;
                }

                current = current.left;

            } else if (data > current.data) {

                if (current.right == null) {
                    current.right = newNode;
                    return;
                }

                current = current.right;

            } else {
                return;
            }
        }
    }

    boolean search(int key) {

        Node current = root;

        while (current != null) {

            if (current.data == key) {
                return true;
            }

            if (key < current.data) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }
}

public class BSTRunner {

    public static void main(String[] args) {

        BST tree = new BST();

        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            tree.insert(value);
        }

        System.out.println("Root: " + tree.root.data);

        System.out.println("Left Child: "
                + tree.root.left.data);

        System.out.println("Right Child: "
                + tree.root.right.data);

        System.out.println("Search 40: "
                + tree.search(40));

        System.out.println("Search 90: "
                + tree.search(90));

        tree.insert(65);

        System.out.println("Search 65: "
                + tree.search(65));
    }
}
