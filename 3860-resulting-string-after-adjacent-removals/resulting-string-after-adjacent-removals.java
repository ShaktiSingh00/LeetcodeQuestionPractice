// class Solution {
//     public String resultingString(String s) {
//         int n = s.length();

//         Stack<Character> stack = new Stack<>();

//         for(int i=0;i<n;i++){
//             if (!stack.isEmpty() && (Math.abs(stack.peek() - s.charAt(i)) == 1 || Math.abs(stack.peek() - s.charAt(i)) == 25)) {
//                 stack.pop();
//             } else {
//                 stack.push(s.charAt(i));
//             }
//         }

//         StringBuilder sb = new StringBuilder();

//         for(char c : stack){
//             sb.append(c);
//         }
//         return sb.toString();
//     }
// }

class Solution {
    public String resultingString(String s) {
        int n = s.length();
        char[] stack = new char[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (top >= 0 && (Math.abs(stack[top] - c) == 1 || Math.abs(stack[top] - c) == 25)) {
                top--;
            } else {
                top++;
                stack[top] = c;
            }
        }

        return new String(stack, 0, top + 1);
    }
}