package leetcode.middle;

public class ValidateBinarySearchTree {

    public static void main(String[] args) {

    /*
             10
            /  \
           5    15
               /  \
              12   20
    */

        TreeNode root = new TreeNode(10,
                new TreeNode(5),
                new TreeNode(15,
                        new TreeNode(12),
                        new TreeNode(20)));

        System.out.println(isValidBST(root)); // true
    }

    public static boolean isValidBST(TreeNode root) {
        return isValidate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public static boolean isValidate(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        return isValidate(node.left, min, node.val) && isValidate(node.right, node.val, max);
    }

    private static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {}

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}
