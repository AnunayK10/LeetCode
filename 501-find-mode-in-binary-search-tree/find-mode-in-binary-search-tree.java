/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private int currentVal;
    private int currentCount = 0;
    private int maxCount = 0;
    private int modeCount = 0;
    private int[] modes;

    public int[] findMode(TreeNode root) {
        // Pass 1: Determine max frequency and how many modes share it
        inorderMorris(root, false);

        // Pass 2: Allocate exact result array and populate modes
        modes = new int[modeCount];
        modeCount = 0;
        currentCount = 0;
        inorderMorris(root, true);

        return modes;
    }

    private void handleValue(int val, boolean collect) {
        if (val != currentVal) {
            currentVal = val;
            currentCount = 0;
        }
        currentCount++;

        if (!collect) {
            if (currentCount > maxCount) {
                maxCount = currentCount;
                modeCount = 1;
            } else if (currentCount == maxCount) {
                modeCount++;
            }
        } else if (currentCount == maxCount) {
            modes[modeCount++] = currentVal;
        }
    }

    private void inorderMorris(TreeNode root, boolean collect) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left == null) {
                handleValue(curr.val, collect);
                curr = curr.right;
            } else {
                // Find inorder predecessor
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }

                if (pred.right == null) {
                    // Create temporary thread to return to curr
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    // Restore tree structure and process current node
                    pred.right = null;
                    handleValue(curr.val, collect);
                    curr = curr.right;
                }
            }
        }
    }
}