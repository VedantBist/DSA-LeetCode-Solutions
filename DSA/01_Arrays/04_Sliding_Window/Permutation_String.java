// https://leetcode.com/problems/permutation-in-string/description/

import java.util.*;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for (int i=0;i<s1.length(); i++) {
            map1.put(s1.charAt(i), map1.getOrDefault(s1.charAt(i),0)+1);
        }

        int left = 0;
        for (int right = 0; right < s2.length(); right++) {
            map2.put(s2.charAt(right), map2.getOrDefault(s2.charAt(right),0)+1);

            if (right-left+1 == s1.length()) {
                if(map1.equals(map2)){
                    return true;
                }

                int freq = map2.get(s2.charAt(left));

                if (freq == 1) {
                    map2.remove(s2.charAt(left));
                }
                else{
                    map2.put(s2.charAt(left), freq - 1);
                }
                left++;
            }
        }
        return false;
    }
}