class Solution {

    public String replaceDigits(String s) {

        char ch[] = s.toCharArray();
        int n = s.length();

        for (int i=1; i<n; i += 2) {

            ch[i] = (char) (ch[i - 1] + (ch[i] - '0'));
        }

        StringBuilder sb = new StringBuilder();

        for (char c : ch) {

            sb.append(c);
        }

        return sb.toString();
    }
}