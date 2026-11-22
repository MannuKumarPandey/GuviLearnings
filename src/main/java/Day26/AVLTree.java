package Day26;

public class AVLTree {

    Node root;

    class Node {

        int data;
        int height;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.height = 1;
        }
    }

    // Find height of a node
    int height(Node root) {

        if (root == null) {
            return 0;
        }

        return root.height;
    }

    // Calculate balance factor
    int getBalance(Node root) {

        if (root == null) {
            return 0;
        }

        return height(root.left) - height(root.right);
    }

    // Right Rotation
    Node rightRotate(Node root) {

        Node newRoot = root.left;
        Node temp = newRoot.right;

        newRoot.right = root;
        root.left = temp;

        // Update heights
        root.height = 1 + Math.max(
                height(root.left), height(root.right));

        newRoot.height = 1 + Math.max(
                height(newRoot.left), height(newRoot.right));

        return newRoot;
    }

    // Left Rotation
    Node leftRotate(Node root) {

        Node newRoot = root.right;
        Node temp = newRoot.left;

        newRoot.left = root;
        root.right = temp;

        // Update heights
        root.height = 1 + Math.max(
                height(root.left), height(root.right));

        newRoot.height = 1 + Math.max(
                height(newRoot.left), height(newRoot.right));

        return newRoot;
    }

    // INSERT OPERATION
    void insert(int data) {

        root = insertNode(root, data);
    }

    Node insertNode(Node root, int data) {

        if (root == null) {
            return new Node(data);
        }

        // Normal BST insertion
        if (data < root.data) {
            root.left = insertNode(root.left, data);
        }
        else if (data > root.data) {
            root.right = insertNode(root.right, data);
        }
        else {
            return root; // Duplicate not allowed
        }

        // Update height
        root.height = 1 + Math.max(
                height(root.left), height(root.right));

        int balance = getBalance(root);

        // LL Case
        if (balance > 1 && data < root.left.data) {
            return rightRotate(root);
        }

        // RR Case
        if (balance < -1 && data > root.right.data) {
            return leftRotate(root);
        }

        // LR Case
        if (balance > 1 && data > root.left.data) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // RL Case
        if (balance < -1 && data < root.right.data) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    // SEARCH OPERATION
    boolean search(int data) {

        return searchNode(root, data);
    }

    boolean searchNode(Node root, int data) {

        if (root == null) {
            return false;
        }

        if (root.data == data) {
            return true;
        }

        if (data < root.data) {
            return searchNode(root.left, data);
        }

        return searchNode(root.right, data);
    }

    // Find minimum node
    Node findMin(Node root) {

        if (root.left == null) {
            return root;
        }

        return findMin(root.left);
    }

    // DELETE OPERATION
    void delete(int data) {

        root = deleteNode(root, data);
    }

    Node deleteNode(Node root, int data) {

        if (root == null) {
            return null;
        }

        // Normal BST deletion
        if (data < root.data) {
            root.left = deleteNode(root.left, data);
        }
        else if (data > root.data) {
            root.right = deleteNode(root.right, data);
        }
        else {

            // Zero or one child
            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }

            // Two children: find successor
            Node successor = findMin(root.right);
            root.data = successor.data;

            root.right = deleteNode(root.right, successor.data);
        }

        // Update height
        root.height = 1 + Math.max(
                height(root.left), height(root.right));

        int balance = getBalance(root);

        // LL Case
        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }

        // LR Case
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // RR Case
        if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }

        // RL Case
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    // INORDER TRAVERSAL
    void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        // Insert elements
        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        tree.insert(40);
        tree.insert(50);
        tree.insert(25);

        System.out.print("Inorder: ");
        tree.inorder(tree.root);

        System.out.println("\nSearch 25: " + tree.search(25));

        // Delete element
        tree.delete(40);

        System.out.print("After Delete: ");
        tree.inorder(tree.root);
    }
}
