package com.eduardosystems.ae4.entity;
/**
 * BinaryTree4: Static binary tree for INORDER traversal.
 * BinaryTree4: Árbol binario estático para recorrido INORDER.
 */
public class BinaryTree4 {

    /**
     * Tree node structure.
     * Estructura del nodo del árbol.
     */
    public static class TreeNode {
        public String value;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(String value) {
            this.value = value;
        }
    }

    // Root of the tree / Raíz del árbol
    private TreeNode root;

    /**
     * Constructor: builds the static tree.
     * Constructor: construye el árbol estático.
     */
    public BinaryTree4() {
        buildTree();
    }

    /**
     * Builds the static binary tree:
     * Q root, L/X children, J/N under L and V/Z under X.
     */
    private void buildTree() {
        TreeNode q = new TreeNode("Q");
        TreeNode l = new TreeNode("L");
        TreeNode x = new TreeNode("X");
        TreeNode j = new TreeNode("J");
        TreeNode n = new TreeNode("N");
        TreeNode v = new TreeNode("V");
        TreeNode z = new TreeNode("Z");

        q.left = l;
        q.right = x;

        l.left = j;
        l.right = n;

        x.left = v;
        x.right = z;

        root = q;
    }

    /**
     * Returns INORDER traversal as string.
     * Devuelve el recorrido INORDER como cadena.
     */
    public String getInorder() {
        StringBuilder sb = new StringBuilder();
        inorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * Recursive INORDER traversal.
     * Recorrido INORDER recursivo.
     */
    private void inorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        inorder(node.left, sb);
        sb.append(node.value).append(" ");
        inorder(node.right, sb);
    }
}
