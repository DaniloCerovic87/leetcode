
package days.day35;

/**
 * LeetCode 112 - Path Sum
 * Difficulty: Easy
 * <p>
 * Given the root of a binary tree and an integer
 * targetSum, return true if the tree has a
 * root-to-leaf path such that adding up all the
 * values along the path equals targetSum.
 * <p>
 * Otherwise, return false.
 * <p>
 * A leaf is a node with no children.
 * <p>
 * Example 1:
 * <p>
 * 5
 * / \
 * 4   8
 * /   / \
 * 11  13  4
 * /  \      \
 * 7    2      1
 * <p>
 * Input: targetSum = 22
 * Output: true
 * <p>
 * Explanation:
 * 5 -> 4 -> 11 -> 2
 * 5 + 4 + 11 + 2 = 22
 * <p>
 * Example 2:
 * <p>
 * 1
 * / \
 * 2   3
 * <p>
 * Input: targetSum = 5
 * Output: false
 * <p>
 * Explanation:
 * The only root-to-leaf paths are:
 * 1 -> 2 (sum = 3)
 * 1 -> 3 (sum = 4)
 * <p>
 * Example 3:
 * <p>
 * Input: root = [], targetSum = 0
 * Output: false
 * <p>
 * Explanation:
 * An empty tree has no root-to-leaf paths.
 * <p>
 * Constraints:
 * - The number of nodes is in the range [0, 5000].
 * - -1000 <= Node.val <= 1000
 * - -1000 <= targetSum <= 1000
 */
public class PathSum {

    public static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static boolean hasPathSum(TreeNode root, int targetSum) {
        return dfsPreorder(root, 0, targetSum);
    }

    public static boolean dfsPreorder(TreeNode treeNode, int currentSum, int targetSum) {
        if (treeNode == null) {
            return false;
        }

        currentSum = currentSum + treeNode.val;

        if (currentSum == targetSum && treeNode.left == null && treeNode.right == null) {
            return true;
        }

        return dfsPreorder(treeNode.left, currentSum, targetSum) || dfsPreorder(treeNode.right, currentSum, targetSum);
    }

    public static void main(String[] args) {

        // Test 1: Empty tree with target zero
        test(null, 0, false);

        // Test 2: Empty tree with non-zero target
        test(null, 10, false);

        // Test 3: Single node - matching target
        test(new TreeNode(5), 5, true);

        // Test 4: Single node - non-matching target
        test(new TreeNode(5), 10, false);

        // Test 5: LeetCode example
        test(
                new TreeNode(5,
                        new TreeNode(4,
                                new TreeNode(11,
                                        new TreeNode(7),
                                        new TreeNode(2)),
                                null),
                        new TreeNode(8,
                                new TreeNode(13),
                                new TreeNode(4,
                                        null,
                                        new TreeNode(1)))),
                22,
                true
        );

        // Test 6: No valid path
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                5,
                false
        );

        // Test 7: Matching path in the left subtree
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                3,
                true
        );

        // Test 8: Matching path in the right subtree
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                4,
                true
        );

        // Test 9: Target reached at a non-leaf node
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3),
                                null),
                        null),
                3,
                false
        );

        // Test 10: Negative values
        test(
                new TreeNode(-2,
                        null,
                        new TreeNode(-3)),
                -5,
                true
        );

        // Test 11: Positive and negative values
        test(
                new TreeNode(10,
                        new TreeNode(-5,
                                new TreeNode(-3),
                                null),
                        new TreeNode(8)),
                2,
                true
        );

        // Test 12: Zero target with non-zero values
        test(
                new TreeNode(1,
                        new TreeNode(-1),
                        new TreeNode(2)),
                0,
                true
        );

        // Test 13: Tree containing only zeros
        test(
                new TreeNode(0,
                        new TreeNode(0),
                        new TreeNode(0)),
                0,
                true
        );

        // Test 14: Boundary values
        test(
                new TreeNode(1000,
                        new TreeNode(-1000),
                        new TreeNode(1000)),
                0,
                true
        );

        // Test 15: Large complete binary tree
        int size = 5000;
        TreeNode[] nodes = new TreeNode[size];

        for (int i = 0; i < size; i++) {
            nodes[i] = new TreeNode(1);
        }

        for (int i = 0; i < size; i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < size) {
                nodes[i].left = nodes[left];
            }

            if (right < size) {
                nodes[i].right = nodes[right];
            }
        }

        test(nodes[0], 13, true);

        System.out.println("All 15 tests passed!");
    }

    private static void test(
            TreeNode root,
            int targetSum,
            boolean expected
    ) {
        boolean actual = hasPathSum(root, targetSum);

        if (actual != expected) {
            throw new AssertionError(
                    "Test failed!"
                            + "\nTarget sum: " + targetSum
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
