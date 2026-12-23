package Leetcode.BTCollectionFramework.List.BT26;

//Input: nums = [0,1,1,1,1,2,2,3,3,4]
//Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
//CÁCH 1:
//class Solution {
//    public static int removeDuplicates(int[] nums) {
//        int k=1;
//            for (int i=1; i<nums.length; i++){
//                if (nums[i] != nums[k-1]){
//                    nums[k] = nums[i];
//                    k++;
//                }
//            }
//        return k;
//    }
//}

//Input: nums = [0,1,1,1,1,2,2,3,3,4]
//Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
//CÁCH 2:
//class Solution {
//    public static int removeDuplicates(int[] nums) {
//        int k = 1;
//        int lastNum = nums[0];
//        for (int i: nums) {
//            if (i != lastNum){
//
//            }
//        }
//        return k;
//    }
//}

//TỰ LÀM LẠI:

//Input: nums = [0,0,1,1,1,2,2,3,3,4]
//Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
class Solution {
    public static int removeDuplicates(int[] nums) {
        int k = 1;
        for (int i=1; i<nums.length; i++){
            if (nums[i] != nums[k-1]){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}
