package Leetcode.BTCollectionFramework.List.BT1672;

//[[1,5],[7,3],[3,5]]
//1,5
//7,3
//3,5
class Solution {
    public static int maximumWealth(int[][] accounts) {
        int richest = 0;
//        int sum = 0;

        for (int i = 0; i < accounts.length; i++ ) {
            int sum = 0;
            for (int j = 0; j < accounts[i].length; j++) {
                sum +=  accounts[i][j];
//                6
            }
            if (sum>richest) richest = sum;
        }

        return richest;
    }
}