public class ReverseLL {
    static class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }
    public static void reverse(Node LL)
    {
        Node temp = LL;
        Node next = null;
        Node prev = null;
        while(temp != null)
        {
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }
        LL = prev;
        temp = LL;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next; 
        }
    }
    public static void main(String args[])
    {
        //Scanner sc = new Scanner(System.in);
        Node LL = new Node(1);
        LL.next = new Node(2);
        LL.next.next = new Node(3);
        LL.next.next.next = new Node(4);
        LL.next.next.next.next = new Node(5);
        Node temp = LL;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next; 
        }
        reverse(LL);

    }
}
