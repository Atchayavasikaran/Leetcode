import java.util.HashMap;
import java.util.Map;

class LFUCache {
    class Node {
        int key, val, cnt;
        Node prev, next;
        Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.cnt = 1;
        }
    }

    class DoublyLinkedList {
        Node head, tail;
        int size;
        
        DoublyLinkedList() {
            head = new Node(0, 0);
            tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
            size = 0;
        }
        
        void addFirst(Node node) {
            Node nextNode = head.next;
            head.next = node;
            node.prev = head;
            node.next = nextNode;
            nextNode.prev = node;
            size++;
        }
        
        void remove(Node node) {
            Node prevNode = node.prev;
            Node nextNode = node.next;
            prevNode.next = nextNode;
            nextNode.prev = prevNode;
            size--;
        }
        
        Node removeLast() {
            if (size > 0) {
                Node node = tail.prev;
                remove(node);
                return node;
            }
            return null;
        }
    }

    int capacity, size, minFreq;
    Map<Integer, Node> nodeMap;
    Map<Integer, DoublyLinkedList> freqMap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.minFreq = 0;
        this.nodeMap = new HashMap<>();
        this.freqMap = new HashMap<>();
    }
    
    public int get(int key) {
        Node node = nodeMap.get(key);
        if (node == null) return -1;
        update(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if (capacity == 0) return;
        
        if (nodeMap.containsKey(key)) {
            Node node = nodeMap.get(key);
            node.val = value;
            update(node);
        } else {
            if (size == capacity) {
                DoublyLinkedList minFreqList = freqMap.get(minFreq);
                Node evictedNode = minFreqList.removeLast();
                nodeMap.remove(evictedNode.key);
                size--;
            }
            size++;
            minFreq = 1;
            Node newNode = new Node(key, value);
            DoublyLinkedList list = freqMap.getOrDefault(1, new DoublyLinkedList());
            list.addFirst(newNode);
            freqMap.put(1, list);
            nodeMap.put(key, newNode);
        }
    }
    
    private void update(Node node) {
        int freq = node.cnt;
        DoublyLinkedList list = freqMap.get(freq);
        list.remove(node);
        
        if (freq == minFreq && list.size == 0) {
            minFreq++;
        }
        
        node.cnt++;
        DoublyLinkedList newList = freqMap.getOrDefault(node.cnt, new DoublyLinkedList());
        newList.addFirst(node);
        freqMap.put(node.cnt, newList);
    }
}