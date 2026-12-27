public interface PriorityQueue<E>{
	void add(E element, double priority);
	E removeMin();
	E peekMin();
	boolean isEmpty();
	int size();
}