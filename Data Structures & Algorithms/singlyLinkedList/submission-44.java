class Node {
    int val;
    Node next;

    public Node(int val) {
        this.val = val;
        next = null;
    }

    public Node(int val, Node next) {
        this.val = val;
        this.next = next;
    }
}

class LinkedList {
    Node head;
    int endIndex;

    public LinkedList() {
        this.head = null;
        this.endIndex = -1;
    }

    public int get(int index) {
        if (index > endIndex || index < 0)
            return -1;
        Node curr = this.head;
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }
        return curr.val;
    }

    public void insertHead(int val) {
        if (endIndex == -1) {
            this.head = new Node(val);
            this.endIndex += 1;
            return;
        }

        Node newHead = new Node(val, this.head);
        this.head = newHead;
        this.endIndex += 1;
    }

    public void insertTail(int val) {
        if (endIndex == -1) {
            this.head = new Node(val);
            this.endIndex += 1;
            return;
        }
        Node newTail = new Node(val);
        Node curr = this.head;
        for (int i = 0; i < endIndex; i++) {
            curr = curr.next;
        }
        curr.next = newTail;
        this.endIndex += 1;
        return;
    }

    public boolean remove(int index) {
        if (index > endIndex || index < 0)
            return false;

        if (index == 0) {
            this.head = this.head.next;
            this.endIndex += -1;
            return true;
        }

        Node curr = this.head;
        for (int i = 0; i < index - 1; i++) {
            curr = curr.next;
        }

        if (index == this.endIndex) {
            curr.next = null;
        } else {
            curr.next = curr.next.next;
        }

        this.endIndex += -1;

        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> sol = new ArrayList<>();
        if (0 > endIndex)
            return sol;
        Node curr = this.head;
        for (int i = 0; i < endIndex + 1; i++) {
            sol.add(curr.val);
            curr = curr.next;
        }
        return sol;
    }
}
