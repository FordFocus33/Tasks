package leetcode.easy;

import java.util.Arrays;

public class FindPivotIndex {
    public static void main(String[] args) {
        int[] samara = {1,7,3,6,5,6};
        System.out.println(svitlana(samara));
    }

    public static int svitlana(int[] nums) {
        int leftSum = 0;

        int totalSum = 0;
        for (int a : nums) {
            totalSum += a;
        }

        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - nums[i] - leftSum;
            if (rightSum == leftSum) return i;

            leftSum += nums[i];
        }
        return -1;
    }
}
