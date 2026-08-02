import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> ans = new ArrayList<>();

        if (s.length() < p.length()) {
            return ans;
        }

        int[] pCount = new int[26];

        // Count frequency of p
        for (int i = 0; i < p.length(); i++) {
            pCount[p.charAt(i) - 'a']++;
        }

        // Check every window
        for (int i = 0; i <= s.length() - p.length(); i++) {

            int[] sCount = new int[26];

            // Count frequency of current window
            for (int j = 0; j < p.length(); j++) {
                sCount[s.charAt(i + j) - 'a']++;
            }

            if (Arrays.equals(pCount, sCount)) {
                ans.add(i);
            }
        }

        return ans;
    }
}