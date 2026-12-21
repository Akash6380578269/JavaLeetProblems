class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        //HashMap<String,Integer> map=new HashMap<>();
        int n = ransomNote.length();
        int ch[] = new int[26];
        for (char c : magazine.toCharArray()) {
            ch[c - 'a']++;
        }
        for (int i = 0; i < n; i++) {
            if (ch[ransomNote.charAt(i) - 'a'] == 0) {
                return false;
            }
            ch[ransomNote.charAt(i) - 'a']--;

        }
        return true;

    }

}