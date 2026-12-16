package days.day39;

public class LowestCommonAncestorOfBinaryTree {

    /*
     * LeetCode 236 - Lowest Common Ancestor of a Binary Tree
     * Difficulty: Medium
     *
     * Given a binary tree, find the lowest common ancestor
     * (LCA) of two given nodes p and q.
     *
     * The lowest common ancestor is the lowest node in
     * the tree that has both p and q as descendants.
     * A node can be a descendant of itself.
     *
     * Example:
     *
     *           3
     *         /   \
     *        5     1
     *       / \   / \
     *      6   2 0   8
     *         / \
     *        7   4
     *
     * Input: p = 5, q = 1
     * Output: 3
     *
     * Input: p = 5, q = 4
     * Output: 5
     *
     * Constraints:
     * - The number of nodes is in the range [2, 100000].
     * - -10^9 <= Node.val <= 10^9
     * - All node values are unique.
     * - p != q
     * - Both p and q exist in the tree.
     *
     * Return the actual TreeNode reference.
     */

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

    public static TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q) {

        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        return left != null ? left : right;
    }

    public static void main(String[] args) {

        TreeNode n6 = new TreeNode(6);
        TreeNode n7 = new TreeNode(7);
        TreeNode n4 = new TreeNode(4);
        TreeNode n0 = new TreeNode(0);
        TreeNode n8 = new TreeNode(8);

        TreeNode n2 = new TreeNode(2, n7, n4);
        TreeNode n5 = new TreeNode(5, n6, n2);
        TreeNode n1 = new TreeNode(1, n0, n8);
        TreeNode n3 = new TreeNode(3, n5, n1);

        // Test 1: Nodes in different subtrees
        test(n3, n5, n1, n3);

        // Test 2: One node is an ancestor of the other
        test(n3, n5, n4, n5);

        // Test 3: Sibling leaves
        test(n3, n7, n4, n2);

        // Test 4: Nodes in the same left subtree
        test(n3, n6, n7, n5);

        // Test 5: Nodes in the same right subtree
        test(n3, n0, n8, n1);

        // Test 6: Root is one of the target nodes
        test(n3, n3, n7, n3);

        // Test 7: Reversed order of target nodes
        test(n3, n4, n5, n5);

        // Test 8: Deep nodes in different subtrees
        test(n3, n7, n8, n3);

        // Test 9: Tree with only two nodes
        TreeNode child = new TreeNode(2);
        TreeNode root = new TreeNode(1, child, null);

        test(root, root, child, root);

        // Test 10: Left-skewed tree
        TreeNode l4 = new TreeNode(4);
        TreeNode l3 = new TreeNode(3, l4, null);
        TreeNode l2 = new TreeNode(2, l3, null);
        TreeNode l1 = new TreeNode(1, l2, null);

        test(l1, l2, l4, l2);

        // Test 11: Right-skewed tree
        TreeNode r4 = new TreeNode(4);
        TreeNode r3 = new TreeNode(3, null, r4);
        TreeNode r2 = new TreeNode(2, null, r3);
        TreeNode r1 = new TreeNode(1, null, r2);

        test(r1, r3, r4, r3);

        // Test 12: Negative node values
        TreeNode neg4 = new TreeNode(-4);
        TreeNode neg5 = new TreeNode(-5);
        TreeNode neg2 = new TreeNode(-2, neg4, neg5);
        TreeNode neg3 = new TreeNode(-3);
        TreeNode neg1 = new TreeNode(-1, neg2, neg3);

        test(neg1, neg4, neg5, neg2);

        // Test 13: Non-BST with arbitrary values
        TreeNode a = new TreeNode(100);
        TreeNode b = new TreeNode(-50);
        TreeNode c = new TreeNode(20, a, b);
        TreeNode d = new TreeNode(5);
        TreeNode e = new TreeNode(10, c, d);

        test(e, a, b, c);

        // Test 14: Boundary values
        TreeNode min = new TreeNode(-1_000_000_000);
        TreeNode max = new TreeNode(1_000_000_000);
        TreeNode zero = new TreeNode(0, min, max);

        test(zero, min, max, zero);

        // Test 15: Large complete binary tree
        int n = 100_000;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(i);
        }

        for (int i = 0; i < n; i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n) {
                nodes[i].left = nodes[left];
            }

            if (right < n) {
                nodes[i].right = nodes[right];
            }
        }

        test(nodes[0], nodes[99_997], nodes[99_998],
                nodes[49_998]);

        System.out.println("All 15 tests passed.");
    }

    private static void test(
            TreeNode root,
            TreeNode p,
            TreeNode q,
            TreeNode expected) {

        TreeNode actual = lowestCommonAncestor(root, p, q);

        if (actual != expected) {
            throw new AssertionError(
                    "Test failed for p = " + p.val +
                    ", q = " + q.val +
                    "\nExpected: " + expected.val +
                    "\nActual: " +
                    (actual == null ? "null" : actual.val)
            );
        }

        System.out.println("Test passed.");
    }
}