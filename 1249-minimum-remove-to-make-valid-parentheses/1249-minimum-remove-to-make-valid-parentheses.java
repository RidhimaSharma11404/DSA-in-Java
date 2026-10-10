
class Solution {
    public String minRemoveToMakeValid(String s) {
        int count = 0;
        StringBuilder ans = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                count++;
                ans.append(ch);
            } else if (ch == ')') {
                if (count > 0) {
                    count--;
                    ans.append(ch);
                }
            } else {
                ans.append(ch);
            }
        }

        for (int i = ans.length() - 1; i >= 0 && count > 0; i--) {
            if (ans.charAt(i) == '(') {
                ans.deleteCharAt(i);
                count--;
            }
        }

        return ans.toString();
    }
}
