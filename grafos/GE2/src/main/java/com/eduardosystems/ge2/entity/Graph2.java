package com.eduardosystems.ge2.entity;

import java.util.*;

/**
 * Graph2: Static undirected graph with DFS PREORDER traversal.
 * Graph2: Grafo estático no dirigido con recorrido DFS PREORDER.
 */
public class Graph2 {

    // Adjacency list / Lista de adyacencia
    private Map<String, List<String>> adjacencyList;

    public Graph2() {
        adjacencyList = new HashMap<>();
        buildGraph();
    }

    /**
     * Builds a static graph:
     * H connected to K and M, K to L and P, M to R.
     *
     * Construye un grafo estático:
     * H conectado con K y M, K con L y P, M con R.
     */
    private void buildGraph() {
        addVertex("H");
        addVertex("K");
        addVertex("M");
        addVertex("L");
        addVertex("P");
        addVertex("R");

        addEdge("H", "K");
        addEdge("H", "M");
        addEdge("K", "L");
        addEdge("K", "P");
        addEdge("M", "R");
    }

    private void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    private void addEdge(String v1, String v2) {
        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Returns DFS PREORDER traversal from starting vertex.
     * Devuelve DFS PREORDER desde un vértice inicial.
     */
    public String dfsPreorder(String start) {
        if (!adjacencyList.containsKey(start))
            return "Start vertex not found / Vértice inicial no encontrado";

        StringBuilder sb = new StringBuilder();
        Set<String> visited = new HashSet<>();

        dfs(start, visited, sb);

        return sb.toString().trim();
    }

    /**
     * DFS PREORDER: Visit → Neighbors
     * DFS PREORDER: Visitar → Vecinos
     */
    private void dfs(String node, Set<String> visited, StringBuilder sb) {
        visited.add(node);
        sb.append(node).append(" ");

        for (String neighbor : adjacencyList.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited, sb);
            }
        }
    }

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
