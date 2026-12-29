class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();

        for(int i = temperatures.length-1; i>=0; i--) {
            if(stack.isEmpty()) {
                result[i] =0;
            } else {
                int temp = stack.peek();
                if(temperatures[temp] > temperatures[i]) {
                    result[i] = temp-i;
                } else {
                    while(!stack.isEmpty() && temperatures[stack.peek()] <= temperatures[i]) {
                        stack.pop();
                    }
                    if(stack.isEmpty()) {
                        result[i] = 0;
                    } else {
                        temp = stack.peek();
                        result[i] = temp-i;
                    }
                }
            }

            stack.push(i);
        }

        return result;
    }
}
