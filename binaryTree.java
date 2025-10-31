import java.util.*;
class Node
{
    int data;
    Node left;
    Node right;
    Node(int data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
public class binaryTree {
    public static void inorder(Node root)
    {
        if(root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    public static void preorder(Node root)
    {
        if(root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    } 
   public static void main(String args[])
   {
    Scanner sc = new Scanner(System.in);
    Node node = new Node(10);
    node.left = new Node(5);
    node.right = new Node(15);
    node.left.left = new Node(3);
    node.left.right = new Node(7);
    node.right.left = new Node(13);
    node.right.right = new Node(17);
    inorder(node);
    System.out.println();
    preorder(node);

   } 
}
