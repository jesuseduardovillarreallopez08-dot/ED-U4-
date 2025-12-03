package com.eduardosystems.ae5.entity;
/**
 * BinaryTree5: Static binary tree for POSTORDER traversal.
 * BinaryTree5: Árbol binario estático para recorrido POSTORDER.
 */
public class BinaryTree5 {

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
     * Constructor builds the static tree.
     * Constructor construye el árbol estático.
     */
    public BinaryTree5() {
        buildTree();
    }

    /**
     * Builds the example tree:
     * M root, G/R children, A/K under G and P/Y under R.
     */
    private void buildTree() {
        TreeNode m = new TreeNode("M");
        TreeNode g = new TreeNode("G");
        TreeNode r = new TreeNode("R");
        TreeNode a = new TreeNode("A");
        TreeNode k = new TreeNode("K");
        TreeNode p = new TreeNode("P");
        TreeNode y = new TreeNode("Y");

        m.left = g;
        m.right = r;

        g.left = a;
        g.right = k;

        r.left = p;
        r.right = y;

        root = m;
    }

    /**
     * Returns POSTORDER traversal as a string.
     * Devuelve el recorrido POSTORDER como cadena.
     */
    public String getPostorder() {
        StringBuilder sb = new StringBuilder();
        postorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * Recursive POSTORDER traversal: Left → Right → Root.
     * Recorrido recursivo POSTORDER: Izquierda → Derecha → Raíz.
     */
    private void postorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        postorder(node.left, sb);
        postorder(node.right, sb);
        sb.append(node.value).append(" ");
    }
}
