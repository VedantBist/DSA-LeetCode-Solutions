// https://leetcode.com/problems/fruit-into-baskets/description/

import java.util.*;

class Solution {
    public int totalFruit(int[] fruits) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int ans = 0;

        for (int right = 0; right < fruits.length; right++) {

            //Add the incoming element
            map.put(fruits[right], map.getOrDefault(fruits[right],0)+1);

            // Check the window size, it should not be gretaer than 2
            while (map.size() > 2) {
                int freq = map.get(fruits[left]);

                if (freq == 1) {
                    map.remove(fruits[left]);
                }
                else {
                    map.put(fruits[left], freq-1);
                }

                left++;
            }

            ans = Math.max(ans, right-left+1);
        }
        return ans;
    }
}