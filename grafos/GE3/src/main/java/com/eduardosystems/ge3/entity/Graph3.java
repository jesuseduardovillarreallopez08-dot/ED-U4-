package com.eduardosystems.ge3.entity;

import java.util.*;

/**
 * Graph3: Static undirected graph with BFS traversal.
 * Graph3: Grafo estático no dirigido con recorrido BFS.
 */
public class Graph3 {

    // Adjacency list representing the graph
    // Lista de adyacencia que representa el grafo
    private Map<String, List<String>> adjacencyList;

    public Graph3() {
        adjacencyList = new HashMap<>();
        buildGraph();
    }

    /**
     * Builds a static graph with vertices S, T, U, V, W.
     * Construye un grafo estático con vértices S, T, U, V, W.
     */
    private void buildGraph() {
        addVertex("S");
        addVertex("T");
        addVertex("U");
        addVertex("V");
        addVertex("W");

        addEdge("S", "T");
        addEdge("S", "U");
        addEdge("T", "V");
        addEdge("U", "W");
    }

    private void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    private void addEdge(String v1, String v2) {
        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Performs BFS starting from a given vertex.
     * Realiza un recorrido BFS desde un vértice dado.
     */
    public String bfs(String start) {
        if (!adjacencyList.containsKey(start))
            return "Start vertex not found / Vértice inicial no encontrado";

        StringBuilder sb = new StringBuilder();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.offer(start);

        while (!queue.isEmpty()) {
            String node = queue.poll();
            sb.append(node).append(" ");

            for (String neighbor : adjacencyList.get(node)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }

        return sb.toString().trim();
    }

    /**
     * Returns the adjacency list in readable form.
     * Devuelve la lista de adyacencia en forma legible.
     */
    public String describeGraph() {
        StringBuilder sb = new StringBuilder("Adjacency List:\n");
        for (var e : adjacencyList.entrySet()) {
            sb.append(e.getKey())
                    .append(" -> ")
                    .append(e.getValue())
                    .append("\n");
        }
        return sb.toString();
    }
}
