class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        /*s1="ab"
        s2="lecabee"*/
        int[] s1c = new int[26];
        int[] s2c = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            s1c[s1.charAt(i) - 'a']++; // a,b
            s2c[s2.charAt(i) - 'a']++; // l,e
        }
        int l = 0;
        for (int r = s1.length(); r < s2.length(); r++) { //(le)2;ec3;ca4;ab5
            if (Arrays.equals(s1c, s2c)) { // F,F,T
                return true;
            }
            /*s1="ab"
s2="lecabee"*/
            s2c[s2.charAt(r) - 'a']++; //()cab
            if (r - l + 1 > s1.length()) { // 2-0+1>2T;3-1+1>2T;T
                s2c[s2.charAt(l) - 'a']--; // rm l,e,c
                l++; // 1,2,3
            }
        }
        return Arrays.equals(s1c, s2c);
    }
}
