class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int cache =0;

        if (digits[n-1] < 9) {
            digits[n-1] = digits[n-1] +1;
        }
        else if (digits[n-1] == 9) {
            for(int i = n-1; i >= 0; i--) {
                if(digits[i] == 9) {
                    digits[i] = 0;
                    cache = 1;
                } else {
                    digits[i] = digits[i]+1;
                    cache =0;
                    break;
                }
            }
            if(cache == 1) {
                int[] result = new int[digits.length+1];
                result[0] = 1;
                return result;
            }
        }

        return digits;
    }
}
