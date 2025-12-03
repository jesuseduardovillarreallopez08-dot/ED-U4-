package com.eduardosystems.ad1.entity;
/**
 * BinaryTree6: Dynamic binary search tree for PREORDER traversal.
 * BinaryTree6: Árbol binario de búsqueda dinámico para recorrido PREORDER.
 */
public class BinaryTree6 {

    /**
     * Node class used in the dynamic tree.
     * Clase nodo usada en el árbol dinámico.
     */
    public static class TreeNode {
        public String value;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(String value) {
            this.value = value;
        }
    }

    // Root of the dynamic tree / Raíz del árbol dinámico
    private TreeNode root;

    /**
     * Public method to insert a new value.
     * Método público para insertar un nuevo valor.
     */
    public void insert(String value) {
        root = insertRecursive(root, value);
    }

    /**
     * Recursive BST insertion:
     * Inserts smaller values to the left, larger to the right.
     * Inserción BST recursiva:
     * Valores menores a la izquierda, mayores a la derecha.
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
     * Returns PREORDER traversal of the tree.
     * Devuelve el recorrido PREORDER del árbol.
     */
    public String getPreorder() {
        StringBuilder sb = new StringBuilder();
        preorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * Recursive PREORDER traversal: Root → Left → Right.
     * Recorrido PREORDER: Raíz → Izquierda → Derecha.
     */
    private void preorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        sb.append(node.value).append(" ");
        preorder(node.left, sb);
        preorder(node.right, sb);
    }
}
