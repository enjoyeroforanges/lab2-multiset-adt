
// Node is only used inside the LinkedList class, so we define it in the same file;
// there can only be one public class in a file, but there can also be non-public classes.
class Node {
    int item;
    Node next;
    Node(int item) {
        this.item = item;
    }
}


public class LinkedListMultiSet extends MultiSet {

    // a linked list initially is empty
    private Node front;
    private int size;


    public void add(int item) {
        if (front == null){
            front = new Node(item);
        }
        else {
            Node head = front;
            while (head.next != null){
                head = head.next;
            }
            head.next = new Node(item);
        }
        size++;

    }

    public void remove(int item) {
        if (front == null){
            return;
        }
        else if (front.item == item){
            front.item = 0;
            front = front.next;
        }
        else if (front.next == null){
            return;
        }
        else {
            Node slow = front;
            Node fast = front.next;
            while (fast.item != item) {
                // end, didnt find item
                if (fast.next == null) {
                    return;
                }
                slow = slow.next;
                fast = fast.next;
            }
            fast.item = 0;
            slow.next = fast.next;
        }

    }

    public boolean contains(int item) {
        Node head = front;
        if (head == null){
            return false;
        }
        while (head.item != item){
            if (head.next == null){
                return false;
            }
            head = head.next;
        }
        return true;
    }

    public boolean isEmpty() {
        return front == null;
    }


    public int count(int item) {
        int tot = 0;
        Node head = front;
        if (head == null){
            return tot;
        }
        while (head.next != null){
            if (head.item == item){
                tot++;
            }
            head = head.next;
        }
        if (head.item == item){
            tot++;
        }
        return tot;
    }

    public int size() {
        int tot = 0;
        Node head = front;
        if (front == null){
            return tot;
        }
        else{
            tot++;
            while (head.next != null){
                tot++;
                head = head.next;
            }
            return tot;
        }

    }
}
