import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastIndex = new int[26];
        Arrays.fill(lastIndex, -1);
        long totalAppeal = 0;
        long currentAppeal = 0;
        for (int i = 0; i < s.length(); i++) {
            int charIdx = s.charAt(i) - 'a';
            currentAppeal += (i - lastIndex[charIdx]);
            totalAppeal += currentAppeal;
            lastIndex[charIdx] = i;
        }
        return totalAppeal;
    }
}