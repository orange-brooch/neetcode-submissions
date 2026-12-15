class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1, r = Arrays.stream(piles).max().orElse(0);//0,4
        while (l < r) {//t,t(1<4),t(2<4)
            int mid = l + (r - l) / 2;//2;2;3;
            if (timetaken(piles, mid) > h) {//2>9f;4>9F
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

    private int timetaken(int[] piles, int rate) {//,2;3
        int time = 0;
        for (int pile : piles) {//1 4 3 2
            time += (pile + rate - 1) / rate;//1,1,1,1
        }
        return time;//2,2,4
    }
}
