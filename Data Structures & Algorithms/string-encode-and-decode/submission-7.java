class Solution {
    private String comma = "bItCh";

    public String encode(List<String> strs) {
        String send = "";
        for (String a : strs) {
            send += (a + comma);
        }
        return send;
    }

    public List<String> decode(String str) {
        List<String> sol = new ArrayList<>();
        char[] c = str.toCharArray();
        char[] bitch = comma.toCharArray();
        int i = 0;
        int j = 0;
        int index = 0;
        while (j < c.length) {
            if (bitch[index] == c[j]) {
                if (index == 4) {
                    sol.add(new String(c, i, (j - 4) - i));
                    j = j + 1;
                    i = j;
                    index = 0;
                } else {
                    index++;
                    j++;
                }
            } else {
                j = j - index + 1;
                index = 0;
            }
        }
        return sol;
    }
}
