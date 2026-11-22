package Day25;
import java.util.*;


class BinaryTree {

    class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }


    Node root;

    // 1. INSERTION - BFS
    void insert(int data) {

        Node newNode = new Node(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (current.left == null) {
                current.left = newNode;
                return;
            } else {
                queue.add(current.left);
            }

            if (current.right == null) {
                current.right = newNode;
                return;
            } else {
                queue.add(current.right);
            }
        }
    }

    // 2. SEARCH - BFS
    boolean search(int key) {

        if (root == null) {
            return false;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (current.data == key) {
                return true;
            }

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        return false;
    }

    // 3. DELETE - DEEPEST RIGHTMOST REPLACEMENT
    boolean delete(int key) {

        if (root == null) {
            return false;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        Node target = null;
        Node deepest = null;
        Node parent = null;
        boolean isLeftChild = false;

        while (!queue.isEmpty()) {

            Node current = queue.poll();
            deepest = current;

            if (target == null && current.data == key) {
                target = current;
            }

            if (current.left != null) {
                parent = current;
                isLeftChild = true;
                queue.add(current.left);
            }

            if (current.right != null) {
                parent = current;
                isLeftChild = false;
                queue.add(current.right);
            }
        }

        if (target == null) {
            return false;
        }

        if (deepest == root) {
            root = null;
            return true;
        }

        target.data = deepest.data;

        if (isLeftChild) {
            parent.left = null;
        } else {
            parent.right = null;
        }

        return true;
    }

    // 4. PREORDER - DFS
    void preorder(Node current) {

        if (current == null) {
            return;
        }

        System.out.print(current.data + " ");

        preorder(current.left);
        preorder(current.right);
    }

    // 5. INORDER - DFS
    void inorder(Node current) {

        if (current == null) {
            return;
        }

        inorder(current.left);

        System.out.print(current.data + " ");

        inorder(current.right);
    }

    // 6. POSTORDER - DFS
    void postorder(Node current) {

        if (current == null) {
            return;
        }

        postorder(current.left);
        postorder(current.right);

        System.out.print(current.data + " ");
    }

    // 7. LEVEL ORDER - BFS
    void levelOrder() {

        if (root == null) {
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            System.out.print(current.data + " ");

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }
    }

    // 8. COUNT TOTAL NODES
    int countNodes() {

        if (root == null) {
            return 0;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        int count = 0;

        while (!queue.isEmpty()) {

            Node current = queue.poll();
            count++;

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        return count;
    }

    // 9. COUNT LEAF NODES
    int countLeafNodes() {

        if (root == null) {
            return 0;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        int count = 0;

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (current.left == null && current.right == null) {
                count++;
            }

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        return count;
    }

    // 10. HEIGHT - BFS
    int height() {

        if (root == null) {
            return 0;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        int height = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                Node current = queue.poll();

                if (current.left != null) {
                    queue.add(current.left);
                }

                if (current.right != null) {
                    queue.add(current.right);
                }
            }

            height++;
        }

        return height;
    }

    // 11. FIND MINIMUM
    int findMin() {

        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        int min = root.data;

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            min = Math.min(min, current.data);

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        return min;
    }

    // 12. FIND MAXIMUM
    int findMax() {

        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        int max = root.data;

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            max = Math.max(max, current.data);

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        return max;
    }
}

public class BinaryTreeRunner {

    public static void main(String[] args) {

        BinaryTree tree = new BinaryTree();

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

        System.out.print("Preorder: ");
        tree.preorder(tree.root);
        System.out.println();

        System.out.print("Inorder: ");
        tree.inorder(tree.root);
        System.out.println();

        System.out.print("Postorder: ");
        tree.postorder(tree.root);
        System.out.println();

        System.out.print("Level Order: ");
        tree.levelOrder();
        System.out.println();

        System.out.println("Total Nodes: "
                + tree.countNodes());

        System.out.println("Leaf Nodes: "
                + tree.countLeafNodes());

        System.out.println("Height: "
                + tree.height());

        System.out.println("Minimum: "
                + tree.findMin());

        System.out.println("Maximum: "
                + tree.findMax());

        System.out.println("Delete 30: "
                + tree.delete(30));

        System.out.print("After Deletion: ");
        tree.levelOrder();
        System.out.println();
    }
}

