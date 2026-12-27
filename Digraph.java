public class Digraph<T> implements Graph<T>{
	private Dictionary<T, Vertex<T>> vertices;
	private int numberOfEdges;

	public Digraph(){
		vertices = new HashedDictionary<>();
		numberOfEdges = 0;
	}
	private static class Vertex<T>{
		private T label;
		private Edge<T> firstEdge;

		private Vertex(T label){
			this.label = label;
			this.firstEdge = null;
		}
	}
	private static class Edge<T>{
		private Vertex<T> destination;
		private double weight;
		private Edge<T> next;

		private Edge(Vertex<T> destination, double weight, Edge<T> next){
			this.destination = destination;
			this.weight = weight;
			this.next = next;
		}
	}
	@Override
	public boolean addVertex(T vertexLabel){
		if(vertices.get(vertexLabel) != null)
			return false;
		vertices.put(vertexLabel, new Vertex<>(vertexLabel));
		return true;
	}

	@Override
	public boolean addEdge(T begin, T end, double edgeWeight){
		// retrieves the vertices
		Vertex<T> start = vertices.get(begin);
		Vertex<T> finish = vertices.get(end);

		if(start == null || finish == null)
			return false;

		// checks for nonnegative weights
		if(!Double.isFinite(edgeWeight) || edgeWeight < 0)
			return false;

		// checks for an already existing edge
		Edge<T> current = start.firstEdge;

		while(current != null){
			if(current.destination == finish)
				return false;
			current = current.next;
		}

		// adds a new edge
		Edge<T> newEdge = new Edge<>(finish, edgeWeight, start.firstEdge);
		start.firstEdge = newEdge;

		numberOfEdges++;
		return true;
	}

	@Override
	public boolean hasEdge(T begin, T end){
		Vertex<T> start = vertices.get(begin);
		Vertex<T> finish = vertices.get(end);

		if(start == null || finish == null)
			return false;

		Edge<T> current = start.firstEdge;

		while(current != null){
			if(current.destination == finish)
				return true;
			current = current.next;
		}
		return false;
	}

	@Override
	public double getEdgeWeight(T begin, T end){
		Vertex<T> start = vertices.get(begin);
		Vertex<T> finish = vertices.get(end);

		if(start == null || finish == null)
			throw new IllegalArgumentException("Unknown vertex");

		Edge<T> current = start.firstEdge;

		while(current != null){
			if(current.destination == finish)
				return current.weight;

			current = current.next;
		}

		throw new IllegalArgumentException("Edge does not exist.");
	}

	@Override
	public boolean isEmpty(){
		return vertices.size() == 0;
	}

	@Override
	public int getNumberOfVertices(){
		return vertices.size();
	}

	@Override
	public int getNumberOfEdges(){
		return numberOfEdges;
	}

	@Override
	public void clear(){
		vertices = new HashedDictionary<>();
		numberOfEdges = 0;
	}

	public double dijkstra(T begin, T end, Stack<T> route){
		Dictionary<T, Double> distances = new HashedDictionary<>();
		Dictionary<T, T> previous = new HashedDictionary<>();
		Dictionary<T, Boolean> visited = new HashedDictionary<>();

		PriorityQueue<T> queue = new MinHeapPriorityQueue<>();

		Vertex<T> start = vertices.get(begin);
		Vertex<T> finish = vertices.get(end);

		if(start == null || finish == null)
			throw new IllegalArgumentException("Vertices unknown.");

		distances.put(begin, 0.0);
		queue.add(begin, 0.0);

		while(!queue.isEmpty()){
			T current = queue.removeMin();

			if(Boolean.TRUE.equals(visited.get(current)))
				continue;

			visited.put(current, true);

			if(current.equals(end))
				break;

			Vertex<T> vertex = vertices.get(current);
			Edge<T> edge = vertex.firstEdge;

			while(edge != null){
				T neighbor = edge.destination.label;
				double newDistance = distances.get(current) + edge.weight;
				Double knownDistance = distances.get(neighbor);

				if(knownDistance == null || newDistance < knownDistance){
					distances.put(neighbor, newDistance);
					previous.put(neighbor, current);
					queue.add(neighbor, newDistance);
				}

				edge = edge.next;
			}
		}

		Double totalDistance = distances.get(end);
		if(totalDistance == null){
			return Double.POSITIVE_INFINITY;
		}

		T current = end;
		while(current != null){
			route.push(current);

			if(current.equals(begin))
				break;
			
			current = previous.get(current);
		}
		return totalDistance;
	}
}