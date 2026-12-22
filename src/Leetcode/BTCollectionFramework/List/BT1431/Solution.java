package Leetcode.BTCollectionFramework.List.BT1431;

import java.util.ArrayList;
import java.util.List;

//candies = [2,3,5,1,3], extraCandies = 3
//  [true,true,true,false,true]
class Solution {
    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> results = new ArrayList<>();
        int max = 0;
        for (int i:  candies) {
            if (i>max) max = i;
        }
        for (int i:  candies) {
            int sum = i + extraCandies;
//            if (sum >= max){
//                results.add(true);
//            }
//            else {
//                results.add(false);
//            }
            results.add(sum >= max);
        }
        return results;
    }
}