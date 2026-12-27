public interface Dictionary<K, V>{
	V get(K key);
	void put(K key, V value);
	void remove(K key);
	boolean isEmpty();
	int size();
}