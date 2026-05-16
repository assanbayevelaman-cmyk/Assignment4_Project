import java.util.*;
public class DijkstraSearch<V> implements Search<V> {
    private Map<V, Double> distTo;
    private Map<V, V> edgeTo;
    private V startVertex;
    public DijkstraSearch(WeightedGraph<V> graph, V start) {
        this.startVertex = start;
        distTo = new HashMap<>();
        edgeTo = new HashMap<>();
        dijkstra(graph, start);
    }
    private void dijkstra(WeightedGraph<V> graph, V start) {
        PriorityQueue<V> pq = new PriorityQueue<>(Comparator.comparingDouble(distTo::get));
        for (V vertex : graph.getVerticesData()) {
            distTo.put(vertex, Double.POSITIVE_INFINITY);
        }
        distTo.put(start, 0.0);
        pq.add(start);
        while (!pq.isEmpty()) {
            V current = pq.poll();
            Vertex<V> currentVertex = graph.getVertex(current);
            if (currentVertex != null) {
                for (Map.Entry<Vertex<V>, Double> entry : currentVertex.getAdjacentVertices().entrySet()) {
                    V neighbor = entry.getKey().getData();
                    double weight = entry.getValue();
                    double newDist = distTo.get(current) + weight;
                    if (newDist < distTo.get(neighbor)) {
                        distTo.put(neighbor, newDist);
                        edgeTo.put(neighbor, current);
                        pq.add(neighbor);
                    }
                }
            }
        }
    }
    @Override
    public boolean hasPathTo(V vertex) {
        return distTo.containsKey(vertex) && !distTo.get(vertex).equals(Double.POSITIVE_INFINITY);
    }
    @Override
    public List<V> pathTo(V vertex) {
        if (!hasPathTo(vertex))
            return null;
        List<V> path = new LinkedList<>();
        for (V v = vertex; v != null; v = edgeTo.get(v)) {
            path.add(0, v);
        }
        return path;
    }
    public double distanceTo(V vertex) {
        if (!hasPathTo(vertex))
            return Double.POSITIVE_INFINITY;
        return distTo.get(vertex);
    }
}