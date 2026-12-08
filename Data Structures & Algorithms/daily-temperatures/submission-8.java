class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[temperatures.length];

        for (int i = temperatures.length - 1; i >= 0; i--) {
            if (stack.peek() == null) {
                stack.push(i);
                result[i] = 0;
                continue;
            }

            if (temperatures[i] >= temperatures[stack.peek()]) {
                while (!stack.isEmpty() && temperatures[i] >= temperatures[stack.peek()]) {
                    stack.pop();
                }

                if (!stack.isEmpty()) {
                    result[i] = stack.peek() - i;
                }
                stack.push(i);
            } else {
                result[i] = stack.peek() - i;
                stack.push(i);
            }
        }

        return result;
    }
}