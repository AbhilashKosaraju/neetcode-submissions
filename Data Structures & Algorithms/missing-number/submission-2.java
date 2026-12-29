class Solution {
    public int missingNumber(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for(int n : nums) {
            numSet.add(n);
        }

        for(int i=0; i<=nums.length; i++) {
            if(!numSet.contains(i)) {
                return i;
            }
        }

        return -1;
    }
}


