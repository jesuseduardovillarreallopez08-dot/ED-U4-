package com.eduardosystems.ad3.entity;
/**
 * BinaryTree8: Dynamic binary search tree for INORDER traversal.
 * BinaryTree8: Árbol binario de búsqueda dinámico para recorrido INORDER.
 */
public class BinaryTree8 {

    /**
     * TreeNode: Represents a tree node.
     * TreeNode: Representa un nodo del árbol.
     */
    public static class TreeNode {
        public String value;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(String value) {
            this.value = value;
        }
    }

    // Tree root / Raíz del árbol
    private TreeNode root;

    /**
     * Inserts a new value following BST rules.
     * Inserta un nuevo valor siguiendo las reglas de un BST.
     */
    public void insert(String value) {
        root = insertRecursive(root, value);
    }

    /**
     * Recursive BST insertion.
     * Inserción recursiva tipo BST.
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
     * Returns INORDER traversal string.
     * Devuelve el recorrido INORDER como cadena.
     */
    public String getInorder() {
        StringBuilder sb = new StringBuilder();
        inorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * INORDER recursive traversal: Left → Root → Right.
     * Recorrido INORDER: Izquierda → Raíz → Derecha.
     */
    private void inorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        inorder(node.left, sb);
        sb.append(node.value).append(" ");
        inorder(node.right, sb);
    }
}
