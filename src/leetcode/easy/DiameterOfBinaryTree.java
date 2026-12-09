package leetcode.easy;

public class DiameterOfBinaryTree {


    public static void main(String[] args) {
        //        1
        //       / \
        //      2   3
        //     / \
        //    4   5

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        int result = diameterOfBinaryTree(root);

        System.out.println("Диаметр дерева: " + result);
    }

    public static int diameterOfBinaryTree(TreeNode root) {
        int[] diameter = new int[1];

        height(root, diameter);

        return diameter[0];
    }

    public static int height(TreeNode node, int[] diameter) {
        if (node == null) return 0;

        int leftHeight = height(node.left, diameter);
        int rightHeight = height(node.right, diameter);

        diameter[0] = Math.max(diameter[0], leftHeight + rightHeight);

        return 1 + Math.max(leftHeight, rightHeight);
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
