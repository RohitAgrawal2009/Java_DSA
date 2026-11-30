class Solution {
    public String removeStars(String s) {
        Stack<Character> st1 = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '*') {
                if (!st1.isEmpty())
                    st1.pop();
            } else {
                st1.push(ch);
            }

        }
        StringBuilder sb = new StringBuilder();
        while (!st1.isEmpty()) {
            sb.append(st1.pop());
        }
        return sb.reverse().toString();
    }
}