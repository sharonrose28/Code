import java.util.*;
public class BinaryTreeHeight {
    static class Node
    {
        int data;
        Node left;
        Node right;
        Node(int data)
        {
            this.data = data;
            left = right = null;
        }
    }
    public static int height(Node node)
    {
        if(node == null) return 0;
        int left = height(node.left);
        int right = height(node.right);
        return 1 + Math.max(left, right);
    }
    public static void main(String args[])
    {
        Node node = new Node(7);
        node.left = new Node(5);
        node.right = new Node(9);
        node.left.left = new Node(3);
        node.left.left.left = new Node(1);
        node.left.left.left.left = new Node(0);
        System.out.print(height(node));
    }

}
