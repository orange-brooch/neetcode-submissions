class Solution {
    public int characterReplacement(String s, int k) {
        int[] charr = new int[26];
        int maxlen = 0, maxfreq = 0, l = 0;
        for (int r = 0; r < s.length(); r++) {
            int cr = s.charAt(r) - 'A';
            charr[cr]++;
            // count.merge(c, 1, Integer::sum);
            maxfreq = Math.max(charr[cr], maxfreq);

            while ((r - l + 1) - maxfreq > k) {
                char cl = s.charAt(l);
                charr[cl - 'A']--;
                // count.merge(cl, -1, Integer::sum);
                l++;
            }
            maxlen = Math.max((r - l + 1), maxlen);
        }
        return maxlen;
    }
}
