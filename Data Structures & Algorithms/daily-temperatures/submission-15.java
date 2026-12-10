class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        if(temperatures.length < 1){
            return new int[1];
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int[] sol = new int[temperatures.length];

        for(int i = temperatures.length - 1; i >= 0; i--){
            while(stack.size() > 0 && temperatures[i] >= temperatures[stack.peek()]){
                stack.pop();
            }
            sol[i] = stack.isEmpty() ? 0 : stack.peek() - i;
            stack.push(i);
        }
        return sol;
    }
}
