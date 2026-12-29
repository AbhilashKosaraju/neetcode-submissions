class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> charMap = new HashMap<>();
            charMap.put('}','{');
            charMap.put(']','[');
            charMap.put(')','(');
        Stack<Character> charStack = new Stack<>();
        for(Character c : s.toCharArray()) {
            if(charStack.isEmpty() || !charMap.keySet().contains(c))
                charStack.push(c);
            else {
                Character tempC = charStack.peek();
                if(tempC == charMap.get(c)) {
                    charStack.pop();
                } else {
                    return false;
                }
            }
        }

        return charStack.isEmpty();
    }
}
