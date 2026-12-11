class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] stats = new int[position.length][2];
        for (int i = 0; i < position.length; i++) {
            stats[i][0] = position[i];
            stats[i][1] = speed[i];
        }
        Arrays.sort(stats, (a, b) -> Integer.compare(b[0], a[0]));

        Deque<Double> stack = new ArrayDeque<>();
        for (int[] stat : stats) {
            double time = (double) (target - stat[0]) / stat[1];
            if (!stack.isEmpty() && stack.peek() >= time) {
                continue;
            } else {
                stack.push(time);
            }
        }
        return stack.size();
    }
}
