class Node {
    int val;
    Node next;
    public Node(int val){
        this.val = val;
        next = null;
    }
}

class MinStack {
    Node minTop;
    Node top;

    public MinStack() {
        minTop = null;
        top = null;
    }
    
    public void push(int val) {
        if(top == null){
            top = new Node(val);
            minTop = new Node(val);
        } else {
            Node newTop = new Node(val);
            newTop.next = top;
            top = newTop;
            
            Node newMin = new Node(Math.min(minTop.val, val));
            newMin.next = minTop;
            minTop = newMin;
        }
    }
    
    public void pop() {
        top = top.next;
        minTop = minTop.next;
    }
    
    public int top() {
        return top.val;
    }
    
    public int getMin() {
        return minTop.val;
    }
}