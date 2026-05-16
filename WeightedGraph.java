import java.util.*;
public class WeightedGraph<V> {
    private Map<V, Vertex<V>> vertices;
    private boolean directed;
    public WeightedGraph(boolean directed) {
        this.directed = directed;
        this.vertices = new HashMap<>();
    }
    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }
    public void addEdge(V source, V dest, double weight) {
        addVertex(source);
        addVertex(dest);
        Vertex<V> sourceVertex = vertices.get(source);
        Vertex<V> destVertex = vertices.get(dest);
        sourceVertex.addAdjacentVertex(destVertex, weight);
        if (!directed) {
            destVertex.addAdjacentVertex(sourceVertex, weight);
        }
    }
    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }
    public Map<V, Vertex<V>> getVertices() {
        return vertices;
    }
    public Set<V> getVerticesData() {
        return vertices.keySet();
    }
    public boolean hasVertex(V data) {
        return vertices.containsKey(data);
    }
}