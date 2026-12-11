class LinkedList {
  public static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }
     
    private Node head;
    private Node tail;
    private int size;

    public LinkedList() {
        head = new Node(-1);
        tail = head;
        size = 0;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }
        Node curr = head.next;
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }
        return curr.val;
    }

    public void insertHead(int val) {
         Node newNode = new Node(val);
         newNode.next = head.next;
         head.next = newNode;
         if (tail == head) {
            tail = newNode;
         }
         size++;
    }

    public void insertTail(int val) {
         tail.next = new Node(val);
         tail = tail.next;
         size++;
    }

    public boolean remove(int index) {
        if (index < 0 || index >= size) {
            return false;
        }
        Node curr = head;
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }
        if (curr.next == tail) {
            tail = curr;
        }
        curr.next = curr.next.next;
        size--;
        return true;
    }
    
    public ArrayList<Integer> getValues(){
        ArrayList<Integer> res = new ArrayList<>();
        Node curr = head.next;
        while (curr != null) {
            res.add(curr.val);
            curr = curr.next;
        }
        return res;
    }
}
        