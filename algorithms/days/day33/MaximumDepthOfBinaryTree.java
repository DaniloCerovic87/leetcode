
package days.day33;

/**
 * LeetCode 104 - Maximum Depth of Binary Tree
 * Difficulty: Easy
 * <p>
 * Given the root of a binary tree, return its maximum depth.
 * <p>
 * A binary tree's maximum depth is the number of nodes
 * along the longest path from the root node down to
 * the farthest leaf node.
 * <p>
 * Example 1:
 * <p>
 * 3
 * / \
 * 9   20
 * /  \
 * 15   7
 * <p>
 * Input: root = [3,9,20,null,null,15,7]
 * Output: 3
 * <p>
 * Example 2:
 * <p>
 * 1
 * \
 * 2
 * <p>
 * Input: root = [1,null,2]
 * Output: 2
 * <p>
 * Example 3:
 * Input: root = []
 * Output: 0
 * <p>
 * Example 4:
 * Input: root = [1]
 * Output: 1
 * <p>
 * Constraints:
 * - The number of nodes is in the range [0, 10000].
 * - -100 <= Node.val <= 100
 */
public class MaximumDepthOfBinaryTree {

    public static int maxDepth(TreeNode root) {
        return dfsPostOrder(root);
    }

    private static int dfsPostOrder(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int left = dfsPostOrder(node.left);
        int right = dfsPostOrder(node.right);

        return 1 + Math.max(left, right);
    }


    public static void main(String[] args) {

        // Test 1: Empty tree
        test(null, 0);

        // Test 2: Single node
        test(new TreeNode(1), 1);

        // Test 3: Root with left child
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        null),
                2
        );

        // Test 4: Root with right child
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2)),
                2
        );

        // Test 5: LeetCode example
        test(
                new TreeNode(3,
                        new TreeNode(9),
                        new TreeNode(20,
                                new TreeNode(15),
                                new TreeNode(7))),
                3
        );

        // Test 6: Root with two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                2
        );

        // Test 7: Perfect binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                3
        );

        // Test 8: Left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4),
                                        null),
                                null),
                        null),
                4
        );

        // Test 9: Right-skewed tree
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2,
                                null,
                                new TreeNode(3,
                                        null,
                                        new TreeNode(4)))),
                4
        );

        // Test 10: Negative values
        test(
                new TreeNode(-1,
                        new TreeNode(-2,
                                new TreeNode(-4),
                                null),
                        new TreeNode(-3)),
                3
        );

        // Test 11: Duplicate values
        test(
                new TreeNode(5,
                        new TreeNode(5,
                                new TreeNode(5),
                                null),
                        new TreeNode(5)),
                3
        );

        // Test 12: Right subtree is deeper
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3,
                                new TreeNode(4),
                                new TreeNode(5,
                                        new TreeNode(6),
                                        null))),
                4
        );

        // Test 13: Left subtree is deeper
        test(
                new TreeNode(10,
                        new TreeNode(5,
                                new TreeNode(3,
                                        new TreeNode(1),
                                        null),
                                new TreeNode(7)),
                        new TreeNode(20,
                                null,
                                new TreeNode(30))),
                4
        );

        // Test 14: Zigzag tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                null,
                                new TreeNode(3,
                                        new TreeNode(4,
                                                null,
                                                new TreeNode(5)),
                                        null)),
                        null),
                5
        );

        // Test 15: Large complete binary tree
        int size = 10000;
        TreeNode[] nodes = new TreeNode[size];

        for (int i = 0; i < size; i++) {
            nodes[i] = new TreeNode(i % 201 - 100);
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

        test(nodes[0], 14);

        System.out.println("All 15 tests passed!");
    }

    private static void test(TreeNode root, int expected) {
        int actual = maxDepth(root);

        if (expected != actual) {
            throw new AssertionError(
                    "Test failed!"
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
