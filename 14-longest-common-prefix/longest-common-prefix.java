class Solution {
    public String longestCommonPrefix(String[] strs) {
        String s1 = strs[0];
        int n = s1.length();
        int index = n;
        for (int i = 1; i < strs.length; i++) {
            int len = 0;
            String s2 = strs[i];
            for (int j = 0; j < s2.length(); j++) {
                if (j > n - 1 || s1.charAt(j) != s2.charAt(j)) {
                    break;
                }
                len++;
            }
            index = Math.min(index, len);
        }
        return s1.substring(0, index);
    }
}