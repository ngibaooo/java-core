package Leetcode.BTCollectionFramework.List.BT283;

//Input: nums = [0,1,0,3,12]
//Output: [1,3,12,0,0,1,4]
class Solution {
//    CÁCH 1: Chưa tối ưu - 44ms
//    public static void moveZeroes(int[] nums) {
//        int temp;
//        for (int i = 0; i <= nums.length-1; i++) {
//            for(int j = i+1; j<nums.length;j++){
//                if (nums[i] == 0 && nums[j] != 0){
//                    temp = nums[i];
//                    nums[i] = nums[j];
//                    nums[j] = temp;
//                }
//            }
//        }
//    }

//Input: nums = [1,1,0,3,12]
//Input: nums = [0,1,0,3,12]
//Output: [1,3,12,0,0]
//    CÁCH 2: Tối ưu hơn, tự giải - 3ms
    public static void moveZeroes(int[] nums) {
        int j = 0;
        int temp;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != 0 && nums[j] == 0){
                temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
            if (nums[j] == 0) continue;
            j++;
        }
    }
//    CÁCH 2: AI đưa ra - 3ms
//    public static void moveZeroes(int[] nums) {
//        int j = 0;
//        int temp;
//        for (int i = 0; i < nums.length; i++) {
//            if (nums[i] != 0) {
//                if (i != j) {
//                    temp = nums[i];
//                    nums[i] = nums[j];
//                    nums[j] = temp;
//                }
//                j++;
//            }
//        }
//    }
}
