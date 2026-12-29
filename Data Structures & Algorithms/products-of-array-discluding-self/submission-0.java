class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];

        // prefix
        result[0] = 1;

        //iteration: left -> right
        for(int i=1; i<nums.length; i++) {
            result[i] = nums[i-1] * result[i-1];
        }

        //suffix
        int suffix = 1;

        // iteration : right -> left
        for(int i = result.length -1; i>=0; i--) {
            result[i] = result[i] * suffix;
            suffix = suffix * nums[i];
        }

        return result;
    }
}  
