package com.eduardosystems.gd4.entity;

import java.util.*;

/**
 * Graph9: Dynamic undirected graph with BFS traversal.
 * Graph9: Grafo dinámico no dirigido con recorrido BFS.
 */
public class Graph9 {

    // Dynamic adjacency list
    // Lista de adyacencia dinámica
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    /** Adds vertex if missing */
    /** Agrega un vértice si no existe */
    public void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    /** Adds an undirected edge */
    /** Agrega arista no dirigida */
    public void addEdge(String v1, String v2) {
        addVertex(v1);
        addVertex(v2);

        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * BFS traversal
     * Recorrido BFS
     */
    public String bfs(String start) {
        if (!adjacencyList.containsKey(start))
            return "Start vertex not found / Vértice inicial no encontrado";

        StringBuilder sb = new StringBuilder();
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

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

    /** Describe graph adjacency list */
    /** Muestra la lista de adyacencia del grafo */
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
