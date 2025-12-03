package com.eduardosystems.gd2.entity;

import java.util.*;

/**
 * Graph7: Dynamic undirected graph with DFS PREORDER.
 * Graph7: Grafo dinámico no dirigido con DFS PREORDER.
 */
public class Graph7 {

    // Dynamic adjacency list
    // Lista de adyacencia dinámica
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    /** Adds a vertex if missing. */
    /** Agrega un vértice si no existe. */
    public void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    /**
     * Adds an undirected edge.
     * Agrega una arista no dirigida.
     */
    public void addEdge(String v1, String v2) {
        addVertex(v1);
        addVertex(v2);

        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Performs DFS PREORDER.
     * Realiza DFS PREORDER.
     */
    public String dfsPreorder(String start) {
        if (!adjacencyList.containsKey(start)) {
            return "Start vertex not found / Vértice inicial no encontrado";
        }

        Set<String> visited = new HashSet<>();
        StringBuilder sb = new StringBuilder();

        dfs(start, visited, sb);

        return sb.toString().trim();
    }

    /**
     * DFS PREORDER: Visit first, then neighbors.
     * DFS PREORDER: Visita primero, luego vecinos.
     */
    private void dfs(String node, Set<String> visited, StringBuilder sb) {
        visited.add(node);
        sb.append(node).append(" "); // Visit

        for (String neighbor : adjacencyList.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited, sb);
            }
        }
    }

    /**
     * Shows the graph content.
     * Muestra el contenido del grafo.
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
