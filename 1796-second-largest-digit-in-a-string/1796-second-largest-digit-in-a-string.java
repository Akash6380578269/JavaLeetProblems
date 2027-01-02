class Solution {
    public int secondHighest(String s) {
        int Max1 = Integer.MIN_VALUE;

        int Max2 = Integer.MIN_VALUE;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                Max1 = Math.max(Max1, c - '0');
            }
        }

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                if (c-'0' != Max1 && Max2 < c - '0') {
                    Max2 = c - '0';
                }
            }
        }
        if (Max2 == Integer.MIN_VALUE)
            return -1;

        return Max2;
    }
}