//Input: nums = [0,2,1,5,3,4]
//Output: [0,1,2,4,5,3]
package Leetcode.BTCollectionFramework.List.BT1920;

class Solution {
    public static int[] buildArray(int[] nums) {
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = nums[nums[i]];
        }
        return result;
    }
}