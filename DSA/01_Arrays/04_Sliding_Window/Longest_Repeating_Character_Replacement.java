// https://leetcode.com/problems/longest-repeating-character-replacement/description/

import java.util.*;

class Solution {
    public int characterReplacement(String s, int k) {
        
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int ans = 0;
        int maxFreq = 0;

        for (int right = 0; right < s.length(); right++) {
            
            map.put(s.charAt(right), map.getOrDefault(s.charAt(right),0)+1);
            maxFreq = Math.max(maxFreq, map.get(s.charAt(right)));

            while ((right-left+1) - maxFreq > k) {
                int freq = map.get(s.charAt(left));

                if(freq == 1) {
                    map.remove(s.charAt(left));
                }
                else {
                    map.put(s.charAt(left), freq-1);
                }
                left++;
            }

            ans = Math.max(ans, right-left+1);
        }
        return ans;
    }
}