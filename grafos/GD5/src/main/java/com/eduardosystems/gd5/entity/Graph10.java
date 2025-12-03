package com.eduardosystems.gd5.entity;

import java.util.*;

/**
 * Graph10: Dynamic undirected graph with DFS POSTORDER traversal.
 * Graph10: Grafo dinámico no dirigido con recorrido DFS POSTORDER.
 */
public class Graph10 {

    // Dynamic adjacency list
    // Lista de adyacencia dinámica
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    /** Adds vertex if missing */
    /** Agrega un vértice si no existe */
    public void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    /** Adds an undirected edge */
    /** Agrega una arista no dirigida */
    public void addEdge(String v1, String v2) {
        addVertex(v1);
        addVertex(v2);

        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Performs DFS POSTORDER.
     * Realiza DFS POSTORDER.
     */
    public String dfsPostorder(String start) {
        if (!adjacencyList.containsKey(start)) {
            return "Start vertex not found / Vértice inicial no encontrado";
        }

        Set<String> visited = new HashSet<>();
        StringBuilder sb = new StringBuilder();

        dfs(start, visited, sb);

        return sb.toString().trim();
    }

    /**
     * DFS POSTORDER:
     * First visit children, then visit the current node.
     *
     * DFS POSTORDER:
     * Primero visita hijos, luego el nodo actual.
     */
    private void dfs(String node, Set<String> visited, StringBuilder sb) {
        visited.add(node);

        for (String neighbor : adjacencyList.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited, sb);
            }
        }

        // Visit node at the end
        // Visitar al final
        sb.append(node).append(" ");
    }

    /**
     * Shows the graph as text.
     * Muestra el grafo como texto.
     */
    public String describeGraph() {
        StringBuilder sb = new StringBuilder("Adjacency List:\n");

        for (var entry : adjacencyList.entrySet()) {
            sb.append(entry.getKey())
                    .append(" -> ")
                    .append(entry.getValue())
                    .append("\n");
        }

        return sb.toString();
    }
}
