class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deq = new LinkedList<>(); // holds index
        int l = 0;
        int res[] = new int[nums.length - k + 1];
        for (int r = 0; r < nums.length; r++) {
            while (!deq.isEmpty() && nums[deq.getLast()] < nums[r]) {
                deq.removeLast(); // rm
            }
            deq.addLast(r); // 6-6
            if (l > deq.getFirst()) { // 2>4F f f
                deq.removeFirst();
            }
            if ((r - l + 1) >= k) { // 3t 4-2+1
                res[l] = nums[deq.getFirst()]; // 2,2,4,4,6
                l++; // 1,2,3,4
            }
        }
        return res;
    }
}
