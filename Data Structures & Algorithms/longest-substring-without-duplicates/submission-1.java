class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> charMap = new HashMap<>();
        int maxLength = 0;
        for(int i =0, j=0 ; j <s.length(); j++) {
            if(charMap.containsKey(s.charAt(j))) {
                i = Math.max(charMap.get(s.charAt(j)) +1, i);
            }
            maxLength = Math.max(maxLength, j-i+1);
            charMap.put(s.charAt(j), j);
        }
        return maxLength;
    }
}
