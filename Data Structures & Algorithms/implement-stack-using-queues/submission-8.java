class MyStack {
    private Queue<Integer> q1;
    private Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    public void push(int x) {
        if(!q2.isEmpty()){
            q2.add(x);
        } else {
            q1.add(x);
        }
    }

    public int pop() {
        int count = Math.max(q1.size(), q2.size());
        if(q2.isEmpty()){
            while(count > 1){
                q2.add(q1.poll());
                count--;
            }
            return q1.poll();
        } else {
            while(count > 1){
                q1.add(q2.poll());
                count--;
            }
            return q2.poll();
        }
    }

    public int top() {
        int sol = pop();
        push(sol);
        return sol;
    }

    public boolean empty() {
        return q1.isEmpty() && q2.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */