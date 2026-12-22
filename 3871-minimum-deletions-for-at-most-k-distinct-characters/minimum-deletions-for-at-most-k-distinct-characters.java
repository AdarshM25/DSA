import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;
        int ans = 0;

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            if (freq[ch - 'a'] == 0) {
                distinct++;
            }
            freq[ch - 'a']++;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        // Remove least frequent characters first
        for (int f : freq) {
            if (distinct <= k) {
                break;
            }

            if (f > 0) {
                ans += f;
                distinct--;
            }
        }

        return ans;
    }
}