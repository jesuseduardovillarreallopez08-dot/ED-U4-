package com.eduardosystems.gd1.entity;

import java.util.*;

/**
 * Graph6: Dynamic undirected graph with DFS PREORDER traversal.
 * Graph6: Grafo dinámico no dirigido con recorrido DFS PREORDER.
 */
public class Graph6 {

    // Adjacency list for dynamic graph
    // Lista de adyacencia para grafo dinámico
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    /**
     * Adds a vertex to the graph.
     * Agrega un vértice al grafo.
     */
    public void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    /**
     * Adds an undirected edge between two vertices.
     * Agrega una arista no dirigida entre dos vértices.
     */
    public void addEdge(String v1, String v2) {
        addVertex(v1);
        addVertex(v2);

        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Performs DFS PREORDER traversal.
     * Realiza DFS PREORDER.
     */
    public String dfsPreorder(String start) {
        if (!adjacencyList.containsKey(start)) {
            return "Start vertex not found / Vértice inicial no encontrado";
        }

        StringBuilder sb = new StringBuilder();
        Set<String> visited = new HashSet<>();

        dfs(start, visited, sb);

        return sb.toString().trim();
    }

    /**
     * DFS PREORDER: Visit first → then neighbors
     * DFS PREORDER: Visitar primero → luego vecinos
     */
    private void dfs(String node, Set<String> visited, StringBuilder sb) {
        visited.add(node);
        sb.append(node).append(" ");  // Visit

        for (String neighbor : adjacencyList.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited, sb);
            }
        }
    }

    /**
     * Returns readable adjacency list.
     * Devuelve la lista de adyacencia legible.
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
