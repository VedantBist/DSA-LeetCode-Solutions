// https://leetcode.com/problems/longest-continuous-increasing-subsequence/

class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int current = 1;
        int best = 1;

        // Every single element is a valid subsequence of length 1
        for (int i = 0; i < nums.length-1;i++) {
            if (nums[i] < nums[i+1]) {
                current++;
                best = Math.max(best, current);
            }
            else {
                current = 1;
            }
        }
        return best;
    }
}
