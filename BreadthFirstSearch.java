import java.util.*;
public class BreadthFirstSearch<V> implements Search<V> {
    private Map<V, Boolean> visited;
    private Map<V, V> edgeTo;
    private V startVertex;
    public BreadthFirstSearch(WeightedGraph<V> graph, V start) {
        this.startVertex = start;
        visited = new HashMap<>();
        edgeTo = new HashMap<>();
        bfs(graph, start);
    }
    private void bfs(WeightedGraph<V> graph, V start) {
        Queue<V> queue = new LinkedList<>();
        visited.put(start, true);
        queue.add(start);
        while(!queue.isEmpty()) {
            V current = queue.poll();
            Vertex<V> currentVertex = graph.getVertex(current);
            if (currentVertex != null) {
                for (Vertex<V> neighbor : currentVertex.getAdjacentVertices().keySet()) {
                    V neighborData = neighbor.getData();
                    if (!visited.containsKey(neighborData)) {
                        visited.put(neighborData, true);
                        edgeTo.put(neighborData, current);
                        queue.add(neighborData);
                    }
                }
            }
        }
    }
    @Override
    public boolean hasPathTo(V vertex) {
        return visited.containsKey(vertex);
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
}