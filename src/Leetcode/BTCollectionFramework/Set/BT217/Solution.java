package Leetcode.BTCollectionFramework.Set.BT217;

import java.util.HashSet;

//Input: nums = [1,2,3,1]
//Output: true
class Solution {
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i : nums) {
            if (!set.add(i)) {
                return true;
            }
        }
        return false;
    }
}