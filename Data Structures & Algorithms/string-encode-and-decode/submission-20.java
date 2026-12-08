class Solution {
    private String comma = "bItCh";

    public String encode(List<String> strs) {
        if (strs.isEmpty())
            return "EMPTY";

        String send = "";
        for (String a : strs) {
            send += (a + comma);
        }
        return send.substring(0, send.length() - comma.length());
    }

    public List<String> decode(String str) {
        List<String> sol = new ArrayList<>();

        if (str.equals("EMPTY"))
            return sol;

        String[] a = str.split(comma, -1);
        for (String b : a) {
            sol.add(b);
        }
        return sol;
    }
}