package com.eduardosystems.ge4.entity;

import java.util.*;

/**
 * Graph4: Static undirected graph with BFS traversal.
 * Graph4: Grafo estático no dirigido con recorrido BFS.
 */
public class Graph4 {

    private Map<String, List<String>> adjacencyList;

    public Graph4() {
        adjacencyList = new HashMap<>();
        buildGraph();
    }

    /**
     * Builds the static graph:
     * X connected with Y and Z, Y with N and O, Z with P
     *
     * Construye el grafo estático:
     * X conectado con Y y Z, Y con N y O, Z con P
     */
    private void buildGraph() {
        addVertex("X");
        addVertex("Y");
        addVertex("Z");
        addVertex("N");
        addVertex("O");
        addVertex("P");

        addEdge("X", "Y");
        addEdge("X", "Z");
        addEdge("Y", "N");
        addEdge("Y", "O");
        addEdge("Z", "P");
    }

    private void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    private void addEdge(String v1, String v2) {
        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Performs BFS traversal from a starting node.
     * Realiza el recorrido BFS desde un nodo inicial.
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
            String current = queue.poll();
            sb.append(current).append(" ");

            for (String neighbor : adjacencyList.get(current)) {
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
