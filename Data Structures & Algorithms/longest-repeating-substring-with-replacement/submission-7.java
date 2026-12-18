class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> count = new HashMap<>();
        int maxlen = 0, maxfreq = 0, l = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            count.merge(c, 1, Integer::sum);
            maxfreq = Math.max(count.get(c), maxfreq);

            while ((r - l + 1) - maxfreq > k) {
                char cl = s.charAt(l);
                count.merge(cl, -1, Integer::sum);
                l++;
            }
            maxlen = Math.max((r - l + 1), maxlen);
        }
        return maxlen;
    }
}
