package Leetcode.BTCollectionFramework.List.BT1431;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int [] candies = {12,1,12};
        System.out.println("Input an extra candies: ");
        Scanner sc = new Scanner(System.in);
        int exCandies =  sc.nextInt();
        List<Boolean> results = Solution.kidsWithCandies(candies, exCandies);
        System.out.println(results);
    }
}
