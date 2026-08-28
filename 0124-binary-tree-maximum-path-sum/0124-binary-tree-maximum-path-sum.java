class Solution {
    private int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxGain(root);
        return maxSum;
    }

    private int maxGain(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // Compute max path sum from left and right subtrees (ignore negative gains)
        int leftGain = Math.max(0, maxGain(node.left));
        int rightGain = Math.max(0, maxGain(node.right));

        // Price of the new path using current node as the highest point (split path)
        int currentPathSum = node.val + leftGain + rightGain;

        // Update global maximum path sum
        maxSum = Math.max(maxSum, currentPathSum);

        // Return maximum single path to extend up to parent
        return node.val + Math.max(leftGain, rightGain);
    }
}