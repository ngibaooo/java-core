// Bài 1480 - Leetcode
package BTCollectionFramework.List.BT1480;

import BTCollectionFramework.List.BT1480.Solution;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        int[] sums = Solution.runningSum(nums);
        for (int i : sums){
            System.out.println(i);
        }

    }
}
