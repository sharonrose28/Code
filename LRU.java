import java.util.*;
public class LRU {
    class ListNode
    {
        int key;
        int value;
        ListNode prev, next;
        ListNode(int key, int value)
        {
            this.key = key;
            this.value = value;
            prev = next = null;
        }
    }
    int capacity;
    ListNode head, tail;
     HashMap <Integer, ListNode> mp;
    LRU(int capacity)
    {
        this.capacity = capacity;
        head = new ListNode(0,0);
        tail = new ListNode(0,0);
        head.next = tail;
        tail.prev = head;
        mp = new HashMap<>();
    }
    public  int get(int key)
    {
        if(mp.containsKey(key))
        {
            ListNode node = mp.get(key);
            remove(node);
            addNode(node);
            return node.value;
        }
        return -1;
    }
    public  void addNode(ListNode node)
    {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }
    public  void remove(ListNode node)
    {
        ListNode prevNode = node.prev;
        ListNode nextNode = node.next;
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }
    public  void put(int key, int value)
    {
        if(mp.containsKey(key))
        {
            ListNode node = mp.get(key);
            node.value = value;
            remove(node);
            addNode(node);
        }
        else{
            if(capacity == mp.size())
            {
                ListNode node = tail.prev;
                remove(node);
                mp.remove(node.key);
            }
            ListNode node = new ListNode(key, value);
            addNode(node);
            mp.put(key, node);
        }
    }

    public static void main(String args[])
    {
        LRU lru = new LRU(4);
        lru.put(2,7);
        lru.put(3,4);
        lru.put(2,3);
        System.out.print(lru.get(2));
        lru.put(5,2);
        lru.put(7,9);
        lru.put(1,5);
        System.out.print(lru.get(3));
        
    }
}
