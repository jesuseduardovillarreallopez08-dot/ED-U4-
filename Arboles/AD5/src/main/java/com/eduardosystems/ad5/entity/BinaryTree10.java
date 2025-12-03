package com.eduardosystems.ad5.entity;
/**
 * BinaryTree10: Dynamic binary search tree for POSTORDER traversal.
 * BinaryTree10: Árbol binario de búsqueda dinámico para recorrido POSTORDER.
 */
public class BinaryTree10 {

    /**
     * TreeNode: Represents a node in the dynamic tree.
     * TreeNode: Representa un nodo del árbol dinámico.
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
     * Inserts a new value following BST rules.
     * Inserta un nuevo valor siguiendo reglas BST.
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
     * Returns POSTORDER traversal.
     * Devuelve el recorrido POSTORDER.
     */
    public String getPostorder() {
        StringBuilder sb = new StringBuilder();
        postorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * POSTORDER: Left → Right → Root.
     * POSTORDER: Izquierda → Derecha → Raíz.
     */
    private void postorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        postorder(node.left, sb);
        postorder(node.right, sb);
        sb.append(node.value).append(" ");
    }
}
