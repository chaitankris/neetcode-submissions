class LRUCache {
    // Doubly LinkedList 
    class Node{
        int key;
        int val;
        Node next;
        Node prev;
        public Node(int key, int val){
            this.key = key;
            this.val = val;
            this.next = null;
            this.prev = null;
        }
    }
    int capacity = 0;
    Node head = new Node(0,0);
    Node tail = new Node(0,0);
    HashMap<Integer, Node> map;

    public LRUCache(int capacity) {
        map = new HashMap<>(capacity);
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node n = map.get(key);
        // Fix 1: Mark as most recently used
        remove(n);
        add(n);
        return n.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node cur = map.get(key);
            // update the val 
            cur.val = value;
            remove(cur);
            add(cur);
        }else{
            if(map.size() == capacity){
                // remove from last;
                Node n = tail.prev;
                remove(n);
                map.remove(n.key);
            }

            Node n = new Node(key, value);
            map.put(key, n);
            add(n);
        }
    }

    public void add(Node n){
        Node cur = head.next;
        n.next = cur;
        n.prev = head;
        head.next = n;
        cur.prev = n;
    }

    public void remove(Node n){
       Node nPrev = n.prev;
       Node nNext = n.next;

       nPrev.next = nNext;
       nNext.prev = nPrev;
    }
}
