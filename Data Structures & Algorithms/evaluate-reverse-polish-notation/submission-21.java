class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for(String a : tokens){
            if(a.equals("+")){
                stack.push(stack.pop() + stack.pop());
            } else if (a.equals("-")){
                int x = stack.pop();
                int y = stack.pop();
                stack.push(y - x);
            } else if (a.equals("*")){
                stack.push(stack.pop() * stack.pop());
            } else if (a.equals("/")){
                int x = stack.pop();
                int y = stack.pop();
                stack.push(y / x);
            } else {
                stack.push(Integer.parseInt(a));
            }
        }
        return stack.pop();
    }
}
