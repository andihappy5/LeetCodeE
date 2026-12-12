public class L100 {

    /**
     *
     * Given the roots of two binary trees p and q, write a function to check if they are the same or not.

     Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.



     Example 1:


     Input: p = [1,2,3], q = [1,2,3]
     Output: true
     Example 2:


     Input: p = [1,2], q = [1,null,2]
     Output: false
     Example 3:


     Input: p = [1,2,1], q = [1,1,2]
     Output: false


     Constraints:

     The number of nodes in both trees is in the range [0, 100].
     -104 <= Node.val <= 104
     *
     */

    public static void main(String[] args) {
        TreeNode p = new TreeNode(1);
        p.left = new TreeNode(2);
        p.right = new TreeNode(3);

        TreeNode q = new TreeNode(1);
        q.left = new TreeNode(2);
        q.right = new TreeNode(3);

        System.out.println(isSameTree(p, q)); // Output: true
    }

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null) return true;
        if(p == null && q != null) return false;
        if(p != null && q == null) return false;
        if(p.val != q.val) return false;
        return isSameTree(p.left,q.left) && isSameTree(p.right,q.right);
    }
}
