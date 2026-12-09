class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        if(position.length == 1){
            return 1;
        }
        double[][] cars = new double[position.length][2];
        for(int i = 0; i < position.length; i++){
            cars[i][0] = position[i];
            cars[i][1] = (double)(target - position[i]) / speed[i];
        }
        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));
        Deque<Double> fleets = new ArrayDeque<>();
        for (int i = 0; i < cars.length; i++) {
            if(!fleets.isEmpty() && cars[i][1] <= fleets.peek()){
                continue;
            }
            fleets.push(cars[i][1]);
        }
        return fleets.size();
    }
}

/*
1 4 7 10
4 6 8 10

/4 /6 /8 /10
1 3 /5 /7 /9 /10
0 1 2 3 4 5 6 /7 /8 /9 /10
/7 /8 /9 /10


10 10 10 10
8 9 9 9
6 7 8 8
4 5 7 7

*/