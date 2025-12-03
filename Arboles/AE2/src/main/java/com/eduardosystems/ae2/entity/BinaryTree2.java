package com.eduardosystems.ae2.entity;
/**
 * BinaryTree2: Static binary tree for PREORDER traversal.
 * BinaryTree2: Árbol binario estático para recorrido PREORDER.
 */
public class BinaryTree2 {

    /**
     * Tree node class.
     * Clase de nodo del árbol.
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
     * Constructor builds a new static tree:
     * R root, C/W children, B/E under C and T/Y under W.
     * Constructor construye un nuevo árbol estático:
     * R raíz, C/W hijos, B/E bajo C y T/Y bajo W.
     */
    public BinaryTree2() {
        buildTree();
    }

    /**
     * Builds the static binary tree.
     * Construye el árbol binario estático.
     */
    private void buildTree() {
        TreeNode r = new TreeNode("R");
        TreeNode c = new TreeNode("C");
        TreeNode w = new TreeNode("W");
        TreeNode b = new TreeNode("B");
        TreeNode e = new TreeNode("E");
        TreeNode t = new TreeNode("T");
        TreeNode y = new TreeNode("Y");

        r.left = c;
        r.right = w;

        c.left = b;
        c.right = e;

        w.left = t;
        w.right = y;

        root = r;
    }

    /**
     * Returns PREORDER traversal as a string.
     * Devuelve el recorrido PREORDER como string.
     */
    public String getPreorder() {
        StringBuilder sb = new StringBuilder();
        preorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * Recursive PREORDER traversal.
     * Recorrido PREORDER recursivo.
     */
    private void preorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        sb.append(node.value).append(" "); // Visit root / Visitar raíz
        preorder(node.left, sb);           // Left subtree / Subárbol izquierdo
        preorder(node.right, sb);          // Right subtree / Subárbol derecho
    }
}
