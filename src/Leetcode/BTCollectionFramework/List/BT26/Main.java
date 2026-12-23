package Leetcode.BTCollectionFramework.List.BT26;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] nums = {0,0,1,1,1,2,2,3,3,4};
        int k = Solution.removeDuplicates(nums);

        System.out.println("Nums array after removeDuplicates: " + Arrays.toString(nums));
        System.out.println("Duplicate elements quantity is: " + k);
    }
}
