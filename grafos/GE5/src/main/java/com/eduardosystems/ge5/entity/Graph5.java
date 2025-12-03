package com.eduardosystems.ge5.entity;

import java.util.*;

/**
 * Graph5: Static undirected graph with DFS POSTORDER traversal.
 * Graph5: Grafo estático no dirigido con recorrido DFS POSTORDER.
 */
public class Graph5 {

    private Map<String, List<String>> adjacencyList;

    public Graph5() {
        adjacencyList = new HashMap<>();
        buildGraph();
    }

    /**
     * Builds the static graph:
     * Q connected to R and S, R to T and U, S to V.
     *
     * Construye el grafo estático:
     * Q conectado con R y S, R con T y U, S con V.
     */
    private void buildGraph() {
        addVertex("Q");
        addVertex("R");
        addVertex("S");
        addVertex("T");
        addVertex("U");
        addVertex("V");

        addEdge("Q", "R");
        addEdge("Q", "S");
        addEdge("R", "T");
        addEdge("R", "U");
        addEdge("S", "V");
    }

    private void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    private void addEdge(String v1, String v2) {
        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Performs DFS POSTORDER traversal from a starting vertex.
     * Realiza DFS POSTORDER desde un vértice inicial.
     */
    public String dfsPostorder(String start) {
        if (!adjacencyList.containsKey(start))
            return "Start vertex not found / Vértice inicial no encontrado";

        StringBuilder sb = new StringBuilder();
        Set<String> visited = new HashSet<>();

        dfs(start, visited, sb);

        return sb.toString().trim();
    }

    /**
     * DFS POSTORDER:
     * Left → Right → Visit
     *
     * DFS POSTORDER:
     * Vecinos → Visitar al final
     */
    private void dfs(String node, Set<String> visited, StringBuilder sb) {
        visited.add(node);

        for (String neighbor : adjacencyList.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited, sb);
            }
        }

        sb.append(node).append(" "); // Visit last / Visitar al final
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
