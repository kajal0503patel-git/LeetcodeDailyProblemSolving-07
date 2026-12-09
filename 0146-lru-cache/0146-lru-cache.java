import java.util.HashMap;
import java.util.Map;

class LRUCache {
    private class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Node head; // Dummy head (Most Recently Used side)
    private final Node tail; // Dummy tail (Least Recently Used side)

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        
        // Dummy nodes null checks se bachate hain
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }
        Node node = cache.get(key);
        // Access hua hai, isliye front (head ke baad) move karo
        remove(node);
        insertToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            // Key pehle se hai: value update karo aur front mein lao
            Node existingNode = cache.get(key);
            existingNode.value = value;
            remove(existingNode);
            insertToFront(existingNode);
        } else {
            // Capacity full hai to tail ke pehle wala (LRU) node hatao
            if (cache.size() == capacity) {
                Node lruNode = tail.prev;
                remove(lruNode);
                cache.remove(lruNode.key);
            }
            Node newNode = new Node(key, value);
            insertToFront(newNode);
            cache.put(key, newNode);
        }
    }

    // List se node ko disconnect karna - O(1)
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Head ke turant baad node lagana - O(1)
    private void insertToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */