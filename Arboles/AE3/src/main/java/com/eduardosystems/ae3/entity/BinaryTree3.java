package com.eduardosystems.ae3.entity;

/**
 * BinaryTree3: Static binary tree for INORDER traversal.
 * BinaryTree3: Árbol binario estático para recorrido INORDER.
 */
public class BinaryTree3 {

    /**
     * Node class representing a tree node.
     * Clase nodo que representa un nodo del árbol.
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
     * Constructor builds the static binary tree.
     * Constructor construye el árbol binario estático.
     */
    public BinaryTree3() {
        buildTree();
    }

    /**
     * Builds the sample tree.
     * Construye el árbol de ejemplo.
     */
    private void buildTree() {
        TreeNode h = new TreeNode("H");
        TreeNode d = new TreeNode("D");
        TreeNode s = new TreeNode("S");
        TreeNode b = new TreeNode("B");
        TreeNode f = new TreeNode("F");
        TreeNode p = new TreeNode("P");
        TreeNode z = new TreeNode("Z");

        h.left = d;
        h.right = s;

        d.left = b;
        d.right = f;

        s.left = p;
        s.right = z;

        root = h;
    }

    /**
     * Returns INORDER traversal as a string.
     * Devuelve el recorrido INORDER como cadena.
     */
    public String getInorder() {
        StringBuilder sb = new StringBuilder();
        inorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * Recursive INORDER traversal: Left → Root → Right.
     * Recorrido INORDER recursivo: Izquierda → Raíz → Derecha.
     */
    private void inorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        inorder(node.left, sb);   // left / izquierda
        sb.append(node.value).append(" "); // visit / visitar
        inorder(node.right, sb);  // right / derecha
    }
}
