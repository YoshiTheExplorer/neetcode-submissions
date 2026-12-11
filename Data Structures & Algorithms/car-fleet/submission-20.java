class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        double[] timeAt = new double[target]; 
        for (int i = 0; i < position.length; i++) {
            timeAt[position[i]] = (double) (target - position[i]) / speed[i];
        }

        int fleets = 0;
        double slowest = 0;
        
        for (int p = target - 1; p >= 0; p--) {
            if (timeAt[p] > slowest) {
                fleets++;
                slowest = timeAt[p];
            }
        }
        return fleets;
    }
}
