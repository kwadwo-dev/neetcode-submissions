class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;

        while (l < r) {
            int m = l + (r - l) / 2;
            if (nums[m] > nums[r]) {
                l = m + 1;   // minimum is in the right half
            } else {
                r = m;       // minimum is at m or in the left half
            }
        }
        return nums[l];
    }
}