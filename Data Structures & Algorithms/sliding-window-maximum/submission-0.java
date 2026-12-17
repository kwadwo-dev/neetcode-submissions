class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] output = new int[n - k + 1];
        Deque<Integer> q = new ArrayDeque<>(); // indices, values decreasing

        for (int r = 0; r < n; r++) {
            // remove smaller values from the back
            while (!q.isEmpty() && nums[q.peekLast()] < nums[r]) {
                q.pollLast();
            }
            q.addLast(r);

            // remove the front if it has left the window
            if (q.peekFirst() <= r - k) {
                q.pollFirst();
            }

            // record the max once the window is full
            if (r >= k - 1) {
                output[r - k + 1] = nums[q.peekFirst()];
            }
        }
        return output;
    }
}