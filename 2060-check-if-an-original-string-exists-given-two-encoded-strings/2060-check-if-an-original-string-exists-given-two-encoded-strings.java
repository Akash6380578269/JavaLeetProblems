class Solution {
    private String a, b;
    private boolean[][][] seen;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        seen = new boolean[a.length() + 1][b.length() + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == a.length() && j == b.length())
            return diff == 0;
        if (seen[i][j][diff + 1000])
            return false;
        seen[i][j][diff + 1000] = true;
        int num = 0;
        for (int p = i; p < a.length() && Character.isDigit(a.charAt(p)); p++) {
            num = num * 10 + a.charAt(p) - '0';
            if (dfs(p + 1, j, diff + num))
                return true;
        }
        num = 0;
        for (int p = j; p < b.length() && Character.isDigit(b.charAt(p)); p++) {
            num = num * 10 + b.charAt(p) - '0';
            if (dfs(i, p + 1, diff - num))
                return true;
        }
        if (diff > 0 && j < b.length() && Character.isLetter(b.charAt(j)))
            return dfs(i, j + 1, diff - 1);
        if (diff < 0 && i < a.length() && Character.isLetter(a.charAt(i)))
            return dfs(i + 1, j, diff + 1);
        if (diff == 0 && i < a.length() && j < b.length() && Character.isLetter(a.charAt(i))
                && a.charAt(i) == b.charAt(j))
            return dfs(i + 1, j + 1, 0);
        return false;
    }
}