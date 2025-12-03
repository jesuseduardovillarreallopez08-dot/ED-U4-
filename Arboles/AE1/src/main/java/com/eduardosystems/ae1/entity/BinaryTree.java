package com.eduardosystems.ae1.entity;
/**
 * BinaryTree class for a static binary tree used for preorder traversal.
 * Clase BinaryTree para un árbol binario estático usado para recorrido PREORDER.
 */
public class BinaryTree {

    /**
     * Node class representing a node of the tree.
     * Clase Node que representa un nodo del árbol.
     */
    public static class TreeNode {
        public String value;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(String value) {
            this.value = value;
        }
    }

    // Root node of the tree / Nodo raíz del árbol
    private TreeNode root;

    /**
     * Constructor builds the static tree:
     * M root, H/T children, A/K under H and P/Z under T.
     * Constructor construye el árbol estático:
     * M raíz, H/T hijos, A/K bajo H y P/Z bajo T.
     */
    public BinaryTree() {
        buildTree();
    }

    /**
     * Builds the static sample tree.
     * Construye el árbol estático de ejemplo.
     */
    private void buildTree() {
        TreeNode m = new TreeNode("M");
        TreeNode h = new TreeNode("H");
        TreeNode t = new TreeNode("T");
        TreeNode a = new TreeNode("A");
        TreeNode k = new TreeNode("K");
        TreeNode p = new TreeNode("P");
        TreeNode z = new TreeNode("Z");

        m.left = h;
        m.right = t;

        h.left = a;
        h.right = k;

        t.left = p;
        t.right = z;

        root = m;
    }

    /**
     * Returns the preorder traversal as a string.
     * Devuelve el recorrido en PREORDER como cadena.
     */
    public String getPreorder() {
        StringBuilder sb = new StringBuilder();
        preorder(root, sb);
        return sb.toString().trim();
    }

    /**
     * Recursive preorder: Root → Left → Right.
     * Recorrido recursivo PREORDER: Raíz → Izquierda → Derecha.
     */
    private void preorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;

        sb.append(node.value).append(" ");
        preorder(node.left, sb);
        preorder(node.right, sb);
    }
}
