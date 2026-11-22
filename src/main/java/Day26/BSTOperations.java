package Day26;


public class BSTOperations {

    Node root;

    class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    // 1. INSERT OPERATION
    void insert(int data) {

        root = insertNode(root, data);
    }

    Node insertNode(Node root, int data) {

        if (root == null) {
            return new Node(data);
        }

        if (data < root.data) {
            root.left = insertNode(root.left, data);
        }
        else if (data > root.data) {
            root.right = insertNode(root.right, data);
        }

        return root;
    }

    // 2. SEARCH OPERATION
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
        else {
            return searchNode(root.right, data);
        }
    }

    // 3. DELETE OPERATION
    void delete(int data) {

        root = deleteNode(root, data);
    }

    Node deleteNode(Node root, int data) {

        if (root == null) {
            return null;
        }

        if (data < root.data) {

            root.left = deleteNode(root.left, data);

        }
        else if (data > root.data) {

            root.right = deleteNode(root.right, data);

        }
        else {

            // Case 1: No child
            // Case 2: One child

            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children

            Node successor = findMin(root.right);

            root.data = successor.data;

            root.right = deleteNode(root.right, successor.data);
        }

        return root;
    }

    // RECURSIVE FIND MINIMUM
    Node findMin(Node root) {

        if (root.left == null) {
            return root;
        }

        return findMin(root.left);
    }

    // 4. UPDATE OPERATION
    void update(int oldValue, int newValue) {

        if (!search(oldValue)) {
            System.out.println("Old value not found");
            return;
        }

        if (oldValue == newValue) {
            return;
        }

        if (search(newValue)) {
            System.out.println("New value already exists");
            return;
        }

        delete(oldValue);

        insert(newValue);

        System.out.println("Updated successfully");
    }

    // 5. INORDER TRAVERSAL
    void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        System.out.print(root.data + " ");

        inorder(root.right);
    }

    // 6. PREORDER TRAVERSAL
    void preorder(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preorder(root.left);

        preorder(root.right);
    }

    // 7. POSTORDER TRAVERSAL
    void postorder(Node root) {

        if (root == null) {
            return;
        }

        postorder(root.left);

        postorder(root.right);

        System.out.print(root.data + " ");
    }

    public static void main(String[] args) {

        BSTOperations tree = new BSTOperations();

        // INSERT
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.print("Initial BST: ");
        tree.inorder(tree.root);

        // SEARCH
        System.out.println("\nSearch 40: " + tree.search(40));
        System.out.println("Search 90: " + tree.search(90));

        // DELETE
        tree.delete(30);

        System.out.print("After Delete 30: ");
        tree.inorder(tree.root);

        // UPDATE
        System.out.println();
        tree.update(60, 65);

        System.out.print("After Update 60 to 65: ");
        tree.inorder(tree.root);

        // TRAVERSALS
        System.out.print("\nPreorder: ");
        tree.preorder(tree.root);

        System.out.print("\nPostorder: ");
        tree.postorder(tree.root);
    }
}
