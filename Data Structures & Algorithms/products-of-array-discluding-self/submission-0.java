class Solution {
    public int[] productExceptSelf(int[] nums) {
        int total = 1;
        int numOfZero = 0;
        for(int i : nums){
            if(i == 0){
                numOfZero++;
            } else {
                total = total * i;
            }
        }
        if(numOfZero > 1){
            return new int[nums.length];
        }
        for(int i = 0; i < nums.length; i++){
            if(numOfZero > 0){
                if(nums[i] == 0){
                    nums[i] = total;
                } else {
                    nums[i] = 0;
                }
            } else {
                nums[i] = total/nums[i];
            }
        }
        return nums;
    }
}  
