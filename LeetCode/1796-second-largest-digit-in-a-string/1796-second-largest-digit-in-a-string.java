class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> h = new TreeSet<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= '1' && s.charAt(i) <= '9') {
                int num = s.charAt(i) - '0';
                h.add(num);
            }
        }
        if (h.size() >= 2) {
            h.pollLast();
            return h.last();
        }
        return -1;
    }
}