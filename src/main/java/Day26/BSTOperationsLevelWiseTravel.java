package Day26;


import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class BSTOperationsLevelWiseTravel {

    static Node root;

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



    public static void main(String[] args) {

        BSTOperationsLevelWiseTravel tree = new BSTOperationsLevelWiseTravel();

        // INSERT
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println("Printing BST:  via LWT");
        LVT(root);


    }

    public static void LVT(Node root){

        if(root == null){
            return;
        }

        Queue<Node> q = new ArrayDeque<>() ;
        q.offer(root);
        while(!q.isEmpty()){
            Node cn = q.poll();
            System.out.println(cn.data);

            Node leftChild = cn.left;
            Node rightChild = cn.right;

            if(leftChild  != null){
                q.offer(leftChild);
            }

            if(rightChild != null){
                q.offer(rightChild);
            }


        }



    }


    public static void inorderViaExternalStack(Node root){

        if(root == null){
            return;
        }

        Stack<Node> q = new Stack<>() ;
        q.push(root);


        while(!q.isEmpty()){
            Node cn = q.pop();
            System.out.println(cn.data);

            Node leftChild = cn.left;
            Node rightChild = cn.right;

            if(leftChild  != null){
              //  q.offer(leftChild);
            }

            if(rightChild != null){
              //  q.offer(rightChild);
            }


        }



    }


}
