import java.util.*;
public class DepthFirstSearch<V> implements Search<V> {
    private Map<V, Boolean> visited;
    private Map<V, V> edgeTo;
    private V startVertex;
    public DepthFirstSearch(UnweightedGraph<V> graph, V start) {
        this.startVertex = start;
        visited = new HashMap<>();
        edgeTo = new HashMap<>();
        dfs(graph, start);
    }
    private void dfs(UnweightedGraph<V> graph, V current) {
        visited.put(current, true);
        Vertex<V> currentVertex = graph.getVertex(current);
        if (currentVertex != null) {
            for (Vertex<V> neighbor : currentVertex.getAdjacentVertices().keySet()) {
                V neighborData = neighbor.getData();
                if (!visited.containsKey(neighborData)) {
                    edgeTo.put(neighborData, current);
                    dfs(graph, neighborData);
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