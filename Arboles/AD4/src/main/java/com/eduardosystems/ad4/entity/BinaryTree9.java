package com.eduardosystems.ad4.entity;
/**
 * BinaryTree9: Dynamic binary search tree for INORDER traversal.
 * BinaryTree9: Árbol binario de búsqueda dinámico para recorrido INORDER.
 */
public class BinaryTree9 {

    /**
     * TreeNode represents each node of the dynamic tree.
     * TreeNode representa cada nodo del árbol dinámico.
     */
    public static class TreeNode {
        public String value;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(String value) {
            this.value = value;
        }
    }

    // Root node of the BST / Nodo raíz del BST
    private TreeNode root;

    /**
     * Inserts a new value using BST rules.
     * Inserta un nuevo valor usando las reglas de un BST.
     */
    public void insert(String value) {
        root = insertRecursive(root, value);
    }

    /**
     * Recursive BST insertion.
     * Inserción recursiva para un BST.
     */
    private TreeNode insertRecursive(TreeNode node, String value) {
        if (node == null)
            return new TreeNode(value);

        if (value.compareToIgnoreCase(node.value) < 0)
            node.left = insertRecursive(node.left, value);
        else
            node.right = insertRecursive(node.right, value);

        return node;
    }

    /**
     * Returns the INORDER traversal as a String.
     * Devuelve el recorrido INORDER como String.
     */
    public String getInorder() {
        StringBuilder sb = new StringBuilder();
        inorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * INORDER traversal: Left → Root → Right.
     * Recorrido INORDER: Izquierda → Raíz → Derecha.
     */
    private void inorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        inorder(node.left, sb);
        sb.append(node.value).append(" ");
        inorder(node.right, sb);
    }
}
