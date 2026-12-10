package leetcode.easy;

public class RangeSumQueryImmutable {

    public static void main(String[] args) {

        int[] nums = {-2, 0, 3, -5, 2, -1};

        NumArray numArray = new NumArray(nums);

        System.out.println(numArray.sumRange(0, 2)); // 1
        System.out.println(numArray.sumRange(2, 5)); // -1
        System.out.println(numArray.sumRange(0, 5)); // -3
    }

    private static class NumArray {

        // Поле для префиксных сумм
        private int[] prefix;

        public NumArray(int[] nums) {
            prefix = new int[nums.length + 1];

            for (int i = 0; i < prefix.length - 1; i++) {
                prefix[i + 1] = nums[i] + prefix[i];
            }
        }

        public int sumRange(int left, int right) {
            return prefix[right + 1] - prefix[left];
        }
    }
}
