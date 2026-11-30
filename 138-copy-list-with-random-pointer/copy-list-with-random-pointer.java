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
        Map<Node, Node> mpp = new HashMap<>();
        for(Node temp = head; temp != null; temp = temp.next) {
            mpp.put(temp, new Node(temp.val));
        }
        Node newHead = mpp.get(head);
        for(Node temp = head; temp != null; temp = temp.next) {
            mpp.get(temp).next = mpp.get(temp.next);
            mpp.get(temp).random = mpp.get(temp.random);
        }

        return newHead;
    }
}