public interface Graph<T>{
	boolean addVertex(T vertexLabel);
	boolean addEdge(T begin, T end, double edgeWeight);
	boolean hasEdge(T begin, T end);
	double getEdgeWeight(T begin, T end);
	boolean isEmpty();
	int getNumberOfVertices();
	int getNumberOfEdges();
	void clear();
	double dijkstra(T begin, T end, Stack<T> route);
}