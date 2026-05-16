public class UnweightedGraph<V> extends WeightedGraph<V> {
    public UnweightedGraph(boolean directed) {
        super(directed);
    }
    public void addEdge(V source, V dest) {
        addEdge(source, dest, 0.0);
    }
}