public class MinHeapPriorityQueue<E> implements PriorityQueue<E>{
	private Entry<E>[] heap;
	private int size;

	private static class Entry<E>{
		private E element;
		private double priority;

		private Entry(E element, double priority){
			this.element = element;
			this.priority = priority;
		}
	}

	@SuppressWarnings("unchecked")
	public MinHeapPriorityQueue(){
		heap = (Entry<E>[]) new Entry[25];
		size = 0;
	}

	@Override
	public void add(E element, double priority){
		if(size == heap.length)
			heap = java.util.Arrays.copyOf(heap, heap.length * 2);

		heap[size] = new Entry<>(element, priority);
		int index = size;
		size++;

		// sifts up
		while(index > 0){
			int parent = (index - 1) / 2;

			if(heap[index].priority >= heap[parent].priority)
				break;

			Entry<E> temp = heap[index];
			heap[index] = heap[parent];
			heap[parent] = temp;

			index = parent;
		}
	}
	@Override
	public E removeMin(){
		if(size == 0)
			throw new java.util.NoSuchElementException("Queue is empty.");

		E min = heap[0].element;

		heap[0] = heap[size - 1];
		heap[size - 1] = null;
		size--;
		int index = 0;

		while(index < size){
			int left = 2 * index + 1;
			int right = 2 * index + 2;
			int smallest = index;

			if(left < size && heap[left].priority < heap[smallest].priority)
				smallest = left;
			if(right < size && heap[right].priority < heap[smallest].priority)
				smallest = right;

			if(smallest == index)
				break;

			Entry<E> temp = heap[index];
			heap[index] = heap[smallest];
			heap[smallest] = temp;

			index = smallest;
		}
		return min;
	}
	@Override
	public E peekMin(){
		if(size == 0)
			throw new java.util.NoSuchElementException("Queue is empty.");

		return heap[0].element;
	}
	@Override
	public boolean isEmpty(){
		return size == 0;
	}
	@Override
	public int size(){
		return size;
	}
}