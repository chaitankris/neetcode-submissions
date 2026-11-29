/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null)
            return null;
        HashMap<Node, Node> map = new HashMap<>();
        Node first = head;
        // create new node for each node 
        while(first != null){
            map.put(first, new Node(first.val));
            first = first.next;
        }

        first = head;
        // map the pointers 
        while(first != null){
            Node start = map.get(first);
            start.next = first.next == null ? null : map.get(first.next);
            start.random = first.random == null ? null : map.get(first.random);
            first = first.next;
        }

        return map.get(head);
    }
}
