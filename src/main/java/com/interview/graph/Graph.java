package com.interview.graph;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Adjacency-list graph shared by most of the algorithms in this package.
 * Vertices are identified by a {@code long} id and may carry optional data of type {@code T}.
 * Edges are stored both globally ({@link #getAllEdges()}) and on each vertex.
 */
public class Graph<T> {

    private final List<Edge<T>> allEdges = new ArrayList<>();
    private final Map<Long, Vertex<T>> allVertex = new HashMap<>();
    final boolean isDirected;

    public Graph(boolean isDirected) {
        this.isDirected = isDirected;
    }

    public void addEdge(long id1, long id2) {
        addEdge(id1, id2, 0);
    }

    /**
     * Adds an already-built vertex together with its edges. Intended for directed graphs only:
     * for an undirected graph each edge would be registered twice in {@link #getAllEdges()}.
     */
    public void addVertex(Vertex<T> vertex) {
        if (allVertex.putIfAbsent(vertex.getId(), vertex) != null) {
            return;
        }
        allEdges.addAll(vertex.getEdges());
    }

    public Vertex<T> addSingleVertex(long id) {
        return allVertex.computeIfAbsent(id, Vertex::new);
    }

    public Vertex<T> getVertex(long id) {
        return allVertex.get(id);
    }

    public void addEdge(long id1, long id2, int weight) {
        Vertex<T> vertex1 = addSingleVertex(id1);
        Vertex<T> vertex2 = addSingleVertex(id2);

        Edge<T> edge = new Edge<>(vertex1, vertex2, isDirected, weight);
        allEdges.add(edge);
        vertex1.addAdjacentVertex(edge, vertex2);
        if (!isDirected) {
            vertex2.addAdjacentVertex(edge, vertex1);
        }
    }

    public List<Edge<T>> getAllEdges() {
        return allEdges;
    }

    public Collection<Vertex<T>> getAllVertex() {
        return allVertex.values();
    }

    public void setDataForVertex(long id, T data) {
        Vertex<T> vertex = allVertex.get(id);
        if (vertex != null) {
            vertex.setData(data);
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (Edge<T> edge : allEdges) {
            builder.append(edge.getVertex1()).append(' ')
                   .append(edge.getVertex2()).append(' ')
                   .append(edge.getWeight()).append('\n');
        }
        return builder.toString();
    }

    public int getNumVertices() {
        return allVertex.size();
    }
}


class Vertex<T> {
    final long id;
    private T data;
    private final List<Edge<T>> edges = new ArrayList<>();
    private final List<Vertex<T>> adjacentVertex = new ArrayList<>();

    Vertex(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void addAdjacentVertex(Edge<T> e, Vertex<T> v) {
        edges.add(e);
        adjacentVertex.add(v);
    }

    @Override
    public String toString() {
        return String.valueOf(id);
    }

    public List<Vertex<T>> getAdjacentVertexes() {
        return adjacentVertex;
    }

    public List<Edge<T>> getEdges() {
        return edges;
    }

    public int getDegree() {
        return edges.size();
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || (obj instanceof Vertex<?> other && id == other.id);
    }
}

class Edge<T> {
    private final boolean isDirected;
    private final Vertex<T> vertex1;
    private final Vertex<T> vertex2;
    private final int weight;

    Edge(Vertex<T> vertex1, Vertex<T> vertex2) {
        this(vertex1, vertex2, false, 0);
    }

    Edge(Vertex<T> vertex1, Vertex<T> vertex2, boolean isDirected, int weight) {
        this.vertex1 = vertex1;
        this.vertex2 = vertex2;
        this.weight = weight;
        this.isDirected = isDirected;
    }

    Edge(Vertex<T> vertex1, Vertex<T> vertex2, boolean isDirected) {
        this(vertex1, vertex2, isDirected, 0);
    }

    Vertex<T> getVertex1() {
        return vertex1;
    }

    Vertex<T> getVertex2() {
        return vertex2;
    }

    int getWeight() {
        return weight;
    }

    public boolean isDirected() {
        return isDirected;
    }

    @Override
    public int hashCode() {
        return Objects.hash(vertex1, vertex2);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || (obj instanceof Edge<?> other
                && Objects.equals(vertex1, other.vertex1)
                && Objects.equals(vertex2, other.vertex2));
    }

    @Override
    public String toString() {
        return "Edge [isDirected=" + isDirected + ", vertex1=" + vertex1
                + ", vertex2=" + vertex2 + ", weight=" + weight + "]";
    }
}
