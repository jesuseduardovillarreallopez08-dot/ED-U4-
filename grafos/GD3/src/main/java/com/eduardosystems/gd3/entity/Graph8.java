package com.eduardosystems.gd3.entity;

import java.util.*;

/**
 * Graph8: Dynamic undirected graph with BFS traversal.
 * Graph8: Grafo dinámico no dirigido con recorrido BFS.
 */
public class Graph8 {

    // Adjacency list
    // Lista de adyacencia
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    /** Adds a vertex if missing. */
    /** Agrega un vértice si no existe. */
    public void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    /** Adds an undirected edge. */
    /** Agrega una arista no dirigida. */
    public void addEdge(String v1, String v2) {
        addVertex(v1);
        addVertex(v2);

        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Performs BFS starting from "start".
     * Realiza BFS comenzando desde "start".
     */
    public String bfs(String start) {
        if (!adjacencyList.containsKey(start)) {
            return "Start vertex not found / Vértice inicial no encontrado";
        }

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
     * Returns readable adjacency list.
     * Devuelve lista de adyacencia legible.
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
