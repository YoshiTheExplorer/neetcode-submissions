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
        if (pairs.size() <= 1) {
            return pairs;
        }
        return divideHelper(pairs, 0, pairs.size() - 1);
    }

    private List<Pair> divideHelper(List<Pair> pairs, int l, int r) {
        if (l == r) {
            return new ArrayList<>(pairs.subList(l, r + 1));
        }
        int m = (r - l) / 2 + l;
        List<Pair> left = divideHelper(pairs, l, m);
        List<Pair> right = divideHelper(pairs, m + 1, r);
        return conquerHelper(left, right);
    }

    private List<Pair> conquerHelper(List<Pair> l1, List<Pair> l2) {
        List<Pair> sol = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < l1.size() && j < l2.size()) {
            if (l1.get(i).key <= l2.get(j).key) {
                sol.add(l1.get(i));
                i++;
            } else {
                sol.add(l2.get(j));
                j++;
            }
        }
        while (i < l1.size()) {
            sol.add(l1.get(i));
            i++;
        }

        while (j < l2.size()) {
            sol.add(l2.get(j));
            j++;
        }

        return sol;
    }
}
