package com.eduardosystems.ad2.entity;
/**
 * BinaryTree7: Dynamic binary search tree for PREORDER traversal.
 * BinaryTree7: Árbol binario de búsqueda dinámico para recorrido PREORDER.
 */
public class BinaryTree7 {

    /**
     * Node structure for dynamic tree.
     * Estructura de nodo para árbol dinámico.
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
     * Inserts a new value in BST order.
     * Inserta un valor siguiendo reglas de un BST.
     */
    public void insert(String value) {
        root = insertRecursive(root, value);
    }

    /**
     * Recursive BST insertion.
     * Inserción recursiva tipo BST.
     */
    private TreeNode insertRecursive(TreeNode node, String value) {
        if (node == null) {
            return new TreeNode(value);
        }

        if (value.compareToIgnoreCase(node.value) < 0) {
            node.left = insertRecursive(node.left, value);
        } else {
            node.right = insertRecursive(node.right, value);
        }

        return node;
    }

    /**
     * Returns PREORDER traversal.
     * Devuelve recorrido PREORDER.
     */
    public String getPreorder() {
        StringBuilder sb = new StringBuilder();
        preorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * PREORDER traversal: Root → Left → Right
     * Recorrido PREORDER: Raíz → Izquierda → Derecha
     */
    private void preorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        sb.append(node.value).append(" ");
        preorder(node.left, sb);
        preorder(node.right, sb);
    }
}
