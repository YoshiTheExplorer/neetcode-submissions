// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
        List<Pair> sol;
        sol = divide(pairs);
        return sol;
    }

    private List<Pair> divide(List<Pair> pairs){
        if(pairs.size() < 2){
            return pairs;
        }

        int m = pairs.size()/2;

        List<Pair> left = divide(pairs.subList(0, m));
        List<Pair> right = divide(pairs.subList(m, pairs.size()));
        return merge(left, right);
    }

    private List<Pair> merge(List<Pair> l, List<Pair> r){
        List<Pair> sol = new ArrayList<>();
        int i = 0;
        int j = 0;
        while(i < l.size() && j < r.size()){
            if(l.get(i).key <= r.get(j).key){
                sol.add(l.get(i));
                i++;
            } else {
                sol.add(r.get(j));
                j++;
            }
        }

        while(i < l.size()){
            sol.add(l.get(i));
            i++;
        }

        while(j < r.size()){
            sol.add(r.get(j));
            j++;
        }

        return sol;
    }
}
