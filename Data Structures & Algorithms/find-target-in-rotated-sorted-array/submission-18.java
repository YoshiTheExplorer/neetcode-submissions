class Solution {
    public int search(int[] nums, int target) {
        if (nums.length == 1) {
            return nums[0] == target ? 0 : -1;
        }

        int l = 0;
        int r = nums.length - 1;
        int m = (r - l) / 2 + l;

        while (l <= r) {
            if (nums[l] == target) {
                return l;
            } else if (nums[m] == target) {
                return m;
            } else if (nums[r] == target) {
                return r;
            }

            if(nums[m] < nums[r]){
                if(target > nums[m] && target < nums[r]){
                    l = m + 1;
                } else {
                    r = m - 1;
                }
            } else {
                if(target > nums[l] && target < nums[m]){
                    r = m - 1;
                } else {
                    l = m + 1;
                }
            }
            m = (r - l) / 2 + l;
        }
        return -1;
    }
}
//
//  3, 5, 2
//  5, 6, 2
//  6, 1, 2
//  1, 1, 2