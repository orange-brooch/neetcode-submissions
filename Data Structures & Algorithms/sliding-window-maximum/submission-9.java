class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // monotonic stack - store in decresing order
        Deque<Integer> deq = new LinkedList<>(); // index only

        int l = 0;
        int[] res = new int[nums.length - k + 1];
        for (int r = 0; r < nums.length; r++) { //[1,2,1,0,4,2,6]
            while (!deq.isEmpty() && nums[deq.getLast()] < nums[r]) { //1<2T 2<1F 2<0F 2<4T
                deq.removeLast();//rm 0 rm 3,2,1
            }
            deq.addLast(r);//4-4;

            if (l > deq.getFirst()) { //F F F F F
                deq.removeFirst();
            }

            if (r - l +1 >= k) { //F F T 3-1+1T 
                res[l] = nums[deq.getFirst()]; //2,2,
                l++;//1,2
            }
        }
        return res;
    }
}
