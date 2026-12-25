class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = 0;
        for (int pile : piles) {
            r = Math.max(r, pile);
        }

        int res = r;
        while (l <= r) {
            int k = l + (r - l) / 2;

            long hours = 0;
            for (int pile : piles) {
                hours += (pile + k - 1) / k; // ceil(pile / k)
            }

            if (hours <= h) {
                res = k;
                r = k - 1;
            } else {
                l = k + 1;
            }
        }
        return res;
    }
}