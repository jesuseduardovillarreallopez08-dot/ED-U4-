package com.eduardosystems.ge1.entity;

import java.util.*;

/**
 * Graph1: Static undirected graph with DFS PREORDER traversal.
 * Graph1: Grafo estático no dirigido con recorrido DFS PREORDER.
 */
public class Graph1 {

    // The adjacency list representing the graph
    // La lista de adyacencia que representa el grafo
    private Map<String, List<String>> adjacencyList;

    public Graph1() {
        adjacencyList = new HashMap<>();
        buildGraph();
    }

    /**
     * Builds a static graph shaped like:
     * A connected to B and C, B to D and E, C to F.
     *
     * Construye un grafo estático con forma:
     * A conectado con B y C, B con D y E, C con F.
     */
    private void buildGraph() {
        addVertex("A");
        addVertex("B");
        addVertex("C");
        addVertex("D");
        addVertex("E");
        addVertex("F");

        addEdge("A", "B");
        addEdge("A", "C");
        addEdge("B", "D");
        addEdge("B", "E");
        addEdge("C", "F");
    }

    /**
     * Adds a vertex if it does not exist.
     * Agrega un vértice si no existe.
     */
    private void addVertex(String v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    /**
     * Adds an undirected edge between two vertices.
     * Agrega una arista no dirigida entre dos vértices.
     */
    private void addEdge(String v1, String v2) {
        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    /**
     * Returns a DFS PREORDER traversal from a starting node.
     * Devuelve un recorrido DFS PREORDER desde un nodo inicial.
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
     * Recursive DFS preorder:
     * Visit → Left neighbors
     *
     * DFS recursivo en preorder:
     * Visitar → Vecinos (uno por uno)
     */
    private void dfs(String node, Set<String> visited, StringBuilder sb) {
        visited.add(node);
        sb.append(node).append(" "); // Visit / Visitar

        for (String neighbor : adjacencyList.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited, sb);
            }
        }
    }

    /**
     * Returns adjacency list as readable text.
     * Devuelve la lista de adyacencia como texto legible.
     */
    public String describeGraph() {
        StringBuilder sb = new StringBuilder("Adjacency List:\n");

        for (Map.Entry<String, List<String>> e : adjacencyList.entrySet()) {
            sb.append(e.getKey()).append(" -> ").append(e.getValue()).append("\n");
        }

        return sb.toString();
    }
}
