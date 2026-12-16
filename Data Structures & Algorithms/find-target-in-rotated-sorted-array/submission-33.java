class Solution {
    public int search(int[] nums, int target) {
        if(nums.length == 1 && nums[0] == target) return 0;
        int l = 0;
        int r = nums.length - 1;
        int m;
        while (l < r && r < nums.length) {
            m = (r + l) / 2;
            if (nums[m] == target) {
                return m;
            } else if (nums[l] == target) {
                return l;
            } else if (nums[r] == target) {
                return r;
            }

            if (nums[l] < nums[m]) {
                if (target > nums[l] && target < nums[m]) {
                    r = m - 1;
                    // r = m;
                } else {
                    l = m + 1;
                    // l = m;
                }
            } else {
                if (target > nums[m] && target < nums[r]) {
                    l = m + 1;
                    // r = m;
                } else {
                    r = m - 1;
                    // l = m;
                }
            }
        }
        return -1;
    }
}
