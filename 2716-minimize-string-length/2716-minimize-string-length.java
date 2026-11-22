class Solution {
    public int minimizedStringLength(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (!st.contains(ch)) {
                st.push(ch);
            }
        }

        return st.size();
    }
}