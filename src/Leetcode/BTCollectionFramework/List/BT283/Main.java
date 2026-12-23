package Leetcode.BTCollectionFramework.List.BT283;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 0, 1, 2, 0, 0};
        Solution.moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}
