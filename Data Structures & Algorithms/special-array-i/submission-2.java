class Solution {
    public boolean isArraySpecial(int[] nums) {
        // if(nums.length < 2) return true;
        // int prev = nums[0];
        // for (int i=1; i<nums.length; i++){
        //     int curr = nums[i];
        //     // odd + even always odd
        //     if ((prev + curr) % 2 == 0) return false;
        //     prev = curr;
        // }

        // return true;

        // above works too, this is bitwise
        for (int i = 1; i < nums.length; i++) {
            if ((nums[i - 1] & 1) == (nums[i] & 1)) {
                return false;
            }
        }
        return true;
    }
}