class Solution {
    public String resultingString(String s) {
        int n = s.length();

        Stack<Character> stack = new Stack<>();

        for(int i=0;i<n;i++){
            if (!stack.isEmpty() && (Math.abs(stack.peek() - s.charAt(i)) == 1 || Math.abs(stack.peek() - s.charAt(i)) == 25)) {
                stack.pop();
            } else {
                stack.push(s.charAt(i));
            }
        }

        StringBuilder sb = new StringBuilder();

        for(char c : stack){
            sb.append(c);
        }
        return sb.toString();
    }
}